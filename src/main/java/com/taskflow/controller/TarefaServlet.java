package com.taskflow.controller;

import com.taskflow.dao.TarefaDAO;
import com.taskflow.model.Tarefa;
import com.taskflow.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/tarefas/*")
public class TarefaServlet extends HttpServlet {
    
    private TarefaDAO tarefaDAO = new TarefaDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Listar tarefas
                String status = request.getParameter("status");
                String prioridade = request.getParameter("prioridade");
                
                List<Tarefa> tarefas;
                if (status != null || prioridade != null) {
                    tarefas = tarefaDAO.listarComFiltros(usuario.getId(), status, prioridade);
                } else {
                    tarefas = tarefaDAO.listarPorUsuario(usuario.getId());
                }
                
                request.setAttribute("tarefas", tarefas);
                request.getRequestDispatcher("/views/tarefas.jsp").forward(request, response);
                
            } else if (pathInfo.equals("/nova")) {
                request.getRequestDispatcher("/views/novaTarefa.jsp").forward(request, response);
                
            } else if (pathInfo.equals("/editar")) {
                int id = Integer.parseInt(request.getParameter("id"));
                List<Tarefa> tarefas = tarefaDAO.listarPorUsuario(usuario.getId());
                Tarefa tarefa = tarefas.stream()
                    .filter(t -> t.getId() == id)
                    .findFirst()
                    .orElse(null);
                
                if (tarefa != null) {
                    request.setAttribute("tarefa", tarefa);
                    request.getRequestDispatcher("/views/editarTarefa.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/tarefas");
                }
                
            } else if (pathInfo.equals("/excluir")) {
                int id = Integer.parseInt(request.getParameter("id"));
                tarefaDAO.deletar(id);
                response.sendRedirect(request.getContextPath() + "/tarefas");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        
        try {
            if ("cadastrar".equals(action)) {
                Tarefa tarefa = new Tarefa();
                tarefa.setTitulo(request.getParameter("titulo"));
                tarefa.setDescricao(request.getParameter("descricao"));
                tarefa.setPrioridade(request.getParameter("prioridade"));
                tarefa.setUsuarioId(usuario.getId());
                
                String dataLimiteStr = request.getParameter("dataLimite");
                if (dataLimiteStr != null && !dataLimiteStr.isEmpty()) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date dataLimite = sdf.parse(dataLimiteStr);
                    tarefa.setDataLimite(dataLimite);
                }
                
                tarefaDAO.inserir(tarefa);
                response.sendRedirect(request.getContextPath() + "/tarefas");
                
            } else if ("atualizar".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Tarefa tarefa = new Tarefa();
                tarefa.setId(id);
                tarefa.setTitulo(request.getParameter("titulo"));
                tarefa.setDescricao(request.getParameter("descricao"));
                tarefa.setPrioridade(request.getParameter("prioridade"));
                
                String dataLimiteStr = request.getParameter("dataLimite");
                if (dataLimiteStr != null && !dataLimiteStr.isEmpty()) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date dataLimite = sdf.parse(dataLimiteStr);
                    tarefa.setDataLimite(dataLimite);
                }
                
                tarefaDAO.atualizar(tarefa);
                response.sendRedirect(request.getContextPath() + "/tarefas");
                
            } else if ("atualizarStatus".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String status = request.getParameter("status");
                Date dataConclusao = null;
                
                if ("CONCLUIDA".equals(status)) {
                    dataConclusao = new Date();
                }
                
                tarefaDAO.atualizarStatus(id, status, dataConclusao);
                response.sendRedirect(request.getContextPath() + "/tarefas");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
package com.taskflow.dao;

import com.taskflow.model.Tarefa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO {
    
    public void inserir(Tarefa tarefa) throws SQLException {
        String sql = "INSERT INTO tarefas (titulo, descricao, status, prioridade, data_limite, usuario_id) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setString(3, tarefa.getStatus() != null ? tarefa.getStatus() : "PENDENTE");
            stmt.setString(4, tarefa.getPrioridade() != null ? tarefa.getPrioridade() : "MEDIA");
            stmt.setDate(5, tarefa.getDataLimite() != null ? new java.sql.Date(tarefa.getDataLimite().getTime()) : null);
            stmt.setInt(6, tarefa.getUsuarioId());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                tarefa.setId(rs.getInt(1));
            }
        }
    }
    
    public List<Tarefa> listarPorUsuario(int usuarioId) throws SQLException {
        List<Tarefa> tarefas = new ArrayList<>();
        String sql = "SELECT * FROM tarefas WHERE usuario_id = ? ORDER BY data_limite ASC, prioridade DESC";
        
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Tarefa tarefa = new Tarefa();
                tarefa.setId(rs.getInt("id"));
                tarefa.setTitulo(rs.getString("titulo"));
                tarefa.setDescricao(rs.getString("descricao"));
                tarefa.setStatus(rs.getString("status"));
                tarefa.setPrioridade(rs.getString("prioridade"));
                tarefa.setDataCriacao(rs.getTimestamp("data_criacao"));
                tarefa.setDataLimite(rs.getDate("data_limite"));
                tarefa.setDataConclusao(rs.getDate("data_conclusao"));
                tarefa.setUsuarioId(rs.getInt("usuario_id"));
                tarefas.add(tarefa);
            }
        }
        return tarefas;
    }
    
    public void atualizarStatus(int tarefaId, String status, Date dataConclusao) throws SQLException {
        String sql = "UPDATE tarefas SET status = ?, data_conclusao = ? WHERE id = ?";
        
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            stmt.setDate(2, dataConclusao != null ? new java.sql.Date(dataConclusao.getTime()) : null);
            stmt.setInt(3, tarefaId);
            stmt.executeUpdate();
        }
    }
    
    public void atualizar(Tarefa tarefa) throws SQLException {
        String sql = "UPDATE tarefas SET titulo = ?, descricao = ?, prioridade = ?, data_limite = ? WHERE id = ?";
        
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setString(3, tarefa.getPrioridade());
            stmt.setDate(4, tarefa.getDataLimite() != null ? new java.sql.Date(tarefa.getDataLimite().getTime()) : null);
            stmt.setInt(5, tarefa.getId());
            stmt.executeUpdate();
        }
    }
    
    public void deletar(int tarefaId) throws SQLException {
        String sql = "DELETE FROM tarefas WHERE id = ?";
        
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, tarefaId);
            stmt.executeUpdate();
        }
    }
    
    public List<Tarefa> listarComFiltros(int usuarioId, String status, String prioridade) throws SQLException {
        List<Tarefa> tarefas = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM tarefas WHERE usuario_id = ?");
        
        if (status != null && !status.isEmpty()) {
            sql.append(" AND status = ?");
        }
        if (prioridade != null && !prioridade.isEmpty()) {
            sql.append(" AND prioridade = ?");
        }
        sql.append(" ORDER BY data_limite ASC");
        
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            
            int index = 1;
            stmt.setInt(index++, usuarioId);
            
            if (status != null && !status.isEmpty()) {
                stmt.setString(index++, status);
            }
            if (prioridade != null && !prioridade.isEmpty()) {
                stmt.setString(index++, prioridade);
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Tarefa tarefa = new Tarefa();
                tarefa.setId(rs.getInt("id"));
                tarefa.setTitulo(rs.getString("titulo"));
                tarefa.setDescricao(rs.getString("descricao"));
                tarefa.setStatus(rs.getString("status"));
                tarefa.setPrioridade(rs.getString("prioridade"));
                tarefa.setDataCriacao(rs.getTimestamp("data_criacao"));
                tarefa.setDataLimite(rs.getDate("data_limite"));
                tarefa.setDataConclusao(rs.getDate("data_conclusao"));
                tarefa.setUsuarioId(rs.getInt("usuario_id"));
                tarefas.add(tarefa);
            }
        }
        return tarefas;
    }
}
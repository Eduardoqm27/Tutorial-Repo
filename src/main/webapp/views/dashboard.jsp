<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<%@ page import="com.taskflow.model.Usuario" %>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - TaskFlow</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <nav class="navbar">
            <div class="nav-brand">TaskFlow</div>
            <div class="nav-menu">
                <a href="${pageContext.request.contextPath}/dashboard" class="active">Dashboard</a>
                <a href="${pageContext.request.contextPath}/tarefas">Minhas Tarefas</a>
                <a href="${pageContext.request.contextPath}/relatorios">Relatórios</a>
                <a href="${pageContext.request.contextPath}/perfil">Perfil</a>
                <a href="${pageContext.request.contextPath}/logout">Sair</a>
            </div>
            <div class="user-info">
                Olá, <%= usuario.getNome() %>!
            </div>
        </nav>
        
        <main class="main-content">
            <h2>Dashboard</h2>
            
            <div class="stats-grid">
                <div class="stat-card">
                    <h3>Total de Tarefas</h3>
                    <div class="stat-number" id="totalTarefas">0</div>
                </div>
                <div class="stat-card">
                    <h3>Concluídas</h3>
                    <div class="stat-number" id="concluidas">0</div>
                </div>
                <div class="stat-card">
                    <h3>Em Andamento</h3>
                    <div class="stat-number" id="emAndamento">0</div>
                </div>
                <div class="stat-card">
                    <h3>Atrasadas</h3>
                    <div class="stat-number" id="atrasadas">0</div>
                </div>
            </div>
            
            <div class="recent-tasks">
                <h3>Tarefas Próximas do Prazo</h3>
                <div class="task-list" id="proximasTarefas">
                    <p>Carregando...</p>
                </div>
            </div>
        </main>
    </div>
    
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
    <script>
        // Carregar dados do dashboard via AJAX
        fetch('${pageContext.request.contextPath}/api/dashboard')
            .then(response => response.json())
            .then(data => {
                document.getElementById('totalTarefas').textContent = data.total;
                document.getElementById('concluidas').textContent = data.concluidas;
                document.getElementById('emAndamento').textContent = data.emAndamento;
                document.getElementById('atrasadas').textContent = data.atrasadas;
                
                const proximasDiv = document.getElementById('proximasTarefas');
                if (data.proximas.length > 0) {
                    proximasDiv.innerHTML = data.proximas.map(tarefa => `
                        <div class="task-item">
                            <strong>${tarefa.titulo}</strong>
                            <span class="task-date">Vence em: ${tarefa.dataLimite}</span>
                        </div>
                    `).join('');
                } else {
                    proximasDiv.innerHTML = '<p>Nenhuma tarefa próxima do prazo.</p>';
                }
            });
    </script>
</body>
</html>
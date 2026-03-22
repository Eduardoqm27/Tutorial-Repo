<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Minhas Tarefas - TaskFlow</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <nav class="navbar">
            <div class="nav-brand">TaskFlow</div>
            <div class="nav-menu">
                <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                <a href="${pageContext.request.contextPath}/tarefas" class="active">Minhas Tarefas</a>
                <a href="${pageContext.request.contextPath}/relatorios">Relatórios</a>
                <a href="${pageContext.request.contextPath}/logout">Sair</a>
            </div>
        </nav>
        
        <main class="main-content">
            <div class="page-header">
                <h2>Minhas Tarefas</h2>
                <a href="${pageContext.request.contextPath}/tarefas/nova" class="btn-primary">+ Nova Tarefa</a>
            </div>
            
            <!-- Filtros -->
            <div class="filters">
                <form method="get" action="${pageContext.request.contextPath}/tarefas">
                    <select name="status">
                        <option value="">Todos os status</option>
                        <option value="PENDENTE">Pendente</option>
                        <option value="EM_ANDAMENTO">Em Andamento</option>
                        <option value="CONCLUIDA">Concluída</option>
                        <option value="ATRASADA">Atrasada</option>
                    </select>
                    
                    <select name="prioridade">
                        <option value="">Todas prioridades</option>
                        <option value="BAIXA">Baixa</option>
                        <option value="MEDIA">Média</option>
                        <option value="ALTA">Alta</option>
                        <option value="URGENTE">Urgente</option>
                    </select>
                    
                    <button type="submit" class="btn-filter">Filtrar</button>
                </form>
            </div>
            
            <!-- Lista de Tarefas -->
            <div class="task-grid">
                <c:forEach items="${tarefas}" var="tarefa">
                    <div class="task-card priority-${fn:toLowerCase(tarefa.prioridade)}">
                        <div class="task-header">
                            <h3>${tarefa.titulo}</h3>
                            <span class="status-badge status-${fn:toLowerCase(tarefa.status)}">
                                ${tarefa.status}
                            </span>
                        </div>
                        
                        <p class="task-description">${tarefa.descricao}</p>
                        
                        <div class="task-meta">
                            <span class="priority priority-${fn:toLowerCase(tarefa.prioridade)}">
                                Prioridade: ${tarefa.prioridade}
                            </span>
                            <span class="due-date">
                                Vence em: <fmt:formatDate value="${tarefa.dataLimite}" pattern="dd/MM/yyyy"/>
                            </span>
                        </div>
                        
                        <div class="task-actions">
                            <form action="${pageContext.request.contextPath}/tarefas" method="post" style="display: inline;">
                                <input type="hidden" name="action" value="atualizarStatus">
                                <input type="hidden" name="id" value="${tarefa.id}">
                                <select name="status" onchange="this.form.submit()">
                                    <option value="PENDENTE" ${tarefa.status == 'PENDENTE' ? 'selected' : ''}>Pendente</option>
                                    <option value="EM_ANDAMENTO" ${tarefa.status == 'EM_ANDAMENTO' ? 'selected' : ''}>Em Andamento</option>
                                    <option value="CONCLUIDA" ${tarefa.status == 'CONCLUIDA' ? 'selected' : ''}>Concluída</option>
                                </select>
                            </form>
                            
                            <a href="${pageContext.request.contextPath}/tarefas/editar?id=${tarefa.id}" class="btn-edit">Editar</a>
                            <a href="${pageContext.request.contextPath}/tarefas/excluir?id=${tarefa.id}" 
                               class="btn-delete" onclick="return confirm('Tem certeza?')">Excluir</a>
                        </div>
                    </div>
                </c:forEach>
            </div>
            
            <c:if test="${empty tarefas}">
                <div class="empty-state">
                    <p>Nenhuma tarefa encontrada.</p>
                    <a href="${pageContext.request.contextPath}/tarefas/nova" class="btn-primary">Criar primeira tarefa</a>
                </div>
            </c:if>
        </main>
    </div>
</body>
</html>
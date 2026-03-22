<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TaskFlow - Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="login-page">
    <div class="login-container">
        <div class="login-box">
            <h1>TaskFlow</h1>
            <p class="subtitle">Sistema de Controle de Tarefas</p>
            
            <% if (request.getAttribute("erro") != null) { %>
                <div class="alert alert-error">
                    <%= request.getAttribute("erro") %>
                </div>
            <% } %>
            
            <form action="${pageContext.request.contextPath}/login" method="post" class="login-form">
                <div class="form-group">
                    <label for="email">E-mail:</label>
                    <input type="email" id="email" name="email" required 
                           placeholder="Digite seu e-mail">
                </div>
                
                <div class="form-group">
                    <label for="senha">Senha:</label>
                    <input type="password" id="senha" name="senha" required 
                           placeholder="Digite sua senha">
                </div>
                
                <button type="submit" class="btn-login">Entrar</button>
            </form>
            
            <div class="demo-info">
                <p><strong>Credenciais de demonstração:</strong></p>
                <p>admin@taskflow.com / admin123</p>
                <p>joao@taskflow.com / 123456</p>
            </div>
        </div>
    </div>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>SISTFD</title>
<script type="text/javascript" src="js/jquery.js"></script>
<script type="text/javascript" src="js/funcoes.js"></script>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
</head>
<body>
<div id="faixa"><img alt="logo" src="images/SISTFD.png" width="100px;"></div>
<div id="faixaFina"></div>
<div id="faixaEstreita"></div>
<div id="log">
<h4>Sistema de Tratamento Fora de Domicílio</h4>
<label>Login:</label><input type="text" name="login" id="login"><br><br>
<label>Senha:</label><input type="password" name="senha" id="senha"><br><br>
<input type="submit" value="Logar" onclick="logar()" style="width: 60px; margin-left: 90px;">
</div>

</body>
</html>
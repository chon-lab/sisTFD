<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>SISTFD</title>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<script type="text/javascript" src="js/jquery.js"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
<script type="text/javascript" src="js/funcoes.js"></script>
</head>
<body>
<%@include file="pagina/menuAdm.html"%>
<br>
<div id="corpo">
<h3>Cadastro de servidor público</h3><br><br>
<label>Nome:</label><input type="text" name="nome" id="nome" size="60"><br><br>

<label>Login:</label><input type="text" name="login" id="login" size="24"><br><br>

<label>Matrícula:</label><input type="text" name="matricula" id="matricula"><br><br>

<label>Perfil:</label>
<select id="tipo">
	<option value="nulo">Selecione uma opção</option>
	<option value="adm">Administrador</option>
	<option value="atendente">Atendente</option>
</select>
<br><br>

<label>Senha:</label><input type="password" name="senha" id="senha" maxlength="6"><br><br>

<label>Confir.:</label><input type="password" name="confirmacao" id="confirmacao" maxlength="6"><br><br><br>

<input type="submit" value="Salvar" onclick="cadastrarServidor()" style="width: 60px; margin-left: 100px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelarAdm()" width="60px;" >

</div>

</body>
</html>
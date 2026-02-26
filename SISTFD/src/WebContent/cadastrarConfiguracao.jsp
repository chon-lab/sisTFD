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
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
</head>
<body>
<%@include file="pagina/menuAdm.html"%>
<br>
<div id="corpo">
<h3>Cadastro de configuração</h3><br><br>
<label>Qtd. Máxima de Passageiros:</label><input type="text" name="qtdPas" id="qtdPas" size="5"><br><br>

<label>Valor Máximo do Reembolso:</label><input type="text" name="vReembolso" id="vReembolso" size="5"><br><br>

<input type="submit" value="Salvar" onclick="cadastrarConfiguracao()" style="width: 60px; margin-left: 100px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelarAdm()" width="60px;" >
</div>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>SISTFD</title>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<script type="text/javascript" src="js/jquery.js"></script>
<script type="text/javascript" src="js/jquery.mask.min.js"/></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
<script type="text/javascript" src="js/funcoes.js"></script>
<script type="text/javascript">
jQuery(document).ready(function($){
$("#cep").mask("99999-999");
});    
</script>
</head>
<body>
<%@include file="pagina/menu.html"%>
<br>
<div id="corpo">
<h3>Cadastro de Unidade de Saúde</h3><br><br>
<label>Nome:</label><input type="text" name="nome" id="nome" size="64"><br><br>

<label>Endereço:</label><input type="text" name="endereco" id="endereco" size="60"><br><br>

<label>Número:</label><input type="text" name="numero" id="numero" size="3">&nbsp;

<label>Bairro:</label><input type="text" name="bairro" id="bairro">&nbsp;

<label>CEP:</label><input type="text" name="cep" id="cep" size="15"><br><br>

<label>Complemento:</label><input type="text" name="complemento" id="complemento" size="55"><br><br>

<label>Municipio:</label><input type="text" name="municipio" id="municipio" size="25">&nbsp;&nbsp;

<label>Estado:</label>
<select id="estado">
<option value="nulo">Selecione uma opção</option>
<option value="es">ES</option>
<option value="rj">RJ</option>
<option value="sp">SP</option>
</select>

<br><br>
<input type="submit" value="Salvar" onclick="cadastrarUS()" width="60px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" >
</div>

</body>
</html>
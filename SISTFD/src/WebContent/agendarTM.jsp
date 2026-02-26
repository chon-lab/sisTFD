<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>SISTFD</title>
<script type="text/javascript" src="js/funcoes.js"></script>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<script type="text/javascript" src="js/jquery.js"></script>
<script type="text/javascript" src="js/jquery.mask.min.js"/></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">

<script type="text/javascript">
jQuery(document).ready(function($){
$("#hora").mask("99:99"); 
$("#dAgendamento").mask("99/99/9999"); 
});    
</script>

</head>
<body>
<%@include file="pagina/menu.html"%>
<br>
<div id="corpo">
<h3>Agendamento de Tratamento Médico</h3><br><br>
<c:if test="${idTM != null}"> 
<input type="hidden" name="idTM" id="idTM"  value="${idTM}">

<c:if test="${listaUS != null}" >
   <label>Unidade de Saúde:</label>
    <select id="unidadeExecutante">
    <option value="nulo">Selecione uma opção</option>
     <c:forEach var="us" items="${listaUS}" >
		<option value="${us.id}">${us.nome}</option>					
 	    </c:forEach>
    </select>
</c:if>
<br><br>
<label>Data:</label>
<input type="text" name="dAgendamento" id="dAgendamento" size="10"> &nbsp;&nbsp;

<label>Hora:</label>
<input type="text" name="hora" id="hora" size="10"><br><br> 

<label>Origem:</label>
<select name="oAgendamento" id="oAgendamento">
	<option value="nulo">Selecione uma opção</option>
	<option value="oficio">Ofício</option>
	<option value="ser">SER</option>
	<option value="sisreg">SISREG</option>
	<option value="telefone">Telefone</option>
	<option value="trs">TRS</option>
</select>

<p><label>Observação:</label></p>
<textarea rows="6" cols="50" id="observacao"></textarea><br><br>

<input type="submit" value="Salvar" onclick="cadastrarAgendamentoTM()" width="60px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" >
</c:if>
</div>

</body>
</html>
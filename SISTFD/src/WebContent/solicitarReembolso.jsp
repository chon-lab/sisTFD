<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@page import="java.io.PrintWriter"%><html>
<head>
<title>SISTFD</title>
<link rel="stylesheet" href="css/jquery-ui.css"/>
<script type="text/javascript" src="js/jquery.js"></script>
<script src="js/jquery-ui.js"></script>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
 <script>
$(function() {
	$("#dt").datepicker({
		dateFormat:'dd/mm/yy',
        changeMonth: true,
        changeYear: true,
        showOtherMonths: true,
        selectOtherMonths: true,
        dayNames: ['Domingo','Segunda','Terça','Quarta','Quinta','Sexta','Sábado','Domingo'],
        dayNamesMin: ['D','S','T','Q','Q','S','S','D'],
        dayNamesShort: ['Dom','Seg','Ter','Qua','Qui','Sex','Sáb','Dom'],
        monthNames: ['Janeiro','Fevereiro','Março','Abril','Maio','Junho','Julho','Agosto','Setembro','Outubro','Novembro','Dezembro'],
        monthNamesShort: ['Jan','Fev','Mar','Abr','Mai','Jun','Jul','Ago','Set','Out','Nov','Dez']
    });
});
</script>
<script type="text/javascript" src="js/funcoes.js"></script>
</head>
<body>
<%@include file="pagina/menu.html"%>
<br>
<% 
if(request.getParameter("idPaciente") != null && request.getParameter("idTM") != null){
	String idPaciente=request.getParameter("idPaciente");
	String idTM=request.getParameter("idTM");
	out.print(idPaciente);
	out.print(idTM);
	
%>
<div id="corpo">
<h3>Solicitação de Reembolso</h3><br><br>

<input type="hidden" name="idPaciente" id="idPaciente"  value="<%out.print(idPaciente);%>">
<input type="hidden" name="idTM" id="idTM"  value="<%out.print(idTM);%>">

<div style="margin-bottom: 40px">
	<label>Data:</label><input type="text" id="dt" name="dt" readonly="readonly">
	<label>Tipo:</label>
	<select id="tipo">
		<option value="nulo">Selecione uma opção</option>
		<option value="alimentacao">alimentação</option>
		<option value="hospedagem">hospedagem</option>
		<option value="transporte">transporte</option>
	</select>
	<label>Valor:</label> <input type="text" name="valor" id="valor" /><br><br>
	<input type='button' value='Adicionar' onclick='adicionar()' />	
</div>

<table id='tbNF' border='0' width='40%' style="text-align: center;">
	<thead>
		<tr style='background-color: #FBF6F7'>
			<td><strong>Data</strong></td>
			<td><strong>Tipo</strong></td>
			<td><strong>Valor</strong></td>
			<td width="5%"><strong>Excluir</strong></td>
		</tr>
	</thead>
	<tbody id="nf" style="text-align: center;">
	</tbody>
</table>
<br><br>

<label>Acompanhante:</label>
<input type="checkbox" id="acompanhante" name="acompanhante"><br><br>

<label>Total:</label>
<input type='text' id='total' value="0" readonly="readonly" size="8">

<p><input type='button' value='Salvar' onclick='salvarReembolso()' width="60px;" />&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" ></p>

</div>
<%} %>
</body>
</html>
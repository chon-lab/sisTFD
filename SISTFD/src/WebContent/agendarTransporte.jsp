<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"><link rel="stylesheet" href="css/jquery-ui.css"/>
<script type="text/javascript" src="js/jquery.js"></script>
<script src="js/jquery-ui.js"></script>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>

<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
 <script>
$(function() {
	$( "#calendario" ).datepicker({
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
<title>SISTFD</title>
</head>
<body>

<%@include file="pagina/menu.html"%>
<br>
<div id="corpo"> 
<c:if test="${idTM != null}"> 
<h3>Agendamento de Transporte</h3><br><br>
<input type="hidden" name="idTM" id="idTM"  value="${idTM}">

<c:if test="${listaUS != null}" >
   <label>Destino:</label>
    <select id="unidadeExecutante">
    <option value="nulo">Selecione uma opção</option>
     <c:forEach var="us" items="${listaUS}" >
		<option value="${us.id}">${us.nome}</option>					
 	    </c:forEach>
    </select>
</c:if>

<p>Data da Viagem:<input type="text" id="calendario" readonly="readonly"></p>
<input type="checkbox" name="acompanhante" id="acompanhante"><label>Acompanhante</label><br><br>

<p><label>Observação:</label></p>
<textarea rows="6" cols="50" id="observacao"></textarea><br><br>

<input type="submit" value="Agendar" onclick="agendarTrans()" width="60px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" >
</c:if>
</div>

</body>
</html>
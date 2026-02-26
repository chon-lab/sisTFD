<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>SISTFD</title>
<script type="text/javascript" src="js/jquery.js"></script>
<script type="text/javascript" src="js/funcoes.js"></script>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
</head>
<body>
<%@include file="pagina/menu.html"%>
<br>
<div id="corpo">
<h3>Busca de tratamentos médicos de um paciente</h3><br><br>
<form action="ListarTMController.do" method="post">
<label>Escolha uma opção:</label>
<select id="busca" name="busca">
<option value="nome">Nome do Paciente</option>
<option value="nTFD"> Número TFD</option>
</select>
<label>Buscar por:</label>
<input type="text" name="valorBusca" id="valorBusca">
<input type="submit" value="Buscar">
 </form>
<br>
<c:if test="${listaPaciente != null}" >
<br><h4 style="color: #4169E1">Registros de tratamentos médicos localizados</h4><br>
 <c:forEach var="paciente" items="${listaPaciente}" >
	<div>
	<label>Nome:</label><input value="${paciente.nome}" id="nome" readonly="readonly" size="50"><br><br>
	<label>CNS:&nbsp;</label><input value="${paciente.CNS}" id="cns" readonly="readonly" size="15">
	
	<br><br><h5 style="color: #4169E1">Tratamentos médicos solicitados</h5><br>
	<c:forEach var="tm" items="${paciente.listaTM}">
	<label>Número TFD:</label>
	<input type="text" value="${tm.numeroTFD}" id="nTFD" name="nTFD" readonly="readonly" size="10">
	<label>Tratamento Indicado:</label>
	<input type="text" value="${tm.tratamentoIndicado}" id="tratamentoIndicado" readonly="readonly" size="30" ><br><br>
	<input type="submit" value="Alterar" onclick="">
	<input type="submit" value="Agendar" onclick="agendarTM(${tm.id})">
	<input type="submit" value="Reembolso" onclick="solicitarReembolso(${paciente.id},${tm.id})">
	<input type="submit" value="Transporte" onclick="agendarTransporte(${tm.id})"><br><br>	
	<br/>
	<hr style="border-width: 0; height: 1px; border-top-width: 1px; margin-right: 90px;"></hr><br><br>
	</c:forEach>
  </div><br><br>
  
</c:forEach>
</c:if>
</div>



</body>
</html>
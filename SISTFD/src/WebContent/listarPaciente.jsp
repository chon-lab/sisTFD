<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<script type="text/javascript" src="js/jquery.js"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
<title>SISTFD</title>
</head>

<body>
<%@include file="pagina/menu.html"%>

<div id="corpo">
<h3>Busca de Paciente</h3><br><br>
<form action="ListarPacienteController.do" method="post">
<label>Escolha uma opção:</label>
 <select id="busca" name="busca" style="width: 100px;">
  <option value="nome">Nome</option>
  <option value="CPF"> CPF</option>
 </select>
 <label>Buscar por:</label>
 <input type="text" name="valorBusca" id="valorBusca">
 <input type="submit" value="Buscar">
</form>

<br><br>
 <c:if test="${listaPaciente != null}" >
 <br><h4 style="color: #4169E1">Registros de pacientes localizados</h4><br><br>
  <c:forEach var="paciente" items="${listaPaciente}" >
	<div>
	<label>Nome:</label><input value="${paciente.nome}" id="nome" readonly="readonly" size="50"><br>
	<label>CNS:</label><input value="${paciente.CNS}" id="cns" readonly="readonly" size="30">
	<label>CPF:</label><input value="${paciente.CPF}" id="cpf">&nbsp;&nbsp;&nbsp;
	<a href="solicitarTM.jsp?id=${paciente.id}"><img alt="Solicitar Tratamento Médico" title="Solicitar Tratamento Médico" src="images/solicitar.png"></a>&nbsp;&nbsp;
	<a href="#"><img alt="Alterar Paciente" title="Alterar Paciente" src="images/alterar.png"></a>
	</div><br><br>
	<hr style="border-width: 0; height: 1px; border-top-width: 1px; margin-right: 90px;"></hr><br><br>						
 </c:forEach>
 </c:if>
</div> 
</body>
</html>
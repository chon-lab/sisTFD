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
<link rel="stylesheet" href="css/estilo.css" type="text/css">
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
</head>
<body>
<%@include file="pagina/menuAdm.html"%>
<br>
<div id="corpo">
<c:if test="${listaParametros != null}" >
<c:forEach var="parametro" items="${listaParametros}" >
<br><h4 style="color: #4169E1">Alteração de parâmetros de configuração</h4><br>
<input type="hidden" value="${parametro.id}" id="idParametro">

<label>Qtd. Máxima de Passageiros:</label>
<input type="text" value="${parametro.qtdMaxPassageiros}" name="qtdPas" id="qtdPas" size="5"><br><br>

<label>Valor Máximo do Reembolso:</label><input type="text" value="${parametro.valorMaximoReembolso}" name="vReembolso" id="vReembolso" size="5"><br><br>

<input type="submit" value="Alterar" onclick="alterarConfiguracao()" style="width: 60px; margin-left: 100px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelarAdm()" width="60px;" >
</c:forEach>
</c:if>
</div>

</body>
</html>
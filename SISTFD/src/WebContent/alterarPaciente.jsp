<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<script type="text/javascript" src="js/jquery.js"></script>
 <script type="text/javascript" src="js/funcoes.js"></script>
<title>Insert title here</title>
</head>
<body>


<c:if test="${sessionScope.pAlterar != null}">
<div>
<input type="hidden" name="id" id="id" value="${pAlterar.id}">

<label>Nome:</label><input type="text" name="nome" id="nome" value="${pAlterar.nome}"><br/>

<label>Feminino</label><input type="radio" name="sexo" value="F" id="sexo" checked="checked">

<label>Masculino</label><input type="radio" name="sexo" value="M" id="sexo"><br/>

<label>Data de Nascimento:</label><input type="text" name="dataNascimento" id="dataNascimento" value="${pAlterar.dataNascimento}"><br/>

<label>CNS:</label><input type="text" name="cns" id="cns" value="${pAlterar.CNS}"><br/>

<label>CPF:</label><input type="text" name="cpf" id="cpf" value="${pAlterar.CPF}"><br/>

<label>Nome da mãe:</label><input type="text" name="nomeMae" id="nomeMae" value="${pAlterar.nomeMae}"><br/>

<label>Nome da pai:</label><input type="text" name="nomePai" id="nomePai" value="${pAlterar.nomePai}"><br/>

<label>Endereço:</label><input type="text" name="endereco" id="endereco" value="${pAlterar.endereco}"><br/>

<label>Número:</label><input type="text" name="numero" id="numero" value="${pAlterar.numero}"><br/>

<label>bairro:</label><input type="text" name="bairro" id="bairro" value="${pAlterar.bairro}"><br/>

<label>Complemento:</label><input type="text" name="complemento" id="complemento" value="${pAlterar.complemento}"><br/>

<label>CEP:</label><input type="text" name="cep" id="cep" value="${pAlterar.CEP}"><br/>

<input type="submit" value="Alterar" onclick="alterarPaciente()">

</div>










	
 </c:if>


</body>
</html>
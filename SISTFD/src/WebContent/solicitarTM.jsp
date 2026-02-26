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

<%if(request.getParameter("id") != null){%>

<%@include file="pagina/menu.html"%>
<br>
<div id="corpo">
<h3>Solicitação de tratamento</h3><br><br>
<div>

<input type="hidden" name="paciente_id" id="paciente_id" value="<%{out.print(request.getParameter("id"));}%>">

<label>Número do TFD:</label><input type="text" name="nTFD" id="nTFD"><br><br>
<label>Especialidade:</label>
<select id="especialidade" name="especialidade">
 <option value="nulo">Selecione uma opção</option>
 <option value="cardiologista">cardiologista</option>
 <option value="dermatologista">dermatologista</option>
 <option value="gastroenterologista">gastroenterologista</option>
 <option value="otorrino">otorrino</option>
 <option value="proctologia">proctologia</option>
 <option value="urologista">urologista</option>
</select>
&nbsp;&nbsp;
		    
<label>Patologia monitorada:</label>
<select id="patologia" name="patologia">
<option value="nulo">Selecione uma opção</option>
<option value="ca mama">ca mama</option>
<option value="ca prostata">ca prostata</option>
<option value="ca útero">ca útero</option>
<option value="nenhuma">nenhuma</option>
</select>

<br><br>
<label>Diagnóstico provável:</label><input type="text" name="diagnostico" id="diagnostico" size="45"><br><br>

<label>Médico:</label><input type="text" name="medicoSolicitante" id="medicoSolicitante" size="60"><br><br><br>

<p><label>Descrição dos exames realizados:</label></p>
<textarea rows="3" cols="50" id="examesRealizados"></textarea><br><br>

<p><label>Descrição do tratamento indicado:</label></p>
<textarea rows="3" cols="50" id="TMIndicado"></textarea><br><br><br>

<input type="submit" value="Salvar" onclick="solicitarTM()" style="width: 80px;">&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" >

</div>

<%}%>
</div>

</body>
</html>
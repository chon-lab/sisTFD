<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="cederj.entity.TratamentoMedico"%>
<%@page import="java.util.List"%>
<%@page import="cederj.entity.Agendamento"%>
<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="java.util.Iterator"%>
<%@page import="cederj.entity.AgendamentoTratamentoMedico"%><html>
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
<%@include file="pagina/menu.html"%>
<br>
<div id="corpo">
<h3>Listar agendamentos de um tratamento médico</h3><br><br>	
<form action="ListarAgendamentosController.do" method="post">
 <input type="hidden" value="listarAgendamentosTM" id="pag" name="pag">
 <label>Número TFD:</label> <input type="text" name="nTFD" id="nTFD">
 <input type="submit" value="Buscar">
</form>
 <br><br><br>
 <%TratamentoMedico tm =(TratamentoMedico)request.getAttribute("tm");
 	if(tm != null){%>

	<br><br><h4 style="color: #4169E1">Dados da solicitação</h4><br><br>
 	<label>Paciente:</label><input type="text" value="<%out.print(tm.getPaciente().getNome()); %>" readonly="readonly" size="60"><br><br>
	<label>Número TFD:</label><input type="text" id="TFD" name="TFD" value="<%out.print(tm.getNumeroTFD());%>" readonly="readonly">&nbsp;&nbsp;
	<label>Tratamento Médico:</label><input type="text" value="<%out.print(tm.getTratamentoIndicado());%>" readonly="readonly">
	<input type="hidden" id="idTM" name="idTM" value="<%out.print(tm.getId());%>"><br><br>
	
	<br><br><h4 style="color: #4169E1">Agendamentos realizados</h4><br><br>
   <% List<Agendamento> listaAgendamento = tm.getListaAgendamento();
		for(Agendamento agendamento : listaAgendamento){
			if(agendamento instanceof AgendamentoTratamentoMedico){
			AgendamentoTratamentoMedico aTM = (AgendamentoTratamentoMedico)agendamento;
			%>
			<label>Data do Agendamento</label>
			<input type="text" value="<%out.print(aTM.getDataAgendamento()); %>" size="10" id="dataAgendamento" name="dataAgendamento" readonly="readonly">&nbsp;&nbsp;
		    <label>Hora:</label>		    
		    <input type="text" value="<%out.print(aTM.getHora()); %>" id="hora" name="hora" readonly="readonly" size="5"><br><br>
		    <label>Unidade de Saúde:</label>
		    <input type="text" value="<%out.print(aTM.getUnidadesaude().getNome()); %>" readonly="readonly">&nbsp;&nbsp;&nbsp;&nbsp;
		    <input type="submit" value="Excluir" onclick="excluirAgendamentoTM(<%out.print(aTM.getId());%>)">&nbsp;&nbsp;
		     <input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" ><br><br>
		     <hr style="border-width: 0; height: 1px; border-top-width: 1px; margin-right: 90px;"></hr>
		   
		    <br><br>
		<%	}			
		}
%>	 
		
</div>
<%} %>

</body>
</html>
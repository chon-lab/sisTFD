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
<script type="text/javascript" src="js/jquery.mask.min.js"/></script>
<script type="text/javascript" src="js/funcoes.js"></script>
<script type="text/javascript">
jQuery(document).ready(function($){
$("#cns").mask("999.999.999.9999.99");
});    
</script>
</head>
<body>
<body>
<%@include file="pagina/menu.html"%>
<br>
<div id="corpo">
<h3>Gerar relatório dos tratamentos médicos solicitados por um paciente</h3><br><br>
<div>
<label>CNS:</label>
<input type="text" id="cns" name="cns">&nbsp;&nbsp;
<input type="submit" value="Gerar PDF" onclick="gerarRelatorioTMPorPaciente()" width="60px;">&nbsp;&nbsp;
<input type="button" value="Cancelar" onclick="cancelar()" width="60px;" ><br><br>
</div>
</div>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>SISTFD</title>

<link rel="stylesheet" href="css/style.css" type="text/css" media="screen, projection"/>
<link rel="stylesheet" href="css/estilo.css" type="text/css">
<script type="text/javascript" src="js/jquery.js"></script>
<script type="text/javascript" src="js/funcoes.js"></script>
<script type="text/javascript" src="js/jquery.mask.min.js"/></script>
<script type="text/javascript" language="javascript" src="js/jquery.dropdownPlain.js"></script>

<script type="text/javascript">
jQuery(document).ready(function($){
$("#nTel").mask("(99) 99999-9999"); 
$("#dataNascimento").mask("99/99/9999"); 
$("#cns").mask("999.999.999.9999.99");
$("#cpf").mask("999.999.999-99");
$("#cep").mask("99999-999");
});    
</script>
</head>

<body>
<%@include file="pagina/menu.html"%>
<br>

<div id="corpo">
<h3>Cadastro de Paciente</h3><br><br>	

<label>Nome:</label><input type="text" name="nome" id="nome" size="50"><br><br>

<label>Sexo:&nbsp;</label><label>Feminino&nbsp;</label><input type="radio" name="sexo" value="F" id="sexo" >

<label>&nbsp;Masculino</label>&nbsp;<input type="radio" name="sexo" value="M" id="sexo"><br><br>

<label>Data de Nascimento:</label><input type="text" name="dataNascimento" id="dataNascimento"><br><br>

<label>CNS:</label><input type="text" name="cns" id="cns"><br/><br>

<label>CPF:</label><input type="text" name="cpf" id="cpf"><br/><br>

<label>Mãe:</label><input type="text" name="nomeMae" id="nomeMae" size="50"><br/><br>

<label>Pai:&nbsp;&nbsp;</label><input type="text" name="nomePai" id="nomePai" size="50"><br/><br>

<label>Endereço:</label><input type="text" name="endereco" id="endereco" size="70"><br/><br>

<label>Número:</label><input type="text" name="numero" id="numero" size="5">&nbsp;&nbsp;

<label>Bairro:</label><input type="text" name="bairro" id="bairro">&nbsp;&nbsp;

<label>CEP:</label><input type="text" name="cep" id="cep">&nbsp;&nbsp;<br/><br>

<label>Complemento:</label><input type="text" name="complemento" id="complemento" size="50"><br><br>

<br><h4>Contatos Telefônicos</h4><br><br>
<div style="margin-bottom: 30px">
	<label>Tipo:</label>
	<select id="tipo">
		<option value="nulo">Selecione uma opção</option>
		<option value="celular">Celular</option>
		<option value="comercial">Comercial</option>
		<option value="outros">Outros</option>
		<option value="residencial">Residencial</option>
	</select>
	<label>Número:</label> <input type="text" name="nTel" id="nTel" />
	<input type='button' value='Adicionar' onclick='adicionarTelefone()' />

</div>

<table id='tbTelefone' border='0' width='30%' style="text-align: center; margin-left: 50px;">
	<thead>
		<tr style='background-color: #FBF6F7'>
			<td><strong>Tipo</strong></td>
			<td><strong>Número</strong></td>
			<td width="5%"><strong>Excluir</strong></td>
		</tr>
	</thead>
	<tbody id="nTelefone" style="text-align: center;">
	</tbody>
</table>
<br/>
<br/>
<br/>

<div style="margin-left: 200px; ">
<input type="submit" value="Salvar" onclick="cadastrarPaciente()" width="60px;" >&nbsp;&nbsp;
<input type="button"   value="Cancelar" onclick="cancelar()" width="60px;" >
</div>

</div>

</body>
</html>
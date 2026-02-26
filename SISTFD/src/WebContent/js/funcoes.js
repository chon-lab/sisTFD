//Variaveis globais
soma = 0;

// Adiciona linhas a tabela de nota fiscal
function adicionar() {
	var valor = document.getElementById('valor').value;
	if (isNumber(valor)) {
		tbl = document.getElementById("tbNF");
		var novaLinha = tbl.insertRow(-1);
		var novaCelula;

		var campos = new Array('dt', 'tipo', 'valor');
		
		if(verificarPreenchimento(campos)){
			soma = soma + parseFloat(valor);
			document.getElementById('total').value = soma;
			
			for ( var i = 0; i < campos.length; i++) {
			novaCelula = novaLinha.insertCell(i);
			novaCelula.align = "left";
			var elemento = document.createElement('input');
			elemento.setAttribute('type', 'text');
			elemento.setAttribute('value', document.getElementById(campos[i]).value);
			elemento.setAttribute('readonly', 'readonly');			
			elemento.setAttribute('style', 'text-align: center');
			novaCelula.appendChild(elemento);
			}
		
			novaCelula2 = novaLinha.insertCell(3);
			novaCelula2.align = "left";
			var btnExcluir = document.createElement('input');
			btnExcluir.setAttribute('type', 'button');
			btnExcluir.onclick = function() {
				deleteLinhaReembolso(this.parentNode.parentNode.rowIndex);
			};
			btnExcluir.setAttribute('value', 'Excluir');
			novaCelula2.appendChild(btnExcluir);
		
			$('#dt').val('');
			$('#valor').val('');
			$('#tipo').val('nulo');
			
			
		}else{
			alert("Por favor preencha os campos corretamente.");
		}
				
	}
}


function adicionarTelefone() {
		tbl = document.getElementById("tbTelefone");
		var novaLinha = tbl.insertRow(-1);
		var novaCelula;

		var campos = new Array('tipo', 'nTel');
		if(verificarPreenchimento(campos)){
		for ( var i = 0; i < campos.length; i++) {
			novaCelula = novaLinha.insertCell(i);
			novaCelula.align = "left";
			var elemento = document.createElement('input');
			elemento.setAttribute('type', 'text');
			elemento.setAttribute('value', document.getElementById(campos[i]).value);
			elemento.setAttribute('readonly', 'readonly');			
			elemento.setAttribute('style', 'text-align: center');
			novaCelula.appendChild(elemento);
			}
			novaCelula2 = novaLinha.insertCell(2);
			novaCelula2.align = "left";
			var btnExcluir = document.createElement('input');
			btnExcluir.setAttribute('type', 'button');
			btnExcluir.onclick = function() {
				deleteLinhaTelefone(this.parentNode.parentNode.rowIndex);
			};
			btnExcluir.setAttribute('value', 'Excluir');
			novaCelula2.appendChild(btnExcluir);
		
			$('#nTel').val('');
			$('#tipo').val('nulo');
		}else{
			alert("Por favor preencha os campos corretamente.");
		}
	}

function verificarPreenchimento(arrayCampos){
	var camposPreenchidos=true;
	for ( var i = 0; i < arrayCampos.length; i++) {
		var valor= document.getElementById(arrayCampos[i]).value;
		if((valor.length == 0) || valor == 'nulo'){
			camposPreenchidos=false;
		}
	}
	return camposPreenchidos;
}
	

function deleteLinhaTelefone(i){
	document.getElementById('tbTelefone').deleteRow(i);
}
	
function deleteLinhaReembolso(i) {
	document.getElementById('tbNF').deleteRow(i);
}

function salvarReembolso() {
	var totalGeral = document.getElementById('total').value;
	var idPaciente = document.getElementById("idPaciente").value;
	var idTM = document.getElementById("idTM").value;
	
	var inputs = new Array();
	$('table input[type=text]').each(function()
	{	inputs.push($(this).val());
	});

	var acompanhante = "nao";
	if (document.getElementById('acompanhante').checked == true) {
		acompanhante = "sim";
	}
	
	 var array = JSON.stringify(inputs);
	
	if (inputs.length > 0){
		    $.ajax({
					url : "SolicitarReembolsoController.do",
					method : "POST",
					async : false,
					data : {
						acompanhante : acompanhante,
						totalGeral : totalGeral,
						arrayNF : array,
						idPaciente : idPaciente,
						idTM : idTM
				},
					dataType : "json",
					success : function(retorno) {
						if (retorno.sucesso === true) {
							if (retorno.mensagem == null) {
								$('table input').each(function()
								 {	
									$(this).remove();
								 });
								$('#total').val(0);
								$(":checkbox").each(function() {
									$(this).prop( {
										checked : false
									});
								});							
								alert("Cadastro com sucesso.");
							} else {
								alert(retorno.mensagem);
							}
						} else {
							alert("Um erro inesperado ocorreu ao solicitar reembolso:"+retorno.mensagem);
							
						}
					},
					error : function() {
						alert("Erro ao solicitar o reembolso!");
					}

				});
	} else {
		alert("Informe pelo menos uma nota fiscal para o reembolso.");
	}
}

function isNumber(n) {
	var erro = !isNaN(parseFloat(n)) && isFinite(n);
	if (erro == false) {
		alert("Insira um valor númerico.");
	}
	return erro;
}

function cadastrarPaciente() {
	var nome = $('#nome').val();
	var sexo = $('#sexo').val();
	var dataNascimento = $('#dataNascimento').val();
	var cns = $('#cns').val();
	var cpf = $('#cpf').val();
	var nomeMae = $('#nomeMae').val();
	var nomePai = $('#nomePai').val();
	var endereco = $('#endereco').val();
	var numero = $('#numero').val();
	var bairro = $('#bairro').val();
	var complemento = $('#complemento').val();
	var cep = $('#cep').val();
	
	var inputs = new Array();
	$('table input[type=text]').each(function()
	{	  inputs.push($(this).val());
	});

	var arrayTelefone = JSON.stringify(inputs);
	

	if(inputs.length >0){
	if (nome.length > 0 && sexo.length > 0 && dataNascimento.length > 0
			&& cns.length > 0 && nomeMae.length > 0 && nomePai.length > 0
			&& endereco.length > 0 && numero.length > 0 && bairro.length > 0
			&& cep.length > 0) {
		$.ajax( {
			url : "CadastrarPacienteController.do",
			method : "POST",
			async : false,
			data : {
				nome : nome,
				sexo : sexo,
				dataNascimento : dataNascimento,
				cns : cns,
				cpf : cpf,
				nomeMae : nomeMae,
				nomePai : nomePai,
				endereco : endereco,
				numero : numero,
				bairro : bairro,
				complemento : complemento,
				cep : cep,
				arrayTelefone : arrayTelefone
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#nome').val('');
						$(":radio").each(function() {
							$(this).prop( {
								checked : false
							});
						});
						$('table input').each(function()
						 {	
							$(this).remove();
						 });
						$('#dataNascimento').val('');
						$('#cns').val('');
						$('#cpf').val('');
						$('#nomeMae').val('');
						$('#nomePai').val('');
						$('#endereco').val('');
						$('#numero').val('');
						$('#bairro').val('');
						$('#complemento').val('');
						$('#cep').val('');
						alert("Cadastro com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert("Um erro inesperado ocorreu ao cadastrar paciente!");
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao cadastrar paciente!");
			}

		});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
  }else{
	  alert("Por favor, informe pelo menos um telefone para contato.");
  }
}

function alterarPaciente() {
	var id = $('#id').val();
	var nome = $('#nome').val();
	var sexo = $('#sexo').val();
	var dataNascimento = $('#dataNascimento').val();
	var cns = $('#cns').val();
	var cpf = $('#cpf').val();
	var nomeMae = $('#nomeMae').val();
	var nomePai = $('#nomePai').val();
	var endereco = $('#endereco').val();
	var numero = $('#numero').val();
	var bairro = $('#bairro').val();
	var complemento = $('#complemento').val();
	var cep = $('#cep').val();

	if (id.length > 0 && nome.length > 0 && sexo.length > 0
			&& dataNascimento.length > 0 && cns.length > 0
			&& nomeMae.length > 0 && nomePai.length > 0 && endereco.length > 0
			&& numero.length > 0 && bairro.length > 0 && cep.length > 0) {
		$.ajax( {
			url : "AlterarPacienteController.do",
			method : "POST",
			async : false,
			data : {
				id : id,
				nome : nome,
				sexo : sexo,
				dataNascimento : dataNascimento,
				cns : cns,
				cpf : cpf,
				nomeMae : nomeMae,
				nomePai : nomePai,
				endereco : endereco,
				numero : numero,
				bairro : bairro,
				complemento : complemento,
				cep : cep
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#nome').val('');
						$(":radio").each(function() {
							$(this).prop( {
								checked : false
							});
						});
						$('#dataNascimento').val('');
						$('#cns').val('');
						$('#cpf').val('');
						$('#nomeMae').val('');
						$('#nomePai').val('');
						$('#endereco').val('');
						$('#numero').val('');
						$('#bairro').val('');
						$('#complemento').val('');
						$('#cep').val('');
						alert("Alteração com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert("Um erro inesperado ocorreu ao alterar paciente!");
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao alterar paciente!");
			}

		});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function solicitarTM() {
	var pacienteId = $('#paciente_id').val();
	var nTFD = $('#nTFD').val();
	var especialidade = $('#especialidade').val();
	var patologia = $('#patologia').val();
	var diagnostico = $('#diagnostico').val();
	var examesRealizados = $('#examesRealizados').val();
	var TMIndicado = $('#TMIndicado').val();
	var medicoSolicitante = $('#medicoSolicitante').val();
	
	
	if (nTFD.length > 0 && especialidade != 'nulo' && patologia != 'nulo'
			&& diagnostico.length > 0 && examesRealizados.length > 0
			&& TMIndicado.length > 0 && medicoSolicitante.length > 0) {
		   $.ajax( {
					url : "SolicitarTMController.do",
					method : "POST",
					async : false,
					data : {

						pacienteId : pacienteId,
						nTFD : nTFD,
						especialidade : especialidade,
						patologia : patologia,
						diagnostico : diagnostico,
						examesRealizados : examesRealizados,
						TMIndicado : TMIndicado,
						medicoSolicitante : medicoSolicitante						
					},
					dataType : "json",
					success : function(retorno) {
						if (retorno.sucesso === true) {
							if (retorno.mensagem == null) {
								$('#nTFD').val('');
								$('#especialidade').val('');
								$('#patologia').val('');
								$('#diagnostico').val('');
								$('#examesRealizados').val('');
								$('#TMIndicado').val('');
								$('#medicoSolicitante').val('');

								alert("Cadastro com sucesso.");
							} else {
								alert(retorno.mensagem);
							}
						} else {
							alert("Um erro inesperado ocorreu ao solicitar tratamento médico!");
							alert(retorno.mensagem);
						}
					},
					error : function() {
						alert("Erro ao solicitar tratamento médico!");
					}

				});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function cancelar() {
	window.location = "index.jsp";
}

function cancelarAdm() {
	window.location = "indexAdm.jsp";
}

function agendarTM(idTM) {
	window.location = "ListarUnidadeSaudeController.do?idTM="+idTM+"&pag=agendarTM";
}

function agendarTransporte(idTM) {
	window.location="ListarUnidadeSaudeController.do?idTM="+idTM+"&pag=agendarTransporte";
}

function solicitarReembolso(idPaciente, idTM) {
	window.location = "solicitarReembolso.jsp?idPaciente=" + idPaciente
			+ "&idTM=" + idTM;

}

function cadastrarAgendamentoTM() {
	var idTM = $('#idTM').val();
	var dAgendamento = $('#dAgendamento').val();
	var hora = $('#hora').val();
	var oAgendamento = $('#oAgendamento').val();
	var observacao = $('#observacao').val();
	var unidadeExecutante = $('#unidadeExecutante').val();
	
	if(dAgendamento.length > 0 && hora.length > 0 && oAgendamento != 'nulo'&& unidadeExecutante != 'nulo') {
		   $.ajax({
					url : "CadastrarAgendamentoTMController.do",
					method : "POST",
					async : false,
					data : {
						idTM : idTM,
						dAgendamento : dAgendamento,
						hora : hora,
						oAgendamento : oAgendamento,
						observacao : observacao,
						unidadeExecutante:unidadeExecutante
					},
					dataType : "json",
					success : function(retorno) {
						if (retorno.sucesso === true) {
							if (retorno.mensagem == null) {
								$('#idTFD').val('');
								$('#dAgendamento').val('');
								$('#hora').val('');
								$('#oAgendamento').val('nulo');
								$('#observacao').val('');
								$('#unidadeExecutante').val('nulo');

								alert("Cadastro com sucesso.");
							} else {
								alert(retorno.mensagem);
							}
						} else {
							alert("Um erro inesperado ocorreu ao cadastrar agendamento de tratamento médico!");
							alert(retorno.mensagem);
						}
					},
					error : function() {
						alert("Erro ao cadastrar agendamento de tratamento médico!");
					}

				});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function cadastrarServidor() {
	var nome = $('#nome').val();
	var login = $('#login').val();
	var matricula = $('#matricula').val();
	var senha = $('#senha').val();
	var confirmacao = $('#confirmacao').val();
	var tipo = $('#tipo').val();

	if (nome.length > 0 && login.length > 0 && matricula.length > 0
			&& senha.length > 0 && tipo != "nulo") {
		$.ajax( {
			url : "CadastrarServidorController.do",
			method : "POST",
			async : false,
			data : {
				nome : nome,
				login : login,
				matricula : matricula,
				senha : senha,
				tipo : tipo

			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#nome').val('');
						$('#matricula').val('');
						$('#login').val('');
						$('#senha').val('');
						$('#confirmacao').val('');
						alert("Cadastro com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert("Um erro inesperado ocorreu ao cadastrar servidor!");
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao cadastrar servidor!");
			}

		});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function agendarTrans() {
	var acompanhante = "nao";
	if (document.getElementById('acompanhante').checked == true) {
		acompanhante = "sim";
	}
	var idTM = $('#idTM').val();
	var dataAgendamento = $('#calendario').val();
	var unidadeExecutante = $('#unidadeExecutante').val();
	var observacao = $('#observacao').val();

	if (acompanhante.length > 0 && dataAgendamento.length > 0
			&& unidadeExecutante.length > 0 && unidadeExecutante != "nulo") {
		$.ajax( {
			url : "AgendarTransporteController.do",
			method : "POST",
			async : false,
			data : {
				idTM : idTM,
				acompanhante : acompanhante,
				dataAgendamento : dataAgendamento,
				observacao : observacao,
				unidadeExecutante : unidadeExecutante
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#acompanhante').val('');
						$('#calendario').val('');
						$('#observacao').val('');
						alert("Cadastro com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao agendar transporte!");
			}

		});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function logar() {
	var login = $('#login').val();
	var senha = $('#senha').val();
	
	if (login.length > 0 && senha.length > 0) {
		$
				.ajax( {
					url : "LoginController.do",
					method : "POST",
					async : false,
					data : {
						login : login,
						senha : senha
					},
					dataType : "json",
					success : function(retorno) {
						if (retorno.sucesso === true) {
							if (retorno.mensagem == null) {
								alert("Nenhum operador foi encontrado com o login e senha informado.");
							} else {
								window.location = retorno.mensagem;
							}
						} else {
							alert(retorno.mensagem);
						}
					},
					error : function() {
						alert("Erro ao logar!");
					}

				});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function excluirAgendamentoTM(id) {
	var idTM = $('#idTM').val();
	var nTFD = $('#TFD').val();
	
	$.ajax( {
		url : "ExcluirAgendamentoTMController.do",
		method : "POST",
		async : false,
		data : {
			id : id,
			idTM : idTM
		},
		dataType : "json",
		success : function(retorno) {
			if (retorno.sucesso === true) {
				alert("Excluido com sucesso.");
				window.location = "ListarAgendamentosController.do?nTFD="
						+ nTFD + "&pag=listarAgendamentosTM";
			} else {
				alert("Erro ao excluir o agendamento:" + retorno.mensagem);
			}
		},
		error : function() {
			alert("Erro ao realizar a exclusão.");
		}
	});
}

function excluirAgendamentoTransporte(id) {
	var nTFD = $('#TFD').val();
	
	$.ajax( {
		url : "ExcluirAgendamentoTransController.do",
		method : "POST",
		async : false,
		data : {
			id : id
		},
		dataType : "json",
		success : function(retorno) {
			if (retorno.sucesso === true) {
				alert("Excluido com sucesso.");
				window.location = "ListarAgendamentosController.do?nTFD="
						+ nTFD + "&pag=listarAgendamentosTransporte";
			} else {
				alert("Erro ao excluir o agendamento:" + retorno.mensagem);
			}
		},
		error : function() {
			alert("Erro ao realizar a exclusão.");
		}
	});
}

function cadastrarUS(){
	var nome = $('#nome').val();
	var endereco = $('#endereco').val();
	var numero = $('#numero').val();
	var bairro = $('#bairro').val();
	var complemento = $('#complemento').val();
	var cep = $('#cep').val();
	var municipio = $('#municipio').val();
	var estado = $('#estado').val();

	if (nome.length > 0 && endereco.length > 0 && numero.length > 0
			&& bairro.length > 0 && cep.length > 0 && municipio.length > 0
			&& estado != 'nulo') {
		$.ajax( {
			url : "CadastrarUnidadeSaudeController.do",
			method : "POST",
			async : false,
			data : {
				nome : nome,
				endereco : endereco,
				numero : numero,
				bairro : bairro,
				cep : cep,
				complemento : complemento,
				municipio : municipio,
				estado : estado
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#nome').val('');
						$('#endereco').val('');
						$('#numero').val('');
						$('#bairro').val('');
						$('#complemento').val('');
						$('#cep').val('');
						$('#municipio').val('');
						alert("Cadastro com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert("Um erro inesperado ocorreu ao cadastrar a unidade de saude.");
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao cadastrar a unidade de saude.");
			}

		});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function cadastrarConfiguracao() {
	var qtdPas = $('#qtdPas').val();
	var vReembolso = $('#vReembolso').val();
	
	if (isNumber(qtdPas) && isNumber(vReembolso)) {
		$.ajax( {
			url : "CadastrarParametroController.do",
			method : "POST",
			async : false,
			data : {
			    qtdPas : qtdPas,
			    vReembolso : vReembolso
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#qtdPas').val('');
						$('#vReembolso').val('');
					alert("Cadastro com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert("Um erro inesperado ocorreu ao cadastrar parametros de configuracao.");
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao cadastrar parametros de configuracao.");
			}

		});
	} else {
		alert("Insira somente números.");
	}
}

function alterarConfiguracao() {
	var qtdPas = $('#qtdPas').val();
	var vReembolso = $('#vReembolso').val();
	var idParametro = $('#idParametro').val();
	
	if (isNumber(qtdPas) && isNumber(vReembolso)) {
		$.ajax( {
			url : "AlterarParametrosController.do",
			method : "POST",
			async : false,
			data : {
			    qtdPas : qtdPas,
			    vReembolso : vReembolso,
			    idParametro : idParametro
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#qtdPas').val('');
						$('#vReembolso').val('');
					alert("Alteração com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert("Um erro inesperado ocorreu ao alterar parametros de configuracao.");
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao alterar parametros de configuracao.");
			}

		});
	} else {
		alert("Insira somente números.");
	}
}

function gerarRelatorioTMPorPaciente() {
	var cns = $('#cns').val();
	if (cns.length > 0) {
		$.ajax( {
			url : "GerarRelatorioTMPorPacienteController.do",
			method : "POST",
			async : false,
			data : {
				cns : cns
			},
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
						$('#cns').val('');
					alert("Relatório gerado com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao gerar relatório.");
			}

		});
	} else {
		alert("Por favor, preencha corretamente os campos do formulário.");
	}
}

function gerarRelatorioTMAguardando() {
		$.ajax( {
			url : "GerarRelatorioTMAguardandoController.do",
			method : "POST",
			async : false,
			dataType : "json",
			success : function(retorno) {
				if (retorno.sucesso === true) {
					if (retorno.mensagem == null) {
					alert("Relatório gerado com sucesso.");
					} else {
						alert(retorno.mensagem);
					}
				} else {
					alert(retorno.mensagem);
				}
			},
			error : function() {
				alert("Erro ao gerar relatório.");
			}

		});
	}




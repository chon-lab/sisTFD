package cederj.service;

import java.util.ArrayList;
import java.util.List;

import cederj.colecao.ColecaoPaciente;
import cederj.entity.Paciente;
import cederj.excecao.ColecaoException;

public class PacienteService {

	private ColecaoPaciente colecaoPaciente;

	public PacienteService(ColecaoPaciente colecaoPaciente) {
		this.colecaoPaciente = colecaoPaciente;
	}

	public String adicionar(Paciente paciente) throws ColecaoException {

		String mensagem = null;
		String[] nomes = { paciente.getNome(), paciente.getNomeMae(),
				paciente.getNomePai() };
		if (paciente.getCPF() != null && paciente.getCPF().length() > 0) {
			if (this.buscarPacientePorCPF(paciente.getCPF()) == null) {
				if (this.colecaoPaciente.validarNomes(nomes)) {
					this.colecaoPaciente.adicionar(paciente);
				} else {
					mensagem = "O campo nome, nome da mae e do pai devem ter no minimo 5 carecteres e no maximo 30.";
				}
			} else {
				mensagem = "Ja existe um paciente cadastrado com o CPF informado.";
			}
		} else {
			if (this.buscarPacientePorNome(paciente.getNome()) == null) {
				if (this.buscarPacientePorCNS(paciente.getCNS()) == null) {
					if (this.colecaoPaciente.validarNomes(nomes)) {
						this.colecaoPaciente.adicionar(paciente);
					} else {
						mensagem = "O campo nome, nome da mae e do pai devem ter no minimo 5 carecteres e no maximo 30.";
					}
				} else {
					mensagem = "Ja existe um paciente cadastrado com o CNS informado.";
				}
			} else {
				mensagem = "Ja existe um paciente cadastrado com o nome informado.";
			}

		}

		return mensagem;
	}
	public Paciente buscarPacientePorCPF(String cpf) throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("CPF");
		listaRestricao.add(cpf);
		this.colecaoPaciente.setListaRestricao(listaRestricao);
		return (Paciente) this.colecaoPaciente.buscar();

	}

	public Paciente buscarPacientePorNome(String nome) throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("nome");
		listaRestricao.add(nome);
		this.colecaoPaciente.setListaRestricao(listaRestricao);
		return (Paciente) this.colecaoPaciente.buscar();

	}

	public Paciente buscarPacientePorCNS(String cns) throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("CNS");
		listaRestricao.add(cns);
		this.colecaoPaciente.setListaRestricao(listaRestricao);
		return (Paciente) this.colecaoPaciente.buscar();

	}

	public String gerarRelatorioTMPorPaciente(String cns) throws ColecaoException {
		String mensagem = null;
		Paciente paciente = this.buscarPacientePorCNS(cns);
		if (paciente != null) {
			GeracaoArquivoService gArqService = new GeracaoArquivoService();
			gArqService.gerarTMPorPaciente(paciente);

		} else {
			mensagem = "Nenhum tratamento médico foi solicitado.";
		}
		return mensagem;
	}

	public List<Paciente> listarPacienteIlike(String nomeCampo,
			String valorBusca) throws ColecaoException {
		this.colecaoPaciente.setCampoOrdenacao("nome");
		return (List<Paciente>) this.colecaoPaciente.todosIlike(nomeCampo,
				valorBusca);

	}

}
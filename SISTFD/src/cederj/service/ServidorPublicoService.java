package cederj.service;

import java.util.ArrayList;
import java.util.List;

import cederj.colecao.ColecaoServidor;

import cederj.entity.ServidorPublico;
import cederj.excecao.ColecaoException;

public class ServidorPublicoService {

	private ColecaoServidor colecaoServidor;

	public ServidorPublicoService(ColecaoServidor colecaoServidor) {
		this.colecaoServidor = colecaoServidor;
	}

	public String adicionar(ServidorPublico servidor) throws ColecaoException {
		String mensagem = null;
		if (this.buscarServidorPorLogin(servidor.getLogin()) == null) {
			if (this.colecaoServidor.validarLogin(servidor.getLogin())) {
				if (this.colecaoServidor.validarSenha(servidor.getSenha())) {
					this.colecaoServidor.adicionar(servidor);
				} else {
					mensagem = "A senha deve conter 6 caracteres.";
				}
			} else {
				mensagem = "O login deve ter no minimo 6 caracteres e no maximo 12 caracteres.";
			}
		} else {
			mensagem = "Login ja existe no Banco de Dados";
		}
		return mensagem;
	}


	public Object buscarServidor(String login, String senha)
			throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("login");
		listaRestricao.add(login);
		listaRestricao.add("senha");
		listaRestricao.add(senha);
		this.colecaoServidor.setListaRestricao(listaRestricao);
		return this.colecaoServidor.buscar();
	}

	public ServidorPublico buscarServidorPorLogin(String login)
			throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("login");
		listaRestricao.add(login);
		this.colecaoServidor.setListaRestricao(listaRestricao);
		return (ServidorPublico) this.colecaoServidor.buscar();
	}

}

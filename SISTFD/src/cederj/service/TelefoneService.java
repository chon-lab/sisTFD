package cederj.service;

import cederj.colecao.ColecaoTelefone;
import cederj.entity.Telefone;
import cederj.excecao.ColecaoException;

public class TelefoneService {

	ColecaoTelefone colecaoTelefone;

	public TelefoneService(ColecaoTelefone colecaoTelefone) {
		this.colecaoTelefone = colecaoTelefone;
	}

	public String adicionar(Telefone telefone) throws ColecaoException {
		String mensagem = null;
		this.colecaoTelefone.adicionar(telefone);
		return mensagem;
	}

}

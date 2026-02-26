package cederj.service;

import java.util.List;

import cederj.colecao.ColecaoParametrosConfiguracao;
import cederj.entity.ParametrosConfiguracao;

import cederj.excecao.ColecaoException;

public class ParametrosConfiguracaoService {

	ColecaoParametrosConfiguracao colecaoParametroConfig;

	public ParametrosConfiguracaoService(
			ColecaoParametrosConfiguracao colecaoParametroConfig) {
		this.colecaoParametroConfig = colecaoParametroConfig;
	}

	public String adicionar(ParametrosConfiguracao parametrosConfiguracao)
			throws ColecaoException {
		String mensagem = null;
		this.colecaoParametroConfig.adicionar(parametrosConfiguracao);
		return mensagem;
	}

	public String atualizar(ParametrosConfiguracao parametrosConfiguracao)
			throws ColecaoException {
		String mensagem = null;
		this.colecaoParametroConfig.atualizar(parametrosConfiguracao);
		return mensagem;
	}

	public Long contar() throws ColecaoException {
		return this.colecaoParametroConfig.contar();
	}

	public List<ParametrosConfiguracao> listar() throws ColecaoException {
		return (List<ParametrosConfiguracao>) this.colecaoParametroConfig
				.todos();

	}
}

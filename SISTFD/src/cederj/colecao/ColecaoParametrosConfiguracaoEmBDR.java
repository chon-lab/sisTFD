package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.ParametrosConfiguracao;

public class ColecaoParametrosConfiguracaoEmBDR extends
		ColecaoEmBDR<ParametrosConfiguracao> implements ColecaoParametrosConfiguracao {

	public ColecaoParametrosConfiguracaoEmBDR(Session session) {
		super(session, ParametrosConfiguracao.class);

	}

}

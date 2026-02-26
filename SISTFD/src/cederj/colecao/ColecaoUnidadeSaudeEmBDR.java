package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.UnidadeSaude;

public class ColecaoUnidadeSaudeEmBDR extends ColecaoEmBDR<UnidadeSaude>
		implements ColecaoUnidadeSaude {
	
	public ColecaoUnidadeSaudeEmBDR(Session session) {
		super(session, UnidadeSaude.class);

	}
	

}

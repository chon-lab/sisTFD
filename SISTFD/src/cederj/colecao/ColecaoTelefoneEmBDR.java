package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.Telefone;

public class ColecaoTelefoneEmBDR extends ColecaoEmBDR<Telefone> implements
		ColecaoTelefone {
	
	public ColecaoTelefoneEmBDR(Session session) {
		super(session, Telefone.class);

	}
	
}

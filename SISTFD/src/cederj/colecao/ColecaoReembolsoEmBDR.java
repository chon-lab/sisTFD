package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.Reembolso;

public class ColecaoReembolsoEmBDR extends ColecaoEmBDR<Reembolso> implements ColecaoReembolso{

	public ColecaoReembolsoEmBDR(Session session) {
		super(session, Reembolso.class);
	}

}

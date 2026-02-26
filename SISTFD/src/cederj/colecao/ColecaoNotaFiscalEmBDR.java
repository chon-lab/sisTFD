package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.NotaFiscal;

public class ColecaoNotaFiscalEmBDR extends ColecaoEmBDR<NotaFiscal> implements
		ColecaoNotaFiscal {

	public ColecaoNotaFiscalEmBDR(Session session) {
		super(session, NotaFiscal.class);

	}

}

package cederj.colecao;

import org.hibernate.Session;


import cederj.entity.AgendamentoTratamentoMedico;

public class ColecaoAgendamentoTMEmBDR extends ColecaoEmBDR<AgendamentoTratamentoMedico> implements ColecaoAgendamentoTM {
	public ColecaoAgendamentoTMEmBDR(Session session) {
		super(session, AgendamentoTratamentoMedico.class);
	}
	
}
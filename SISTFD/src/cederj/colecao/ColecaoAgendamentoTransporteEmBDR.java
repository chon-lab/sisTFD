package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.AgendamentoTransporte;


public class ColecaoAgendamentoTransporteEmBDR extends ColecaoEmBDR<AgendamentoTransporte> implements ColecaoAgendamentoTransporte {
	public ColecaoAgendamentoTransporteEmBDR(Session session) {
		super(session, AgendamentoTransporte.class);
	}
	
	
}

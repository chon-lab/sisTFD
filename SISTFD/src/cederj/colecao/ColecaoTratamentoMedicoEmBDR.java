package cederj.colecao;



import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import org.hibernate.transform.Transformers;

import cederj.entity.TratamentoMedico;

public class ColecaoTratamentoMedicoEmBDR extends
		ColecaoEmBDR<TratamentoMedico> implements ColecaoTratamentoMedico {

	public ColecaoTratamentoMedicoEmBDR(Session session) {
		super(session, TratamentoMedico.class);

	}

	@SuppressWarnings("unchecked")
	public List<TratamentoMedico> tmAguardandoAgendamento(Session session) {
		String hql = " from TratamentoMedico";
		Query query = session.createQuery(hql);
		  // .setParameter("status", "agendado");
		query.setResultTransformer(Transformers.aliasToBean(TratamentoMedico.class));
		List<TratamentoMedico> lista = query.list();
		return lista;
	
	}

}

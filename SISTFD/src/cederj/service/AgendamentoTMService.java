package cederj.service;


import java.util.ArrayList;
import java.util.List;

import cederj.colecao.ColecaoAgendamentoTM;
import cederj.entity.AgendamentoTratamentoMedico;
import cederj.entity.TratamentoMedico;

import cederj.excecao.ColecaoException;

public class AgendamentoTMService {
	
	private ColecaoAgendamentoTM colecaoAgendamentoTM;
	
	
	public AgendamentoTMService(ColecaoAgendamentoTM colecaoAgendamentoTM) {
		this.colecaoAgendamentoTM=colecaoAgendamentoTM;
	}
	
	public String adicionar(AgendamentoTratamentoMedico agendamentoTM) throws ColecaoException {

		String mensagem = null;
		 
		colecaoAgendamentoTM.adicionar(agendamentoTM);
		return mensagem;
	}
	
	public void excluir(Long id) throws ColecaoException {
		this.colecaoAgendamentoTM.excluir(id);
	}


	public Long contarAgendamentosPorTM(TratamentoMedico tm) throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("tm");
		listaRestricao.add(tm);
		this.colecaoAgendamentoTM.setListaRestricao(listaRestricao);
		return this.colecaoAgendamentoTM.contar();

	}
	
	

}

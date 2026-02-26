package cederj.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import cederj.colecao.ColecaoReembolso;
import cederj.entity.Paciente;
import cederj.entity.Reembolso;
import cederj.entity.TratamentoMedico;
import cederj.excecao.ColecaoException;

public class ReembolsoService {
	
	private ColecaoReembolso colecaoReembolso;
	
	public ReembolsoService(ColecaoReembolso colecaoReembolso) {
		this.colecaoReembolso = colecaoReembolso;
	}
	
	public String adicionar(Reembolso reembolso) throws ColecaoException {
		this.colecaoReembolso.adicionar(reembolso);
		return null;
	}
		
	public Reembolso buscarReembolsoPorData(Date dataSolicitacao, Paciente paciente, TratamentoMedico tm) throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("dataSolicitacao");
		listaRestricao.add(dataSolicitacao);
		listaRestricao.add("tm");
		listaRestricao.add(tm);		
		listaRestricao.add("paciente");
		listaRestricao.add(paciente);
		this.colecaoReembolso.setListaRestricao(listaRestricao);
		return (Reembolso) this.colecaoReembolso.buscar();

	}
	
}

package cederj.service;

import java.util.ArrayList;
import java.util.List;

import cederj.colecao.ColecaoTratamentoMedico;
import cederj.entity.TratamentoMedico;
import cederj.excecao.ColecaoException;

public class TratamentoMedicoService {

	private ColecaoTratamentoMedico colecaoTM;

	public TratamentoMedicoService(ColecaoTratamentoMedico colecaoTM) {
		this.colecaoTM = colecaoTM;
	}

	public String adicionar(TratamentoMedico TM) throws ColecaoException {
		this.colecaoTM.adicionar(TM);
		return null;
	}

	public void atualizar(TratamentoMedico tm) throws ColecaoException {
		this.colecaoTM.atualizar(tm);

	}

	public TratamentoMedico buscarTMPorNumeroTFD(String nTFD)
			throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("numeroTFD");
		listaRestricao.add(nTFD);
		this.colecaoTM.setListaRestricao(listaRestricao);
		return (TratamentoMedico) this.colecaoTM.buscar();
	}

	public List<TratamentoMedico> listarTMPorStatus(String status)
			throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("status");
		listaRestricao.add("aguardando agendamento");
		this.colecaoTM.setListaRestricao(listaRestricao);
		return (List<TratamentoMedico>) this.colecaoTM.todos();
	}

	
	
	public String gerarRelatorioTMAguardandoAgendamento() throws ColecaoException{
	String mensagem=null;
		List<TratamentoMedico> listaTM = listarTMPorStatus("aguardando agendamento");
	if (listaTM != null) {
		GeracaoArquivoService gArqService = new GeracaoArquivoService();
		gArqService.gerarTMPorSatus(listaTM);

	} else {
		mensagem = "Nenhum tratamento médico esta aguardando agendamento.";
	}
	return mensagem;
}
	
	public ColecaoTratamentoMedico getColecaoTM() {
		return colecaoTM;
	}

	public void setColecaoTM(ColecaoTratamentoMedico colecaoTM) {
		this.colecaoTM = colecaoTM;
	}

}

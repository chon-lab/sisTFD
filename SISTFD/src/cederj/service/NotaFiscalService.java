package cederj.service;

import cederj.colecao.ColecaoNotaFiscal;
import cederj.entity.NotaFiscal;

import cederj.excecao.ColecaoException;

public class NotaFiscalService {
	
	private ColecaoNotaFiscal colecaoNF;
	
	public NotaFiscalService(ColecaoNotaFiscal colecaoNF){
		this.colecaoNF=colecaoNF;
	}

	public String adicionar(NotaFiscal notaFiscal) throws ColecaoException {
		String mensagem = null;
		this.colecaoNF.adicionar(notaFiscal);
		return mensagem;
	}

	
	
	public ColecaoNotaFiscal getColecaoNF() {
		return colecaoNF;
	}

	public void setColecaoNF(ColecaoNotaFiscal colecaoNF) {
		this.colecaoNF = colecaoNF;
	}

}

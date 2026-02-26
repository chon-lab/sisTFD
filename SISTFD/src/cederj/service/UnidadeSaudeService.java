package cederj.service;

import java.util.List;

import cederj.colecao.ColecaoUnidadeSaude;
import cederj.entity.UnidadeSaude;
import cederj.excecao.ColecaoException;

public class UnidadeSaudeService {
	
	private ColecaoUnidadeSaude colecaoUS;
	
	public UnidadeSaudeService(ColecaoUnidadeSaude colecaoUS){
		this.colecaoUS=colecaoUS;
	}

	public String adicionar(UnidadeSaude unidadeSaude) throws ColecaoException {

		String mensagem = null;

		this.colecaoUS.adicionar(unidadeSaude);
		return mensagem;
	}
	
	public List<UnidadeSaude> listar() throws ColecaoException{
		this.colecaoUS.setCampoOrdenacao("nome");
		return (List<UnidadeSaude>) this.colecaoUS.todos();
		
	}
	

	public ColecaoUnidadeSaude getColecaoUS() {
		return colecaoUS;
	}

	public void setColecaoUS(ColecaoUnidadeSaude colecaoUS) {
		this.colecaoUS = colecaoUS;
	}

	
	
}

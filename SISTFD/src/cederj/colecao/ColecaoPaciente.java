package cederj.colecao;

import cederj.entity.Paciente;

public interface ColecaoPaciente extends Colecao<Paciente>  {

	public boolean validarNomes(String[] nomes);
	
}

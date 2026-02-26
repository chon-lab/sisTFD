package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.Paciente;

public class ColecaoPacienteEmBDR extends ColecaoEmBDR<Paciente> implements
		ColecaoPaciente {

	public ColecaoPacienteEmBDR(Session session) {
		super(session, Paciente.class);
	}

	public boolean validarNomes(String[] nomes) {
		boolean valido = true;
		for (int i = 0; i < nomes.length; i++) {
			int tamanho = nomes[i].length();
			if (tamanho < 5 || tamanho > 30) {
				valido = false;
			}
		}
		return valido;
	}

	
}

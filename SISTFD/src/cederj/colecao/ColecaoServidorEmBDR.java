package cederj.colecao;

import org.hibernate.Session;

import cederj.entity.ServidorPublico;

public class ColecaoServidorEmBDR extends ColecaoEmBDR<ServidorPublico> implements
		ColecaoServidor {

	public ColecaoServidorEmBDR(Session session) {
		super(session, ServidorPublico.class);
	}

	public boolean validarLogin(String login) {
		boolean valido = true;
		int tamanho = login.length();
		if (tamanho < 6 || tamanho > 12){
			valido = false;
		}
		return valido;
	}
	
	
	public boolean validarSenha(String senha) {
		boolean valido = true;
		Integer tamanho = senha.length();
			if (!(tamanho == 6)) {
				valido = false;
			}
		return valido;
	}
}

package cederj.colecao;

import cederj.entity.ServidorPublico;

public interface ColecaoServidor extends Colecao<ServidorPublico> {
	
	public boolean validarLogin(String login);
	public boolean validarSenha(String senha);

}

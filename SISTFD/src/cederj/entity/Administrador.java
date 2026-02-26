package cederj.entity;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name = "administrador")
@PrimaryKeyJoinColumn(name = "id_servidor")
public class Administrador extends ServidorPublico {
	
	public Administrador(String nome, String login, String matricula, String senha) {
		super(nome, login, matricula, senha);
	}

	public Administrador(){}
	
}

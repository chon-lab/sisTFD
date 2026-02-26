package cederj.entity;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name = "atendente")
@PrimaryKeyJoinColumn(name = "id_servidor")
public class Atendente extends ServidorPublico {

	public Atendente(String nome,String login, String matricula, String senha) {
		super(nome, login, matricula, senha);
	}
	
	public Atendente(){}

}

package cederj.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

@Entity
@Table(name = "servidor")
@Inheritance(strategy = InheritanceType.JOINED)
public class ServidorPublico {

	@Id
	@GeneratedValue
	@Column(name = "id_servidor")
	private Long id;

	@Column(nullable = false)
	private String nome;
	
	@Column(nullable = false, unique=true)
	private String login;
	
	@Column(nullable = false)
	private String matricula;

	@Column(nullable = false)
	private String senha;

	public ServidorPublico(String nome, String login, String matricula, String senha) {
		this.nome = nome;
		this.login=login;
		this.matricula = matricula;
		this.senha = senha;
	}

	public ServidorPublico(){}
	
	public ServidorPublico(String login, String senha){
		this.login=login;
		this.senha=senha;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}	
	
	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

}

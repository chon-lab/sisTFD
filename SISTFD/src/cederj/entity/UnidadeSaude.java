package cederj.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "unidadesaude")
public class UnidadeSaude {

	@Id
	@GeneratedValue
	@Column(name = "id_unidadeSaude")
	private Long id;

	@Column(nullable = false, unique=true)
	private String nome;

	@Column(nullable = false)
	private String endereco;

	@Column(nullable = false)
	private String numero;

	@Column(nullable = false)
	private String bairro;

	@Column(nullable = false)
	private String cep;

	@Column(nullable = true)
	private String complemento;
	
	@Column(nullable = false)
	private String municipio;

	@Column(nullable = false)
	private String estado;

	public UnidadeSaude() {
	}

	public UnidadeSaude(String nome, String endereco, String numero,
			String bairro, String cep,String complemento, String municipio, String estado) {
		this.nome=nome;
		this.endereco=endereco;
		this.numero=numero;
		this.bairro=bairro;
		this.cep=cep;
		this.complemento=complemento;
		this.municipio=municipio;
		this.estado=estado;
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

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}
	
}

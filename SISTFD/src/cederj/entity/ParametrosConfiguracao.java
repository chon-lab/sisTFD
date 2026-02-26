package cederj.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="parametrosConfiguracao")
public class ParametrosConfiguracao {
	
	@Id
	@GeneratedValue
	@Column(name="id_pConfiguracao")
	private Long id;
	
	@Column(nullable=false)
	private Integer qtdMaxPassageiros;
	
	@Column(nullable=false)
	private float valorMaximoReembolso;
	
	
	public ParametrosConfiguracao(int qtdMaxPassageiros, float valorMaximoReembolso){
	this.qtdMaxPassageiros=qtdMaxPassageiros;
	this.valorMaximoReembolso=valorMaximoReembolso;
	}
	
	public ParametrosConfiguracao(){}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getQtdMaxPassageiros() {
		return qtdMaxPassageiros;
	}
	public void setQtdMaxPassageiros(Integer qtdMaxPassageiros) {
		this.qtdMaxPassageiros = qtdMaxPassageiros;
	}
	public float getValorMaximoReembolso() {
		return valorMaximoReembolso;
	}
	public void setValorMaximoReembolso(float valorMaximoReembolso) {
		this.valorMaximoReembolso = valorMaximoReembolso;
	}
	
	
	
	

}

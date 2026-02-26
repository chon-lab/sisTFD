package cederj.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


@Entity
@Table(name="notaFiscal")
public class NotaFiscal {
	
	@Id
	@GeneratedValue
	@Column(name="id_notafiscal")
	private Long id;
	
	@Column(nullable=false)
    @Temporal(TemporalType.DATE)
	private Date dataDespesa;
	
	@Column(nullable=false)
	private Float valor;
	
	@Column(nullable=false)
	private String tipoDespesa;
	
	@ManyToOne()
	@JoinColumn(name = "reembolso_ID", nullable = false)
	private Reembolso reembolso;
		
		
	public NotaFiscal(Date dataDespesa, Float valor, String tipoDespesa){
		this.dataDespesa=dataDespesa;
		this.valor= valor;
		this.tipoDespesa=tipoDespesa;		
	}
	
	public NotaFiscal(){}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getDataDespesa() {
		return dataDespesa;
	}
	public void setDataDespesa(Date dataDespesa) {
		this.dataDespesa = dataDespesa;
	}
	public Float getValor() {
		return valor;
	}
	public void setValor(Float valor) {
		this.valor = valor;
	}
	public String getTipoDespesa() {
		return tipoDespesa;
	}
	public void setTipoDespesa(String tipoDespesa) {
		this.tipoDespesa = tipoDespesa;
	}

	public Reembolso getReembolso() {
		return reembolso;
	}
	public void setReembolso(Reembolso reembolso) {
		this.reembolso = reembolso;
	}
	
}

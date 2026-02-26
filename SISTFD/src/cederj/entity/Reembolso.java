package cederj.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "reembolso")
public class Reembolso {

	@Id
	@GeneratedValue
	@Column(name = "id_reembolso")
	private Long id;

	@Column(nullable = false)
    @Temporal(TemporalType.DATE)
	private Date dataSolicitacao;

	@Column(nullable = false)
	private Float valorTotal;

	@Column(nullable = false)
	private String acompanhante;

	@OneToMany(mappedBy ="reembolso", fetch = FetchType.LAZY)
	private List<NotaFiscal> listaNF;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name ="paciente_id", nullable = false)
	private Paciente paciente;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "tm_id", nullable = false)
	private TratamentoMedico tm;

	public Reembolso(Date dataSolicitacao, Float valorTotal,
			String acompanhante, Paciente paciente, TratamentoMedico tm) {
		this.dataSolicitacao = dataSolicitacao;
		this.valorTotal = valorTotal;
		this.acompanhante = acompanhante;
		this.paciente = paciente;
		this.tm = tm;
	}

	public Reembolso() {

	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDataSolicitacao() {
		return dataSolicitacao;
	}

	public void setDataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
	}

	public Float getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Float valorTotal) {
		this.valorTotal = valorTotal;
	}

	public String getAcompanhante() {
		return acompanhante;
	}

	public void setAcompanhante(String acompanhante) {
		this.acompanhante = acompanhante;
	}

	public List<NotaFiscal> getListaNF() {
		return listaNF;
	}

	public void setListaNF(List<NotaFiscal> listaNF) {
		this.listaNF = listaNF;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public TratamentoMedico getTm() {
		return tm;
	}

	public void setTm(TratamentoMedico tm) {
		this.tm = tm;
	}
}

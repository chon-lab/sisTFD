package cederj.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "agendamento")
@Inheritance(strategy = InheritanceType.JOINED)
public class Agendamento {

	@Id
	@GeneratedValue
	@Column(name = "id_agendamento")
	private Long id;

	@Column(nullable = false)
	@Temporal(TemporalType.DATE)
	private Date dataAgendamento;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_tm", nullable = false)
	private TratamentoMedico tm;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_servidor", nullable = false)
	private ServidorPublico servidor;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_unidadeSaude", nullable = false)
	private UnidadeSaude unidadesaude;

	private String observacao;

	public Agendamento(Date dataAgendamento, String observacao,
			TratamentoMedico tm, ServidorPublico servidor,
			UnidadeSaude unidadeSaude) {
		this.dataAgendamento = dataAgendamento;
		this.observacao = observacao;
		this.tm = tm;
		this.servidor = servidor;
		this.unidadesaude=unidadeSaude;
	}

	public Agendamento() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDataAgendamento() {
		return dataAgendamento;
	}

	public void setDataAgendamento(Date dataAgendamento) {
		this.dataAgendamento = dataAgendamento;
	}

	public TratamentoMedico getTm() {
		return tm;
	}

	public void setTm(TratamentoMedico tm) {
		this.tm = tm;
	}

	public ServidorPublico getServidor() {
		return servidor;
	}

	public void setServidor(ServidorPublico servidor) {
		this.servidor = servidor;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public UnidadeSaude getUnidadesaude() {
		return unidadesaude;
	}

	public void setUnidadesaude(UnidadeSaude unidadesaude) {
		this.unidadesaude = unidadesaude;
	}

}

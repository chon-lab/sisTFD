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
@Table(name = "tratamentoMedico")
public class TratamentoMedico {

	@Id
	@GeneratedValue
	@Column(name = "id_tm")
	private Long id;

	@Column(nullable = false, unique = true)
	private String numeroTFD;

	@Column(nullable = false)
	private String especialidade;

	@Column(nullable = false)
	@Temporal(TemporalType.DATE)
	private Date dataSolicitacao;

	@Column(nullable = false)
	private String patologiaMonitorada;

	@Column(nullable = false)
	private String diagnosticoProvavel;

	@Column(nullable = false)
	private String examesRealizados;

	@Column(nullable = false)
	private String tratamentoIndicado;

	@Column(nullable = false)
	private String medicoSolicitante;

	@Column(nullable = false)
	private String status;

	@ManyToOne()
	@JoinColumn(name = "paciente_id", nullable = false)
	private Paciente paciente;

	@OneToMany(mappedBy = "tm", fetch = FetchType.LAZY)
	private List<Agendamento> listaAgendamento;

	public List<Agendamento> getListaAgendamento() {
		return listaAgendamento;
	}

	public void setListaAgendamento(List<Agendamento> listaAgendamento) {
		this.listaAgendamento = listaAgendamento;
	}

	public TratamentoMedico(Long id, String numeroTFD, Date dataInscricao,
			String especialidade, Date dataSolicitacao,
			String patologiaMonitorada, String diagnosticoProvavel,
			String examesRealizados, String medicoSolicitante, String status,
			Paciente paciente) {

	}

	public TratamentoMedico() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNumeroTFD() {
		return numeroTFD;
	}

	public void setNumeroTFD(String numeroTFD) {
		this.numeroTFD = numeroTFD;
	}

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}

	public Date getDataSolicitacao() {
		return dataSolicitacao;
	}

	public void setDataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
	}

	public String getPatologiaMonitorada() {
		return patologiaMonitorada;
	}

	public void setPatologiaMonitorada(String patologiaMonitorada) {
		this.patologiaMonitorada = patologiaMonitorada;
	}

	public String getDiagnosticoProvavel() {
		return diagnosticoProvavel;
	}

	public void setDiagnosticoProvavel(String diagnosticoProvavel) {
		this.diagnosticoProvavel = diagnosticoProvavel;
	}

	public String getExamesRealizados() {
		return examesRealizados;
	}

	public void setExamesRealizados(String examesRealizados) {
		this.examesRealizados = examesRealizados;
	}

	public String getTratamentoIndicado() {
		return tratamentoIndicado;
	}

	public void setTratamentoIndicado(String tratamentoIndicado) {
		this.tratamentoIndicado = tratamentoIndicado;
	}

	public String getMedicoSolicitante() {
		return medicoSolicitante;
	}

	public void setMedicoSolicitante(String medicoSolicitante) {
		this.medicoSolicitante = medicoSolicitante;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

}

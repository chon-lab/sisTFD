package cederj.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "agendamentoTransporte")
@PrimaryKeyJoinColumn(name = "id_agendamento")
public class AgendamentoTransporte extends Agendamento {

	@Column(nullable = false)
	@Temporal(TemporalType.DATE)
	private Date dataSolicitacao;

	@Column(nullable = false)
	private String acompanhante;

	public AgendamentoTransporte(Date dataSolicitacao, Date dataAgendamento,
			String acompanhante, String observacao, TratamentoMedico tm, ServidorPublico servidor, UnidadeSaude unidadesaude) {
		super(dataAgendamento, observacao,tm, servidor,unidadesaude);
		this.dataSolicitacao = dataSolicitacao;
		this.acompanhante = acompanhante;
		
	}

	public AgendamentoTransporte() {
	}

	public Date getDataSolicitacao() {
		return dataSolicitacao;
	}

	public void setDataSolicitacao(Date dataSolicitacao) {
		this.dataSolicitacao = dataSolicitacao;
	}

	public String getAcompanhante() {
		return acompanhante;
	}

	public void setAcompanhante(String acompanhante) {
		this.acompanhante = acompanhante;
	}

}

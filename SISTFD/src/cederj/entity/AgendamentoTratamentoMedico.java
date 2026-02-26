package cederj.entity;


import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name = "agendamentoTM")
@PrimaryKeyJoinColumn(name = "id_agendamento")
public class AgendamentoTratamentoMedico extends Agendamento {

	public AgendamentoTratamentoMedico() {
	}

	public AgendamentoTratamentoMedico(Date dataAgendamento, String observacao,
			TratamentoMedico tm, ServidorPublico servidorP, String hora,
			String origemAgendamento, UnidadeSaude unidadesaude) {
		super(dataAgendamento, observacao, tm, servidorP, unidadesaude);
		this.hora = hora;
		this.origemAgendamento = origemAgendamento;

	}

	@Column(nullable = false)
	private String origemAgendamento;


	@Column(nullable = false)
	private String hora;

	public String getOrigemAgendamento() {
		return origemAgendamento;
	}

	public void setOrigemAgendamento(String origemAgendamento) {
		this.origemAgendamento = origemAgendamento;
	}

	public String getHora() {
		return hora;
	}

	public void setHora(String hora) {
		this.hora = hora;
	}

}

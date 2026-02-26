package cederj.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import cederj.colecao.ColecaoAgendamentoTransporte;
import cederj.entity.AgendamentoTransporte;
import cederj.excecao.ColecaoException;

public class AgendamentoTransporteService {

	private ColecaoAgendamentoTransporte colecaoAgendamentoTransporte;

	public AgendamentoTransporteService(
			ColecaoAgendamentoTransporte colecaoAgendamentoTransporte) {
		this.colecaoAgendamentoTransporte = colecaoAgendamentoTransporte;
	}

	public String adicionar(AgendamentoTransporte agendamentoTransporte)
			throws ColecaoException {

		String mensagem = null;

		this.colecaoAgendamentoTransporte.adicionar(agendamentoTransporte);
		return mensagem;
	}

	public Long contarPacientesAgendadosParaTransporte(Date dataAgendamento,
			String acompanhante) throws ColecaoException {
		List<Object> listaRestricao = new ArrayList<Object>();
		listaRestricao.add("dataAgendamento");
		listaRestricao.add(dataAgendamento);
		listaRestricao.add("acompanhante");
		listaRestricao.add(acompanhante);
		this.colecaoAgendamentoTransporte.setListaRestricao(listaRestricao);
		return this.colecaoAgendamentoTransporte.contar();

	}

	
	
	
	public Boolean verificarDisponibilidadeVaga(Date dataAgendamento,
			String acompanhante) throws ColecaoException {
		Boolean disponibilidade = true;
		Long nPacientesAgendadosComAcompanhante = this
				.contarPacientesAgendadosParaTransporte(dataAgendamento, "sim");
		Long nPacientesAgendadosSemAcompanhante = this
				.contarPacientesAgendadosParaTransporte(dataAgendamento, "nao");
		nPacientesAgendadosComAcompanhante = (nPacientesAgendadosComAcompanhante * 2);
		Long totalPassageiros = nPacientesAgendadosComAcompanhante
				+ nPacientesAgendadosSemAcompanhante;
		if (totalPassageiros >= 5) {
			disponibilidade = false;
		} else {
			if (acompanhante.equals("sim")) {
				totalPassageiros = totalPassageiros + 2;
				if (totalPassageiros > 5) {
					disponibilidade = false;
				}
			} else {
				totalPassageiros = totalPassageiros + 1;
				if (totalPassageiros > 5) {
					disponibilidade = false;
				}
			}
		}
		return disponibilidade;
	}
	
	public void excluir(Long id) throws ColecaoException {
		this.colecaoAgendamentoTransporte.excluir(id);
	}
}

package cederj.controller;

import java.io.IOException;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import org.hibernate.Transaction;
import cederj.colecao.ColecaoTratamentoMedico;
import cederj.colecao.ColecaoTratamentoMedicoEmBDR;
import cederj.entity.Paciente;
import cederj.entity.TratamentoMedico;
import cederj.excecao.ControllerException;
import cederj.service.TratamentoMedicoService;

import com.google.gson.Gson;
import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class SolicitarTratamentoMedico
 */
public class SolicitarTMController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SolicitarTMController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String pacienteId = request.getParameter("pacienteId");
		String nTFD = request.getParameter("nTFD");
		String especialidade = request.getParameter("especialidade");
		String patologia = request.getParameter("patologia");
		String diagnostico = request.getParameter("diagnostico");
		String examesRealizados = request.getParameter("examesRealizados");
		String TMIndicado = request.getParameter("TMIndicado");
		String medicoSolicitante = request.getParameter("medicoSolicitante");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoTratamentoMedico colecaoTM = new ColecaoTratamentoMedicoEmBDR(
				session);

		try {

			if (nTFD != null && nTFD.length() > 0
					&& !especialidade.equals("nulo")
					&& !patologia.equals("nulo") && diagnostico != null
					&& diagnostico.length() > 0 && examesRealizados != null
					&& examesRealizados.length() > 0 && TMIndicado != null
					&& TMIndicado.length() > 0 && medicoSolicitante != null
					&& medicoSolicitante.length() > 0) {

				transaction = session.beginTransaction();

				TratamentoMedico TM = new TratamentoMedico();
				TM.setNumeroTFD(nTFD);
				TM.setEspecialidade(especialidade);
				TM.setPatologiaMonitorada(patologia);
				TM.setDiagnosticoProvavel(diagnostico);
				TM.setExamesRealizados(examesRealizados);
				TM.setTratamentoIndicado(TMIndicado);
				TM.setMedicoSolicitante(medicoSolicitante);
				TM.setStatus("aguardando agendamento");
				Date dataHoje = new Date();
				TM.setDataSolicitacao(dataHoje);
				TM.setPaciente(session.load(Paciente.class, Long
						.parseLong(pacienteId)));

				TratamentoMedicoService tm = new TratamentoMedicoService(
						colecaoTM);
				mensagem = tm.adicionar(TM);
				transaction.commit();

			} else {
				throw new ControllerException(
						"Preencha os campos corretamente.");
			}

			Resposta resposta = new Resposta(true, mensagem);
			String json = (new Gson()).toJson(resposta);
			response.getWriter().write(json);

		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
			Resposta resposta = new Resposta(false, e.getMessage(), e
					.getClass().getName());
			String json = (new Gson()).toJson(resposta);
			response.getWriter().write(json);

		} finally {
			session.close();

		}

	}
}

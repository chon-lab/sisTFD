package cederj.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.Gson;

import cederj.colecao.ColecaoAgendamentoTM;
import cederj.colecao.ColecaoAgendamentoTMEmBDR;
import cederj.colecao.ColecaoTratamentoMedico;
import cederj.colecao.ColecaoTratamentoMedicoEmBDR;
import cederj.entity.TratamentoMedico;

import cederj.service.AgendamentoTMService;
import cederj.service.TratamentoMedicoService;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class ExcluirAgendamentoTMController
 */
public class ExcluirAgendamentoTMController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ExcluirAgendamentoTMController() {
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

		Long id = Long.valueOf(request.getParameter("id"));
		Long idTM = Long.valueOf(request.getParameter("idTM"));

		Transaction transaction = null;
		String mensagem = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoAgendamentoTM colecaoaTM = new ColecaoAgendamentoTMEmBDR(session);
		try {
			transaction = session.beginTransaction();
			AgendamentoTMService agendamentoTMService = new AgendamentoTMService(
					colecaoaTM);
			agendamentoTMService.excluir(id);

			TratamentoMedico tm = session.load(TratamentoMedico.class, idTM);
			Long nAgendamentos = agendamentoTMService
					.contarAgendamentosPorTM(tm);
			if (nAgendamentos == Long.valueOf("0")) {
				tm.setStatus("aguardando agendamento");
				ColecaoTratamentoMedico colecaoTM = new ColecaoTratamentoMedicoEmBDR(
						session);
				TratamentoMedicoService tmService = new TratamentoMedicoService(
						colecaoTM);
				tmService.atualizar(tm);
			}

			transaction.commit();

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
package cederj.controller;

import java.io.IOException;

import java.text.SimpleDateFormat;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.Session;
import org.hibernate.Transaction;
import cederj.colecao.ColecaoAgendamentoTMEmBDR;
import cederj.colecao.ColecaoServidor;
import cederj.colecao.ColecaoServidorEmBDR;
import cederj.colecao.ColecaoTratamentoMedico;
import cederj.colecao.ColecaoTratamentoMedicoEmBDR;
import cederj.entity.AgendamentoTratamentoMedico;
import cederj.entity.ServidorPublico;
import cederj.entity.TratamentoMedico;
import cederj.entity.UnidadeSaude;
import cederj.excecao.ControllerException;
import cederj.service.AgendamentoTMService;
import cederj.service.ServidorPublicoService;
import cederj.service.TratamentoMedicoService;

import com.google.gson.Gson;
import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class CadastrarAgendamentoTM
 */
public class CadastrarAgendamentoTMController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CadastrarAgendamentoTMController() {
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

		HttpSession sessao = request.getSession(false);
		String login = (String) sessao.getAttribute("login");

		String idTM = request.getParameter("idTM");
		String idUS = request.getParameter("unidadeExecutante");
		String dAgendamento = request.getParameter("dAgendamento");
		String hora = request.getParameter("hora");
		String oAgendamento = request.getParameter("oAgendamento");
		String observacao = request.getParameter("observacao");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoAgendamentoTMEmBDR colecaoAgendamento = new ColecaoAgendamentoTMEmBDR(
				session);
		ColecaoServidor colecaoServidor = new ColecaoServidorEmBDR(session);
		ColecaoTratamentoMedico colecaoTM = new ColecaoTratamentoMedicoEmBDR(
				session);
		try {
			if (dAgendamento != null && dAgendamento.length() > 0
					&& hora != null && hora.length() > 0
					&& !oAgendamento.equals("nulo") && !idUS.equals("nulo")) {

				transaction = session.beginTransaction();
				AgendamentoTMService aService = new AgendamentoTMService(
						colecaoAgendamento);
				ServidorPublicoService sService = new ServidorPublicoService(
						colecaoServidor);
				ServidorPublico servidor = sService
						.buscarServidorPorLogin(login);

				SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
				TratamentoMedico tm = session.load(TratamentoMedico.class, Long
						.parseLong(idTM));
				tm.setStatus("agendado");								
				UnidadeSaude uSaude = session.load(UnidadeSaude.class, Long
						.parseLong(idUS));
				AgendamentoTratamentoMedico agendamentoTM = new AgendamentoTratamentoMedico(
						formato.parse(dAgendamento), observacao, tm, servidor,
						hora, oAgendamento, uSaude);
				mensagem = aService.adicionar(agendamentoTM);
				TratamentoMedicoService tmService = new TratamentoMedicoService(
						colecaoTM);
				tmService.atualizar(tm);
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

package cederj.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.Session;
import org.hibernate.Transaction;

import cederj.colecao.ColecaoAgendamentoTransporte;
import cederj.colecao.ColecaoAgendamentoTransporteEmBDR;
import cederj.colecao.ColecaoServidor;
import cederj.colecao.ColecaoServidorEmBDR;
import cederj.entity.AgendamentoTransporte;
import cederj.entity.ServidorPublico;
import cederj.entity.TratamentoMedico;
import cederj.entity.UnidadeSaude;
import cederj.excecao.ControllerException;
import cederj.service.AgendamentoTransporteService;
import cederj.service.ServidorPublicoService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class AgendarTransporteController
 */
public class AgendarTransporteController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public AgendarTransporteController() {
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
		String acompanhante = request.getParameter("acompanhante");
		String dataAgendamento = request.getParameter("dataAgendamento");
		String observacao = request.getParameter("observacao");
		String unidadeExecutante = request.getParameter("unidadeExecutante");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoAgendamentoTransporte colecaoAgendamentoTransporte = new ColecaoAgendamentoTransporteEmBDR(
				session);
		ColecaoServidor colecaoServidor = new ColecaoServidorEmBDR(session);
		try {

			if (acompanhante != null && dataAgendamento.length() > 0
					&& unidadeExecutante.length() > 0) {
				AgendamentoTransporteService aTransporteService = new AgendamentoTransporteService(
						colecaoAgendamentoTransporte);
				SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

				if (aTransporteService.verificarDisponibilidadeVaga(formato
						.parse(dataAgendamento), acompanhante)) {
					transaction = session.beginTransaction();

					Date dataSolicitacao = new Date();
					String dSolicitacao = formato.format(dataSolicitacao);

					TratamentoMedico tm = session.load(TratamentoMedico.class,
							Long.parseLong(idTM));
					UnidadeSaude uSaude = session.load(UnidadeSaude.class, Long
							.parseLong(idUS));
					ServidorPublicoService sService = new ServidorPublicoService(
							colecaoServidor);
					ServidorPublico servidor = sService
							.buscarServidorPorLogin(login);
					AgendamentoTransporte agendamentoTransporte = new AgendamentoTransporte(
							formato.parse(dSolicitacao), formato
									.parse(dataAgendamento), acompanhante,
							observacao, tm, servidor, uSaude);
					mensagem = aTransporteService
							.adicionar(agendamentoTransporte);
					transaction.commit();

				} else {
					throw new ControllerException("Nao existe vaga disponivel.");
				}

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
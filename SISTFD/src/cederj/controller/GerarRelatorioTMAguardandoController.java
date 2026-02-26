package cederj.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import cederj.colecao.ColecaoTratamentoMedico;
import cederj.colecao.ColecaoTratamentoMedicoEmBDR;
import cederj.service.TratamentoMedicoService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class GerarRelatorioTMAguardandoController
 */
public class GerarRelatorioTMAguardandoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public GerarRelatorioTMAguardandoController() {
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
		String mensagem = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoTratamentoMedico colecaoTM = new ColecaoTratamentoMedicoEmBDR(
				session);

		try {
			TratamentoMedicoService tmService = new TratamentoMedicoService(
					colecaoTM);
			mensagem = tmService.gerarRelatorioTMAguardandoAgendamento();

			Resposta resposta = new Resposta(true, mensagem);
			String json = (new Gson()).toJson(resposta);
			response.getWriter().write(json);

		} catch (Exception e) {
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

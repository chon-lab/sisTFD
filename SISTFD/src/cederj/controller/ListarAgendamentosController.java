package cederj.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;


import cederj.colecao.ColecaoTratamentoMedico;
import cederj.colecao.ColecaoTratamentoMedicoEmBDR;

import cederj.entity.TratamentoMedico;

import cederj.service.TratamentoMedicoService;
import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class ListarAgendamentosTM
 */
public class ListarAgendamentosController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ListarAgendamentosController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String nTFD = request.getParameter("nTFD");
		String pag = request.getParameter("pag");
	
		Session session = Hibernate.getSessionFactory().openSession();

		try {
			if (nTFD != null && nTFD.length() > 0) {
				ColecaoTratamentoMedico colecaoTM = new ColecaoTratamentoMedicoEmBDR(
						session);
				TratamentoMedicoService tmService = new TratamentoMedicoService(
						colecaoTM);
				TratamentoMedico tm = tmService.buscarTMPorNumeroTFD(nTFD);
				request.setAttribute("tm", tm);
				RequestDispatcher dispatcher = request
						.getRequestDispatcher(pag+".jsp");
				dispatcher.forward(request, response);

			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		} finally {
			session.close();
		}
	}
}

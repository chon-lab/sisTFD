package cederj.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import cederj.colecao.ColecaoUnidadeSaude;
import cederj.colecao.ColecaoUnidadeSaudeEmBDR;

import cederj.entity.UnidadeSaude;

import cederj.service.UnidadeSaudeService;
import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class ListarUnidadeSaudeController
 */
public class ListarUnidadeSaudeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ListarUnidadeSaudeController() {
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
		
		String idTM =request.getParameter("idTM");
		String pag =request.getParameter("pag");
		
		List<UnidadeSaude> listaUS = null;
		Session session = Hibernate.getSessionFactory().openSession();

		try {
			ColecaoUnidadeSaude colecaoUS = new ColecaoUnidadeSaudeEmBDR(
					session);
			UnidadeSaudeService uSaudeService = new UnidadeSaudeService(
					colecaoUS);
			listaUS = uSaudeService.listar();
			request.setAttribute("listaUS", listaUS);
			request.setAttribute("idTM", idTM);
			RequestDispatcher dispatcher = request
					.getRequestDispatcher(pag+".jsp");
			dispatcher.forward(request, response);
		} catch (Exception e) {
			throw new ServletException(e);
		} finally {
			session.close();
		}
	}
}

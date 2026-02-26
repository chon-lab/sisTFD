package cederj.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import cederj.colecao.ColecaoParametrosConfiguracao;
import cederj.colecao.ColecaoParametrosConfiguracaoEmBDR;

import cederj.entity.ParametrosConfiguracao;

import cederj.service.ParametrosConfiguracaoService;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class ListarParametrosConfigController
 */
public class ListarParametrosConfigController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ListarParametrosConfigController() {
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

		List<ParametrosConfiguracao> listaParametros = null;
		Session session = Hibernate.getSessionFactory().openSession();

		try {
			ColecaoParametrosConfiguracao colecaoParametro = new ColecaoParametrosConfiguracaoEmBDR(
					session);
			ParametrosConfiguracaoService pParametrosService = new ParametrosConfiguracaoService(
					colecaoParametro);
			listaParametros = pParametrosService.listar();
			request.setAttribute("listaParametros", listaParametros);
			RequestDispatcher dispatcher = request
					.getRequestDispatcher("alterarParametroConfig.jsp");
			dispatcher.forward(request, response);
		} catch (Exception e) {
			throw new ServletException(e);
		} finally {
			session.close();
		}
	}
}

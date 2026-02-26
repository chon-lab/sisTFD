package cederj.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import configuracaoHibernate.Hibernate;
import cederj.colecao.ColecaoPaciente;
import cederj.colecao.ColecaoPacienteEmBDR;
import cederj.entity.Paciente;

import cederj.service.PacienteService;

/**
 * Servlet implementation class ListarPacienteController
 */
public class ListarPacienteController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ListarPacienteController() {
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

		String busca = request.getParameter("busca");
		String valorBusca = request.getParameter("valorBusca");

		List<Paciente> listaPaciente = null;
		Session session = Hibernate.getSessionFactory().openSession();

		try {
			if (valorBusca != null && valorBusca.length() > 0) {
				ColecaoPaciente colecaoPaciente = new ColecaoPacienteEmBDR(
						session);
				PacienteService paService = new PacienteService(colecaoPaciente);
				listaPaciente = paService
						.listarPacienteIlike(busca, valorBusca);
			}
			request.setAttribute("listaPaciente", listaPaciente);
			RequestDispatcher dispatcher = request
					.getRequestDispatcher("listarPaciente.jsp");
			dispatcher.forward(request, response);
		} catch (Exception e) {
			throw new ServletException(e);
		} finally {
			session.close();
		}
	}
}

package cederj.controller;

import java.io.IOException;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import com.google.gson.Gson;

import cederj.colecao.ColecaoServidor;
import cederj.colecao.ColecaoServidorEmBDR;
import cederj.entity.Atendente;
import cederj.excecao.ControllerException;
import cederj.service.ServidorPublicoService;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class LoginController
 */
public class LoginController extends HttpServlet implements Servlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public LoginController() {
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
		String login = request.getParameter("login");
		String senha = request.getParameter("senha");

		String mensagem = null;
		Session session = Hibernate.getSessionFactory().openSession();

		ColecaoServidor colecaoServidor = new ColecaoServidorEmBDR(session);
		try {
			if (senha != null && login != null && login.length() > 0
					&& senha.length() > 0) {

				ServidorPublicoService sService = new ServidorPublicoService(colecaoServidor);
				Object servidorEncontrado = sService.buscarServidor(login,
						senha);
				if (servidorEncontrado != null) {
					request.getSession().setAttribute("login", login);
					if (servidorEncontrado instanceof Atendente) {
						mensagem = "index.jsp";
					} else {
						mensagem = "indexAdm.jsp";
					}

				}
				Resposta resposta = new Resposta(true, mensagem);
				String json = (new Gson().toJson(resposta));
				response.getWriter().write(json);

			} else {
				throw new ControllerException("Preencha os campos corretamente");
			}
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

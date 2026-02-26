package cederj.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;
import cederj.colecao.ColecaoServidor;
import cederj.colecao.ColecaoServidorEmBDR;
import cederj.entity.Administrador;
import cederj.entity.Atendente;
import cederj.entity.ServidorPublico;
import cederj.excecao.ControllerException;
import cederj.service.ServidorPublicoService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class CadastrarServidorController
 */
public class CadastrarServidorController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CadastrarServidorController() {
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

		String nome = request.getParameter("nome");
		String login = request.getParameter("login");
		String senha = request.getParameter("senha");
		String matricula = request.getParameter("matricula");
		String tipo = request.getParameter("tipo");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoServidor colecaoServidor = new ColecaoServidorEmBDR(session);

		ServidorPublico servidor = null;
		transaction = session.beginTransaction();
		try {
			if (nome != null && matricula.length() > 0 && senha != null) {
				if (tipo.equals("atendente")) {
					servidor = new Atendente(nome, login, matricula, senha);
				} else {
					servidor = new Administrador(nome, login, matricula,senha);
				}

				ServidorPublicoService servidorService = new ServidorPublicoService(
						colecaoServidor);
				mensagem = servidorService.adicionar(servidor);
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

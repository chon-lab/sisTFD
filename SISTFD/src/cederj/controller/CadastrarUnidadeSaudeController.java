package cederj.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;


import cederj.colecao.ColecaoUnidadeSaude;
import cederj.colecao.ColecaoUnidadeSaudeEmBDR;

import cederj.entity.UnidadeSaude;
import cederj.excecao.ControllerException;

import cederj.service.UnidadeSaudeService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class CadastrarUnidadeSaudeController
 */
public class CadastrarUnidadeSaudeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CadastrarUnidadeSaudeController() {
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
		String endereco = request.getParameter("endereco");
		String numero = request.getParameter("numero");
		String bairro = request.getParameter("bairro");
		String complemento = request.getParameter("complemento");
		String cep = request.getParameter("cep");
		String municipio = request.getParameter("municipio");
		String estado = request.getParameter("estado");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoUnidadeSaude colecaoUS = new ColecaoUnidadeSaudeEmBDR(session);
		try {

			if (nome != null && nome.length() > 0 && endereco != null
					&& endereco.length() > 0 && numero != null
					&& numero.length() > 0 && bairro != null
					&& bairro.length() > 0 && cep != null && cep.length() > 0
					&& municipio != null && municipio.length() > 0
					&& !estado.equals("nulo")) {

				transaction = session.beginTransaction();
				UnidadeSaudeService uSaudeService = new UnidadeSaudeService(
						colecaoUS);

				UnidadeSaude unidadeSaude = new UnidadeSaude(nome, endereco,
						numero, bairro, cep,complemento, municipio, estado);

				mensagem = uSaudeService.adicionar(unidadeSaude);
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

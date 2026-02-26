package cederj.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import cederj.colecao.ColecaoParametrosConfiguracao;
import cederj.colecao.ColecaoParametrosConfiguracaoEmBDR;
import cederj.entity.ParametrosConfiguracao;
import cederj.excecao.ControllerException;
import cederj.service.ParametrosConfiguracaoService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class CadastrarParametroController
 */
public class CadastrarParametroController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CadastrarParametroController() {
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
		String qtdPas = request.getParameter("qtdPas");
		String vReembolso = request.getParameter("vReembolso");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoParametrosConfiguracao colecaoParametrosConfig = new ColecaoParametrosConfiguracaoEmBDR(
				session);
		
		transaction = session.beginTransaction();
		try {
			if (qtdPas != null && qtdPas.length() > 0 && vReembolso != null
					&& vReembolso.length() > 0) {
				ParametrosConfiguracaoService pConfigService = new ParametrosConfiguracaoService(
						colecaoParametrosConfig);
				Long config = pConfigService.contar();
				if (config==0) {
					ParametrosConfiguracao parametrosConfiguracao = new ParametrosConfiguracao(
							Integer.parseInt(qtdPas), Float
									.parseFloat(vReembolso));

					pConfigService.adicionar(parametrosConfiguracao);
					transaction.commit();

				} else {
				   mensagem="Ja existem parametros cadastrados. So e possivel altera-los.";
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

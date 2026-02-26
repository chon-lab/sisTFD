package cederj.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import cederj.colecao.ColecaoAgendamentoTransporte;
import cederj.colecao.ColecaoAgendamentoTransporteEmBDR;
import cederj.service.AgendamentoTransporteService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class ExcluirAgendamentoTransporte
 */
public class ExcluirAgendamentoTransController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExcluirAgendamentoTransController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Long id = Long.valueOf(request.getParameter("id"));
		
		Transaction transaction = null;
		String mensagem = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoAgendamentoTransporte colecaoAgendamentoT = new ColecaoAgendamentoTransporteEmBDR(session);
			
		try {

			transaction = session.beginTransaction();
			AgendamentoTransporteService agendamentoTService = new AgendamentoTransporteService(colecaoAgendamentoT);
			agendamentoTService.excluir(id);
			transaction.commit();
				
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
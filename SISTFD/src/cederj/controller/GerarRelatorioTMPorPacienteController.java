package cederj.controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;


import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;


import cederj.colecao.ColecaoPaciente;
import cederj.colecao.ColecaoPacienteEmBDR;
import cederj.service.PacienteService;

/**
 * Servlet implementation class GerarRelatorio
 */
public class GerarRelatorioTMPorPacienteController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GerarRelatorioTMPorPacienteController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String cns = request.getParameter("cns");
		
		String mensagem = null;
		
		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoPaciente colecaoPaciente = new ColecaoPacienteEmBDR(session);

		try {
			if(cns.length()>0 && cns != null){
				PacienteService pacienteService = new PacienteService(colecaoPaciente);
				mensagem=pacienteService.gerarRelatorioTMPorPaciente(cns);
			  } else {
				mensagem="Informe um CNS para gerar o relatório.";
			}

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

package cederj.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

import cederj.colecao.ColecaoNotaFiscal;
import cederj.colecao.ColecaoNotaFiscalEmBDR;
import cederj.colecao.ColecaoReembolso;
import cederj.colecao.ColecaoReembolsoEmBDR;
import cederj.entity.NotaFiscal;
import cederj.entity.Paciente;
import cederj.entity.Reembolso;
import cederj.entity.TratamentoMedico;

import cederj.service.NotaFiscalService;
import cederj.service.ReembolsoService;

/**
 * Servlet implementation class CadastrarReembolsoController
 */
public class SolicitarReembolsoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SolicitarReembolsoController() {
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

		String acompanhante = request.getParameter("acompanhante");
		String total = request.getParameter("totalGeral");
		String array = request.getParameter("arrayNF");
		String idPaciente = request.getParameter("idPaciente");
		String idTM = request.getParameter("idTM");

		String mensagem = null;
		Reembolso reembolsoEncontrado = null;

		Transaction transaction = null;
		Session session = Hibernate.getSessionFactory().openSession();
		try {
			String arrayNF = array.substring(1, array.length() - 1);
			String[] notasFiscais = arrayNF.split(",");

			List<NotaFiscal> listaNF = new ArrayList<NotaFiscal>();

			for (int i = 0; i < notasFiscais.length; i = i + 3) {
				String dt = notasFiscais[i].substring(1, notasFiscais[i]
						.length() - 1);
				String tipo = notasFiscais[i + 1].substring(1,
						notasFiscais[i + 1].length() - 1);
				String valor = notasFiscais[i + 2].substring(1,
						notasFiscais[i + 2].length() - 1);

				SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
				Date date = (Date) formato.parse(dt);

				NotaFiscal nf = new NotaFiscal(date, Float.parseFloat(valor),
						tipo);
				listaNF.add(nf);

			}

			Paciente paciente = session.load(Paciente.class, Long
					.parseLong(idPaciente));
			TratamentoMedico tm = session.load(TratamentoMedico.class, Long
					.parseLong(idTM));
			ColecaoReembolso colecaoReembolso = new ColecaoReembolsoEmBDR(
					session);
			transaction = session.beginTransaction();
			ReembolsoService reembolsoService = new ReembolsoService(
					colecaoReembolso);
			Date dataHoje = new Date();
			Reembolso reembolso = new Reembolso(dataHoje, Float
					.parseFloat(total), acompanhante, paciente, tm);
			mensagem = reembolsoService.adicionar(reembolso);

			reembolsoEncontrado = reembolsoService.buscarReembolsoPorData(
					reembolso.getDataSolicitacao(), paciente, tm);
			ColecaoNotaFiscal colecaoNF = new ColecaoNotaFiscalEmBDR(session);
			NotaFiscalService nfService = new NotaFiscalService(colecaoNF);
			if (reembolsoEncontrado != null) {
				for (NotaFiscal notaFiscal : listaNF) {
					notaFiscal.setReembolso(reembolsoEncontrado);
					nfService.adicionar(notaFiscal);
				}

			}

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

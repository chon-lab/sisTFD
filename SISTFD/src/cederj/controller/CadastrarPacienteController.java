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
import org.hibernate.Transaction;
import org.hibernate.Session;
import com.google.gson.Gson;

import cederj.colecao.ColecaoPaciente;
import cederj.colecao.ColecaoPacienteEmBDR;
import cederj.colecao.ColecaoTelefone;
import cederj.colecao.ColecaoTelefoneEmBDR;
import cederj.entity.Paciente;
import cederj.entity.Telefone;
import cederj.excecao.ControllerException;
import cederj.service.PacienteService;
import cederj.service.TelefoneService;
import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class CadastrarPacienteController
 */
public class CadastrarPacienteController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CadastrarPacienteController() {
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
		String sexo = request.getParameter("sexo");
		String dataNascimento = request.getParameter("dataNascimento");
		String cns = request.getParameter("cns");
		String cpf = request.getParameter("cpf");
		String nomeMae = request.getParameter("nomeMae");
		String nomePai = request.getParameter("nomePai");
		String endereco = request.getParameter("endereco");
		String numero = request.getParameter("numero");
		String bairro = request.getParameter("bairro");
		String complemento = request.getParameter("complemento");
		String cep = request.getParameter("cep");
		String arrayTelefone = request.getParameter("arrayTelefone");

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoPaciente colecaoPaciente = new ColecaoPacienteEmBDR(session);
		try {

			if (nome != null && nome.length() > 0 && sexo != null
					&& sexo.length() > 0 && dataNascimento != null
					&& dataNascimento.length() > 0 && cns != null
					&& cns.length() > 0 && sexo != null && sexo.length() > 0
					&& nomeMae != null && nomeMae.length() > 0
					&& nomePai != null && nomePai.length() > 0
					&& endereco != null && endereco.length() > 0
					&& numero != null && numero.length() > 0 && bairro != null
					&& bairro.length() > 0 && cep != null && cep.length() > 0) {

				String arrayTel = arrayTelefone.substring(1, arrayTelefone
						.length() - 1);
				String[] arrayTelefones = arrayTel.split(",");

				List<Telefone> listaTelefone = new ArrayList<Telefone>();

				for (int i = 0; i < arrayTelefones.length; i = i + 2) {
					String tipo = arrayTelefones[i].substring(1,
							arrayTelefones[i].length() - 1);
					String nTelefone = arrayTelefones[i + 1].substring(1,
							arrayTelefones[i + 1].length() - 1);
					Telefone telefone = new Telefone(tipo, nTelefone);
					listaTelefone.add(telefone);
				}

				transaction = session.beginTransaction();
				PacienteService pService = new PacienteService(colecaoPaciente);
				SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
				Date dataNasc = (Date) formato.parse(dataNascimento);
				Date dataHoje = new Date();
				Paciente paciente = new Paciente(nome, sexo.charAt(0),
						dataNasc, cns, cpf, nomeMae, nomePai, endereco, numero,
						bairro, complemento, cep, dataHoje);

				mensagem = pService.adicionar(paciente);

				Paciente pCadastrado = pService.buscarPacientePorCNS(cns);
				ColecaoTelefone colecaoTelefone = new ColecaoTelefoneEmBDR(
						session);
				TelefoneService telefoneService = new TelefoneService(colecaoTelefone);
				if (pCadastrado != null) {
					for (Telefone telefone : listaTelefone) {
						telefone.setPaciente(pCadastrado);
						telefoneService.adicionar(telefone);
					}
				}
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

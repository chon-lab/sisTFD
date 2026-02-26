package cederj.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import cederj.colecao.ColecaoPaciente;
import cederj.colecao.ColecaoPacienteEmBDR;
import cederj.entity.Paciente;
import cederj.excecao.ControllerException;
import cederj.service.PacienteService;

import com.google.gson.Gson;

import configuracaoHibernate.Hibernate;

/**
 * Servlet implementation class AlterarPacienteController
 */
public class AlterarPacienteController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public AlterarPacienteController() {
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
		
		// TODO Auto-generated method stub
		String id = request.getParameter("id");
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

		String mensagem = null;
		Transaction transaction = null;

		Session session = Hibernate.getSessionFactory().openSession();
		ColecaoPaciente colecaoPaciente = new ColecaoPacienteEmBDR(session);
		try {

			if (id != null && id.length() > 0 && nome != null
					&& nome.length() > 0 && sexo != null && sexo.length() > 0
					&& dataNascimento != null && dataNascimento.length() > 0
					&& cns != null && cns.length() > 0 && sexo != null
					&& sexo.length() > 0 && nomeMae != null
					&& nomeMae.length() > 0 && nomePai != null
					&& nomePai.length() > 0 && endereco != null
					&& endereco.length() > 0 && numero != null
					&& numero.length() > 0 && bairro != null
					&& bairro.length() > 0 && cep != null && cep.length() > 0) {

				transaction = session.beginTransaction();
				PacienteService pService = new PacienteService(colecaoPaciente);

				Paciente paciente = new Paciente();
				paciente.setId(Long.parseLong(id));
				paciente.setNome(nome);
				paciente.setSexo(sexo.charAt(0));

				SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
				Date date = (Date) formato.parse(dataNascimento);
				paciente.setDataNascimento(date);

				paciente.setCNS(cns);
				paciente.setCPF(cpf);
				paciente.setNomeMae(nomeMae);
				paciente.setNomePai(nomePai);
				paciente.setEndereco(endereco);
				paciente.setNumero(numero);
				paciente.setBairro(bairro);
				paciente.setComplemento(complemento);
				paciente.setCEP(cep);

				mensagem = pService.atualizar(paciente);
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

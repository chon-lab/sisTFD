package cederj.entity;

import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "paciente")
public class Paciente {

	@Id
	@GeneratedValue
	@Column(name = "id_paciente")
	private Long id;

	@Column(nullable=false)
	@Temporal(TemporalType.DATE)
	private Date dataCadastro;

	@Column(nullable = false, unique = true)
	private String nome;

	@Column(nullable = false)
	private Character sexo;

	@Column(nullable = false)
	@Temporal(TemporalType.DATE)
	private Date dataNascimento;

	@Column(nullable = false, unique = true)
	private String CNS;

	private String CPF;

	@Column(nullable = false)
	private String nomeMae;

	@Column(nullable = false)
	private String nomePai;

	@Column(nullable = false)
	private String endereco;

	@Column(nullable = false)
	private String numero;

	@Column(nullable = false)
	private String bairro;

	private String complemento;

	@Column(nullable = false)
	private String CEP;

	@OneToMany(mappedBy = "paciente", fetch = FetchType.LAZY)
	private List<TratamentoMedico> listaTM;

	@OneToMany(mappedBy = "paciente", fetch = FetchType.EAGER, targetEntity = Telefone.class)
	private List<Telefone> telefone;

	public Paciente() {
	}

	public Paciente(String nome, Character sexo, Date dataNascimento,
			String cns, String cpf, String nomeMae, String nomePai,
			String endereco, String numero, String bairro, String complemento,
			String cep, Date dataCadastro) {

		this.nome = nome;
		this.sexo = sexo;
		this.dataNascimento = dataNascimento;
		this.CNS = cns;
		this.CPF = cpf;
		this.nomeMae = nomeMae;
		this.nomePai = nomePai;
		this.endereco = endereco;
		this.numero = numero;
		this.bairro = bairro;
		this.complemento = complemento;
		this.CEP = cep;
		this.dataCadastro=dataCadastro;
	}

	public List<Telefone> getTelefone() {
		return telefone;
	}

	public void setTelefone(List<Telefone> telefone) {
		this.telefone = telefone;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Character getSexo() {
		return sexo;
	}

	public void setSexo(Character sexo) {
		this.sexo = sexo;
	}

	public String getCNS() {
		return CNS;
	}

	public void setCNS(String cNS) {
		CNS = cNS;
	}

	public String getCPF() {
		return CPF;
	}

	public void setCPF(String cPF) {
		CPF = cPF;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public String getNomePai() {
		return nomePai;
	}

	public void setNomePai(String nomePai) {
		this.nomePai = nomePai;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getCEP() {
		return CEP;
	}

	public void setCEP(String cEP) {
		CEP = cEP;
	}

	public Date getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getNumero() {
		return numero;
	}

	/*
	 * public Date getDataInscricao() { return dataInscricao; } public void
	 * setDataInscricao(Date dataInscricao) { this.dataInscricao =
	 * dataInscricao; }
	 */


	public Date getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	
	public List<TratamentoMedico> getListaTM() {
		return listaTM;
	}

	public void setListaTM(List<TratamentoMedico> listaTM) {
		this.listaTM = listaTM;
	}
}

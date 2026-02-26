package cederj.colecao;


import java.util.List;
import cederj.excecao.ColecaoException;

public interface Colecao<T> {
	
	public void adicionar(T obj)throws ColecaoException; 
	public void atualizar(T obj) throws ColecaoException;
	public void excluir(Long id) throws ColecaoException;
	public Object buscar()throws ColecaoException;
	public List<T> todos() throws ColecaoException;
	public List<T> todosIlike(String campo, String valor) throws ColecaoException;
	public Long contar() throws ColecaoException;
	public void setClasse(Class<T> classe);
	public void setCampoOrdenacao(String campoOrdenacao);
	public void setListaRestricao(List<Object> listaRestricao);
	

}

package dao;

import javax.persistence.EntityManager;

import entidades.Pincel;
import util.JPAUtil;

public class PincelDao {
	public static void salvar(Pincel p) {
		EntityManager em = JPAUtil.criarEntityManager();
		em.getTransaction().begin();
		em.persist(p);
		em.getTransaction().commit();
		em.close();
	}
	public static void editar(Pincel p) {
		EntityManager em = JPAUtil.criarEntityManager();
		em.getTransaction().begin();
		em.merge(p);
		em.getTransaction().commit();
		em.close();
	}
	public static void excluir(Pincel p) {
		EntityManager em = JPAUtil.criarEntityManager();
	}
	public static void listarPorId(Integer id) {
		EntityManager em = JPAUtil.criarEntityManager();
	}
	public static void listarTodos() {
		EntityManager em = JPAUtil.criarEntityManager();
	}
}

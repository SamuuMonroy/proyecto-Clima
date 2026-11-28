package Repository;
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;
import java.util.List;

import Model.Categoria;
import jakarta.persistence.EntityManager;
import util.JPAUtil;

public class CategoriaDAO implements Serializable {

	private static final long serialVersionUID = 9114894075075989610L;

	public void guardar(CategoriaDAO categoria) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(categoria);
			em.getTransaction().commit();
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public void actualizar(Categoria categoria) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(categoria);
			em.getTransaction().commit();
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public void eliminar(int id) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			Categoria categoria = em.find(Categoria.class, id);
			if (categoria != null) {
				em.remove(categoria);
			}
			em.getTransaction().commit();
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	public Categoria buscarPorId(int id) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			return em.find(Categoria.class, id);
		} finally {
			em.close();
		}
	}

	public List<Categoria> listarTodas() {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			return em.createQuery("SELECT c FROM Categoria c ORDER BY c.nombre ASC", Categoria.class).getResultList();
		} finally {
			em.close();
		}
	}
}
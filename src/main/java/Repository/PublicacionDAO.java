package Repository;
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;
import java.util.List;

import Model.Publicacion;
import jakarta.persistence.EntityManager;
import util.JPAUtil;

public class PublicacionDAO implements Serializable {

	private static final long serialVersionUID = -7133192536060853469L;

	public void guardar(Publicacion publicacion) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(publicacion);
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

	public void actualizar(Publicacion publicacion) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(publicacion);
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
			Publicacion publicacion = em.find(Publicacion.class, id);
			if (publicacion != null) {
				em.remove(publicacion);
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

	public Publicacion buscarPorId(int id) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			return em.find(Publicacion.class, id);
		} finally {
			em.close();
		}
	}

	//De la más reciente a la más antigua
	public List<Publicacion> listarTodas() {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			return em.createQuery(
					"SELECT p FROM Publicacion p ORDER BY p.fechaPublicacion DESC, p.id DESC",
					Publicacion.class).getResultList();
		} finally {
			em.close();
		}
	}

	//Filtrar por categoría (dónde se encontró la información), también más reciente primero
	public List<Publicacion> listarPorCategoria(int categoriaId) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			return em.createQuery(
					"SELECT p FROM Publicacion p WHERE p.categoria.id = :catId ORDER BY p.fechaPublicacion DESC, p.id DESC",
					Publicacion.class)
					.setParameter("catId", categoriaId)
					.getResultList();
		} finally {
			em.close();
		}
	}
}

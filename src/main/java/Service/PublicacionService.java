package Service;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import Model.Categoria;
import Model.Publicacion;
import Repository.CategoriaDAO;
import Repository.PublicacionDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PublicacionService implements Serializable {

	private static final long serialVersionUID = -2604438546640848166L;
	
	@Inject
	private PublicacionDAO publicacionRepository;

	@Inject
	private CategoriaDAO categoriaRepository;

	public void guardar(Publicacion publicacion) {
		if (publicacion.getFechaPublicacion() == null) {
			publicacion.setFechaPublicacion(LocalDateTime.now());
		}
		if (publicacion.getCategoria() != null && publicacion.getCategoria().getId() > 0) {
			Categoria cat = categoriaRepository.buscarPorId(publicacion.getCategoria().getId());
			if (cat != null) {
				publicacion.setCategoria(cat);
			}
		}
		publicacionRepository.guardar(publicacion);
	}

	public void actualizar(Publicacion publicacion) {
		if (publicacion.getFechaPublicacion() == null) {
			publicacion.setFechaPublicacion(LocalDateTime.now());
		}
		if (publicacion.getCategoria() != null && publicacion.getCategoria().getId() > 0) {
			Categoria cat = categoriaRepository.buscarPorId(publicacion.getCategoria().getId());
			if (cat != null) {
				publicacion.setCategoria(cat);
			}
		}
		publicacionRepository.actualizar(publicacion);
	}

	public void eliminar(int id) {
		publicacionRepository.eliminar(id);
	}

	public Publicacion buscarPorId(int id) {
		return publicacionRepository.buscarPorId(id);
	}

	public List<Publicacion> listarTodas() {
		return publicacionRepository.listarTodas();
	}

	public List<Publicacion> listarPorCategoria(int categoriaId) {
		if (categoriaId <= 0) {
			return publicacionRepository.listarTodas();
		}
		return publicacionRepository.listarPorCategoria(categoriaId);
	}
}

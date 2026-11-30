package Service;
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;
import java.util.List;

import Model.Categoria;
import Repository.CategoriaDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CategoriaService implements Serializable {

	private static final long serialVersionUID = 2450400811989534619L;
	
	@Inject
	private CategoriaDAO categoriaRepository;

	public void guardar(Categoria categoria) {
		if (categoria != null && categoria.getNombre() != null && !categoria.getNombre().equals("")) {
			categoriaRepository.guardar(categoria);
		}
	}

	public void actualizar(Categoria categoria) {
		if (categoria != null && categoria.getNombre() != null && !categoria.getNombre().equals("")) {
			categoriaRepository.actualizar(categoria);
		}
	}

	public void eliminar(int id) {
		categoriaRepository.eliminar(id);
	}

	public Categoria buscarPorId(int id) {
		return categoriaRepository.buscarPorId(id);
	}

	public List<Categoria> listarTodas() {
		return categoriaRepository.listarTodas();
	}
}

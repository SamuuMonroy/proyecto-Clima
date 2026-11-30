package Controller;
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;
import java.util.List;

import Model.Categoria;
import Service.CategoriaService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("categoriaController")
@SessionScoped
public class CategoriaController implements Serializable {

	private static final long serialVersionUID = 4120987316550123987L;

	@Inject
	private CategoriaService cService;

	@Inject
	private SesionController sesionBean;

	private Categoria categoria;
	private List<Categoria> listaCategorias;

	public CategoriaController() {
		categoria = new Categoria();
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public List<Categoria> getListaCategorias() {
		return listaCategorias;
	}

	public void setListaCategorias(List<Categoria> listaCategorias) {
		this.listaCategorias = listaCategorias;
	}

	@PostConstruct
	public void init() {
		cargarCategorias();
	}

	public void cargarCategorias() {
		listaCategorias = cService.listarTodas();
	}

	public void guardar() {
		if (sesionBean == null || !"PUBLICADOR".equals(sesionBean.getRol())) {
			return;
		}
		cService.guardar(categoria);
		categoria = new Categoria();
		cargarCategorias();
	}
}


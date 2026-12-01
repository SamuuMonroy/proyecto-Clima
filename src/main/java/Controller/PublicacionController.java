package Controller;
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;
import java.util.List;

import Model.Categoria;
import Model.Publicacion;
import Service.PublicacionService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("publicacionBean")
@ViewScoped
public class PublicacionController implements Serializable {

	private static final long serialVersionUID = -551890330881429001L;
	
	@Inject
	private PublicacionService pService;
	
	@Inject
	private SesionController sesionBean;

	private Publicacion publicacion;
	private Publicacion publicacionSeleccionada;
	private List<Publicacion> listaPublicaciones;
	private int categoriaFiltroId;
	private int modoEdicion;
	
	public PublicacionController(PublicacionService pService, SesionController sesionBean, Publicacion publicacion, Publicacion publicacionSeleccionada, List<Publicacion> listaPublicaciones, int categoriaFiltroId, int modoEdicion) {
		super();
		this.pService = pService;
		this.sesionBean = sesionBean;
		this.publicacion = publicacion;
		this.publicacionSeleccionada = publicacionSeleccionada;
		this.listaPublicaciones = listaPublicaciones;
		this.categoriaFiltroId = categoriaFiltroId;
		this.modoEdicion = modoEdicion;
	}
	
	public PublicacionController() {
		publicacion = new Publicacion();
		categoriaFiltroId = 0;
		modoEdicion = 0;
	}

	public PublicacionService getpService() {
		return pService;
	}

	public void setpService(PublicacionService pService) {
		this.pService = pService;
	}

	public SesionController getSesionBean() {
		return sesionBean;
	}

	public void setSesionBean(SesionController sesionBean) {
		this.sesionBean = sesionBean;
	}

	public Publicacion getPublicacion() {
		if (publicacion == null) {
			publicacion = new Publicacion();
		}
		if (publicacion.getCategoria() == null) {
			publicacion.setCategoria(new Categoria());
		}
		return publicacion;
	}

	public void setPublicacion(Publicacion publicacion) {
		this.publicacion = publicacion;
	}

	public Publicacion getPublicacionSeleccionada() {
		return publicacionSeleccionada;
	}

	public void setPublicacionSeleccionada(Publicacion publicacionSeleccionada) {
		this.publicacionSeleccionada = publicacionSeleccionada;
	}

	public List<Publicacion> getListaPublicaciones() {
		return listaPublicaciones;
	}

	public void setListaPublicaciones(List<Publicacion> listaPublicaciones) {
		this.listaPublicaciones = listaPublicaciones;
	}

	public int getCategoriaFiltroId() {
		return categoriaFiltroId;
	}

	public void setCategoriaFiltroId(int categoriaFiltroId) {
		this.categoriaFiltroId = categoriaFiltroId;
	}

	public int getModoEdicion() {
		return modoEdicion;
	}

	public void setModoEdicion(int modoEdicion) {
		this.modoEdicion = modoEdicion;
	}
	
	@PostConstruct
	public void init() {
		cargarPublicaciones();
	}
	
	private String paraPublicar() {
		if (sesionBean == null) {
			return "NO";
		}
		if ("PUBLICADOR".equals(sesionBean.getRol())) {
			return "SI";
		}
		return "NO";
	}
	
	public void cargarPublicaciones() {
		if (categoriaFiltroId > 0) {
			listaPublicaciones = pService.listarPorCategoria(categoriaFiltroId);
		} else {
			listaPublicaciones = pService.listarTodas();
		}
	}
	
	public void guardar_Actualizar() {
		if (!"SI".equals(paraPublicar())) {
			return;
		}
		
		if (modoEdicion == 1) {
			pService.actualizar(publicacion);
		} else {
			pService.guardar(publicacion);
		}
		cargarPublicaciones();
		limpiarFormulario();
	}

	public void prepararEdicion(Publicacion pub) {
		publicacion = pub;
		if (publicacion.getCategoria() == null) {
			publicacion.setCategoria(new Categoria());
		}
		modoEdicion = 1;
	}

	public void eliminar(int id) {
		if (!"SI".equals(paraPublicar())) {
			return;
		}
		pService.eliminar(id);
		cargarPublicaciones();
	}
	
	public void limpiarFormulario() {
		publicacion = new Publicacion();
		publicacion.setCategoria(new Categoria());
		modoEdicion = 0;
	}

	public void verDetalle(Publicacion pub) {
		publicacionSeleccionada = pub;
	}

	public String volverALector() {
		cargarPublicaciones();
		return "lector";
	}
	
	public String getTextoModo() {
	    if (modoEdicion == 1) {
	        return "Editar Publicación";
	    }
	    return "Nueva Publicación";
	}

	public String getTextoBotonGuardar() {
	    if (modoEdicion == 1) {
	        return "Actualizar Publicación";
	    }
	    return "Guardar Publicación";
	}
}

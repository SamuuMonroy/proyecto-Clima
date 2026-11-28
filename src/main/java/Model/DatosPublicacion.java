package Model;
// Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;
import java.time.LocalDateTime;

public class DatosPublicacion implements Serializable {

	private static final long serialVersionUID = -7111331285726864965L;

	private int id;
    private String titulo;
    private String autor;
    private LocalDateTime fechaPublicacion;
    
	public DatosPublicacion(int id, String titulo, String autor, LocalDateTime fechaPublicacion) {
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
		this.fechaPublicacion = fechaPublicacion;
	}
    
	public DatosPublicacion() {
    
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public LocalDateTime getFechaPublicacion() {
		return fechaPublicacion;
	}

	public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
		this.fechaPublicacion = fechaPublicacion;
	}
}

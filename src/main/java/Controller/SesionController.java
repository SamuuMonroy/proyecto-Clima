package Controller;
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello
import java.io.Serializable;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("sesionBean")
@SessionScoped
public class SesionController implements Serializable {

	private static final long serialVersionUID = 1664401016790498315L;
	
	private String rol = "LECTOR";

	public SesionController() {

	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}
	
	public void cambiarRolPublicador() {
		this.rol = "PUBLICADOR";
	}
	
	public void cambiarRolLector() {
		this.rol = "LECTOR";
	}
	

}

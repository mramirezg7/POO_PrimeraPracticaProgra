package Banco;

public class Administrador {
    //Atributos
    private String nombreCompleto;
    private String cedula;
    private String correo;
    private String contrasena;

    //Constructor
    public Administrador (String nombreCompletoObjeto, String cedulaObjeto,
                          String correoObjeto, String contrasenaObjeto){
        nombreCompleto = nombreCompletoObjeto;
        cedula = cedulaObjeto;
        correo = correoObjeto;
        contrasena = contrasenaObjeto;
    }

    //Getters
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public String getCedula() {
        return cedula;
    }
    public String getCorreo() {
        return correo;
    }
    public String getContrasena() {
        return contrasena;
        /*NOTA: tengo que hacer algo ya que me imagino que
        contraseña no se tiene que mostrar*/
    }

    //Setters
    public void setNombreCompleto(String nuevoNombreCompleto) {
        nombreCompleto = nuevoNombreCompleto;
    }
    public void setCedula(String nuevaCedula) {
        cedula = nuevaCedula;
    }
    public void setCorreo(String nuevoCorreo) {
        correo = nuevoCorreo;
    }
    public void setContrasena(String nuevaContrasena) {
        contrasena = nuevaContrasena;
    }

    //Métodos

    //equals()
    public boolean equals (Administrador administradorComparar){
        return cedula.equals(administradorComparar.cedula);
    }

    public boolean validarLogin(String correo, String contrasena){
        return this.correo.equals(correo) && this.contrasena.equals(contrasena);
    }

    //toString
    public String toString(){
        return "Nombre Completo:' " + nombreCompleto + "\n" +
                "Cedula:" + cedula + "\n" +
                "Correo: " + correo + ".\n";
    }
}

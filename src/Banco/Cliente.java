package Banco;

public class Cliente {
    //Atributos
    private String nombreCompleto;
    private String cedula;
    private char sexo;
    private String correo;
    private String contrasena;
    private String profesion;
    private String direccion;

    //Constructor
    public Cliente (String nombreCompletoObjeto,
                    String cedulaObjeto,
                    char sexoObjeto,
                    String correoObjeto,
                    String contrasenaObjeto,
                    String profesionObjeto,
                    String direccionObjeto){
        nombreCompleto = nombreCompletoObjeto;
        cedula = cedulaObjeto;
        sexo = sexoObjeto;
        correo = correoObjeto;
        contrasena = contrasenaObjeto;
        profesion = profesionObjeto;
        direccion = direccionObjeto;
    }

    //Getters
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public String getCedula() {
        return cedula;
    }
    public char getSexo() {
        return sexo;
    }
    public String getCorreo() {
        return correo;
    }
    public String getProfesion() {
        return profesion;
    }
    public String getDireccion() {
        return direccion;
    }

    //Setters
    public void setNombreCompleto(String nuevoNombreCompleto) {
        nombreCompleto = nuevoNombreCompleto;
    }
    public void setCedula(String nuevaCedula) {
        cedula = nuevaCedula;
    }
    public void setSexo(char nuevoSexo) {
        sexo = nuevoSexo;
    }
    public void setCorreo(String nuevoCorreo) {
        correo = nuevoCorreo;
    }
    public void setContrasena(String nuevaContrasena) {
        contrasena = nuevaContrasena;
    }
    public void setProfesion(String nuevaProfesion) {
        profesion = nuevaProfesion;
    }
    public void setDireccion(String nuevaDireccion) {
        direccion = nuevaDireccion;
    }
    //Métodos

    //Hay que hacer algo para validar la contraseña con el equals

    //toString
    public String toString(){
        return "\nNombre Completo: " + nombreCompleto + "\n" +
                "Cédula: " + cedula + "\n" +
                "Género: " + sexo + "\n" +
                "Correo: " + correo + "\n" +
                "Profesión: " + profesion + "\n" +
                "Dirección: " + direccion + ".\n";
    }

    //equals().
    /*Los string se comparan usando equals y los números, boolean o char
    con "==" edad == clienteComparar.edad */
    public boolean equals (Cliente clienteComparar){
        return cedula.equals(clienteComparar.cedula);
    }

    public boolean validarLogin(){
        return this.correo.equals(correo) && this.contrasena.equals(contrasena);
    }


}

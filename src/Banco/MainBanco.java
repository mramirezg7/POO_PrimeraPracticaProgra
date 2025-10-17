package Banco;

public class MainBanco {
    public static void main(String[] args) {

    Administrador nuevoAdmin = new Administrador("Romario Salas",
            "133664455", "admin@correo.com", "rsalas132");

    boolean verificarAdmin = nuevoAdmin.validarLogin("admin@correo.com", "rsalas132");

    Cliente nuevoCliente = new Cliente("Javier Ruiz",
            "113130404", 'M', "javier@correo.com",
            "123javier", "Recepcionista", "Manuel Antonio");

    Cliente otroCliente = new Cliente("Oscar Rojas",
            "605050808", 'M', "oscar@correo.com",
            "12Oscar3", "Cajero", "Quepos");

    //Para hacer comparación entre clientes usando el equals
    if(nuevoCliente.equals(otroCliente)){
        System.out.println("\nEl cliente " + nuevoCliente.getNombreCompleto() + " tiene " +
                "los mismos datos que el cliente " + otroCliente.getNombreCompleto());
    }
    else {
        System.out.println("\nLos clientes " + nuevoCliente.getNombreCompleto() + " y " +
                otroCliente.getNombreCompleto() + " son diferentes personas.");
    }

    //Aquí estoy haciendo el uso del toString para imprimir lo que deseo mostrar
    System.out.println(nuevoCliente);

    CuentaAhorro miAhorro = new CuentaAhorro("123987", 500.00, 13,
            nuevoCliente);
    CuentaDebito miDebito = new CuentaDebito("987123", 200.00, 13,
            nuevoCliente);
    CuentaCredito miCredito = new CuentaCredito("333777",
            600, "Cash Back", otroCliente);

    System.out.println("\nCuenta de Ahorro: " + miAhorro);
    miAhorro.depositarDinero(700.00);
    System.out.println("Después de depositar $700: " + miAhorro);
    miAhorro.retirarDinero(460);
    System.out.println("Después de retirar $460: " + miAhorro);
    miAhorro.generarIntereses();
    System.out.println("Monto con intereses: " + miAhorro);

    miAhorro.setEstaActiva(false);
    miAhorro.depositarDinero(50);





    }
}

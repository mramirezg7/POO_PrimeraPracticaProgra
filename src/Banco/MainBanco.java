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

        System.out.println("\nCuenta de Ahorros: " + miAhorro);
        /*System.out.println("\nCuenta de Débito: " + miDebito);
        System.out.println("\nCuenta de Crédito: " + miCredito);*/

        //PRUEBAS EN CUENTA AHORROS

        //DEPÓSITO
        double montoDeposito = 700.00;
        if (!miAhorro.isEstaActiva()){
            System.out.println("ERROR: La cuenta de AHORROS está inactiva.");
        }
        else if (montoDeposito<=0) {
            System.out.println("ERROR: El monto a depositar tiene que ser positivo");
        }
        else {
            miAhorro.depositarDinero(montoDeposito);
            System.out.println("Ingresó: $" + montoDeposito + " a la cuenta, para un nuevo balance de: $" + miAhorro.getSaldo());
        }

        //RETIRO
        double montoRetiro = 460.00;
        if (!miAhorro.isEstaActiva()){
            System.out.println("ERROR: La cuenta de AHORROS está inactiva.");
        }
        else if (montoRetiro <= 0) {
            System.out.println("ERROR: El monto a depositar tiene que ser positivo");
        }
        else if (miAhorro.getSaldo() - montoRetiro < 100) {
            System.out.println("ERROR: El saldo no puede ser menor que $100");
        }
        else {
            miAhorro.retirarDinero(montoRetiro);
            System.out.println("\nSe hizo un retiro de: $" + montoRetiro + " para un nuevo balance de: $" + miAhorro.getSaldo());
        }

        //INTERESES
        if (!miAhorro.isEstaActiva()){
            System.out.println("ERROR: La cuenta está inactiva");
        }
        else {
            miAhorro.generarIntereses();
            System.out.println("Saldo nuevo con los intereses: " + miAhorro.getSaldo());
        }

        //PRUEBA CUENTA INACTIVA
        miAhorro.setEstaActiva(false);
        double montoDepositoInactivo = 60.00;
        if (!miAhorro.isEstaActiva()){
            System.out.println("Intento de depósito: $"+montoDepositoInactivo);
            System.out.println("\nERROR: La cuenta de ahorros está inactiva");
        }

        //PRUEBA CUENTA DEBITO
        System.out.println("\nCuenta de débito: " + miDebito);
        double montoDepositoDebito = 150.00;
        if (!miDebito.isEstaActiva()){
            System.out.println("ERROR: La cuenta débito está inactiva.");
        }
        else if (montoDepositoDebito <=0 ) {
            System.out.println("ERROR: El monto a depositar, tiene que ser positivo.");
        }
        else {
            miDebito.depositar(montoDepositoDebito);
            System.out.println("Ingresó: $" + montoDepositoDebito + " a la cuenta, para un nuevo balance de: $" + miDebito.getSaldo());
        }

        //CRÈDITO
        System.out.println("\nCuenta de crédito" + miCredito);
        double montoRetiroCredito = 300.00;
        if (!miCredito.isEstaActiva()){
            System.out.println("ERROR: La cuenta de crédito está inactiva.");
        }
        else if (montoRetiroCredito <= 0) {
            System.out.println("ERROR: El monto a retirar tiene que ser positivo.");
        }
        else if (miCredito.getSaldo() - montoRetiroCredito < -miCredito.getLimiteCredito()) {
            System.out.println("ERROR: No se puede pasar del límite");
        }
        else {
            miCredito.retirar(montoRetiroCredito);
            System.out.println("Se realizó un retiro de: $" + montoRetiroCredito + " a la cuenta, para un nuevo balance de: $" + miCredito.getSaldo());
        }

        double montoAbonoCredito = 100.0;
        if (!miCredito.isEstaActiva()){
            System.out.println("ERROR: La cuenta de crédito está inactiva");
        }
        else if (montoAbonoCredito <=0) {
            System.out.println("ERROR: El monto a abonar tiene que ser positivo.");
        }
        else if (miCredito.getSaldo() + montoAbonoCredito >0) {
            System.out.println("ERROR: El saldo no puede ser positivo");
        }
        else {
            miCredito.abonar(montoAbonoCredito);
            System.out.println("Se abonó: $" + montoAbonoCredito + " a la cuenta, para un nuevo balance de: $" + miCredito.getSaldo());
        }

    }
}

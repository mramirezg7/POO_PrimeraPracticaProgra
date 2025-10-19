package Banco;

public class CuentaAhorro {
    //Atributos
    private String numeroCuenta;
    private double saldo;
    private boolean estaActiva;
    private double porcentajeIntereses;
    private Cliente cliente;

    //Constructor

    public CuentaAhorro(String numeroCuentaObjeto,
                        double saldoObjeto, double porcentajeInteresesObjeto,
                        Cliente clienteObjeto){
        if (saldoObjeto < 100) {
            throw new IllegalArgumentException ("El saldo debe ser $100 o mas");
        }
        numeroCuenta = numeroCuentaObjeto;
        saldo = saldoObjeto;
        estaActiva = true;
        porcentajeIntereses = porcentajeInteresesObjeto;
        cliente = clienteObjeto;
    }

    //Getters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public double getSaldo() {
        return saldo;
    }
    public boolean isEstaActiva() {
        return estaActiva;
    }
    public double getPorcentajeIntereses() {
        return porcentajeIntereses;
    }
    public Cliente getCliente() {
        return cliente;
    }

    //Setters
    public void setNumeroCuenta(String nuevoNumeroCuenta) {
        numeroCuenta = nuevoNumeroCuenta;
    }
    public void setSaldo(double nuevoSaldo) {
        saldo = nuevoSaldo;
    }
    public void setEstaActiva(boolean siEstaActiva) {
        estaActiva = siEstaActiva;
    }
    public void setPorcentajeIntereses(double nuevoPorcentajeIntereses) {
        porcentajeIntereses = nuevoPorcentajeIntereses;
    }
    public void setCliente(Cliente nuevoCliente) {
        cliente = nuevoCliente;
    }

    //Métodos.
    /*
    Hay una forma de dar Error con el "throw new illegal..." para indicar al usuario
    que la cuenta ahorros tiene que tener $100 o mas
     */

    public void depositarDinero (double nuevoMonto){
        if (!estaActiva){
            throw new IllegalStateException("La cuenta no está activa.");
        }
        if (nuevoMonto <= 0){
            throw new IllegalArgumentException ("El monto debe ser positivo!.");
        }
        saldo += nuevoMonto;
    }

    public void retirarDinero (double nuevoMonto){
        if (!estaActiva){
            throw new IllegalStateException("La cuenta no está activa.");
        }
        if (nuevoMonto <= 0){
            throw new IllegalArgumentException ("El monto debe ser positivo!.");
        }

        if (saldo - nuevoMonto < 100){
            throw new IllegalStateException ("El saldo no puede ser menor que $100.");
        }
        saldo -= nuevoMonto;
    }

    public void generarIntereses(){
        if (!estaActiva){
            throw new IllegalStateException("La cuenta no está activa.");
        }
        saldo += saldo * (porcentajeIntereses /100);
    }

    //equals (Para ver si hay dos cuentas con el mismo número que debería ser único para c/u
    public boolean equals (CuentaAhorro cuentaAhorroComparar){
        return numeroCuenta.equals(cuentaAhorroComparar.numeroCuenta);
    }

    //toString
    public String toString(){
        return "\nNumero de Cuenta: " + numeroCuenta + "\n" +
                "Saldo: $" + saldo + "\n" +
                "Estado: " + estaActiva + "\n" +
                "Porcentaje de Intereses: " + porcentajeIntereses + "\n" +
                "Cliente: " + cliente.getNombreCompleto() + "\n";
    }


}

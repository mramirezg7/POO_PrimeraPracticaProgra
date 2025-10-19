package Banco;

public class CuentaDebito {
    //Atributos
    private String numeroCuenta;
    private double saldo;
    private boolean estaActiva;
    private double porcentajeIntereses;
    private Cliente cliente;

    //Constructor
    public CuentaDebito (String numeroCuentaObjeto, double saldoObjeto,
                         double porcentajeInteresesObjeto, Cliente clienteObjeto){
        if (saldoObjeto < 0){
            throw new IllegalArgumentException("El monto no puede ser negativo");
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

    //Métodos

    public void depositar(double monto){
        if (!estaActiva) {
            throw new IllegalStateException("La cuenta no está activa");
        }
        if (monto <=0){
            throw new IllegalArgumentException("El monto tiene que ser positivo.");
        }
        saldo += monto;
    }

    public void retirar(double monto){
        if (!estaActiva) {
            throw new IllegalStateException("La cuenta no está activa");
        }
        if (monto <= 0){
            throw new IllegalArgumentException("El monto tiene que ser positivo.");
        }
        if (saldo - monto < 0){
            throw new IllegalStateException("El saldo no puede ser negativo");
        }
        saldo -= monto;
    }

    public void generarIntereses (){
        if (!estaActiva) {
            throw new IllegalStateException("La cuenta no está activa");
        }
        saldo += saldo * (porcentajeIntereses / 100);
    }

    public boolean equals (CuentaDebito cuentaDebitoComparar){
        return numeroCuenta.equals(cuentaDebitoComparar.numeroCuenta);
    }

    public String toString(){
        return "\nNúmero de Cuenta: " + numeroCuenta + "\n" +
                "Saldo: $" + saldo + "\n" +
                "Estado: " + estaActiva + "\n" +
                "Porcentaje de Intereses: " + porcentajeIntereses + "\n" +
                "Cliente: " + cliente.getNombreCompleto() + ".\n";
    }

}

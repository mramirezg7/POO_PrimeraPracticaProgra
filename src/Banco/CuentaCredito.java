package Banco;

public class CuentaCredito {

    //Atributos
    private String numeroCuenta;
    private double saldo;
    private boolean estaActiva;
    private double limiteCredito;
    private String tipo;
    private Cliente cliente;

    //Constructor
    public CuentaCredito (String numeroCuentaObjeto, double limiteCreditoObjeto,
                          String tipoObjeto, Cliente clienteObjeto){
        if (limiteCreditoObjeto <= 0){
            throw new IllegalArgumentException("El límite de crédito tiene que ser positivo");
        }
        numeroCuenta = numeroCuentaObjeto;
        saldo = 0;
        estaActiva = true;
        limiteCredito = limiteCreditoObjeto;
        tipo = tipoObjeto;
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
    public double getLimiteCredito() {
        return limiteCredito;
    }
    public String getTipo() {
        return tipo;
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
    public void setLimiteCredito(double nuevoLimiteCredito) {
        limiteCredito = nuevoLimiteCredito;
    }
    public void setTipo(String nuevoTipo) {
        tipo = nuevoTipo;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    //Métodos
    public void retirar(double monto){
        if (!estaActiva) {
            throw new IllegalStateException("La cuenta no está activa");
        }
        if (monto <= 0){
            throw new IllegalArgumentException("El monto tiene que ser positivo");
        }
        if (saldo - monto < -limiteCredito) {
            throw new IllegalStateException("No se puede pasar del límite");
        }
        saldo -= monto;
    }

    public void abonar(double monto){
        if (!estaActiva) {
            throw new IllegalStateException("La cuenta no está activa");
        }
        if (monto <= 0){
            throw new IllegalArgumentException("El monto tiene que ser positivo");
        }
        if (saldo + monto > 0) {
            throw new IllegalStateException("El saldo no puede ser positivo");
        }
        saldo += monto;
    }

    //Equals
    public boolean equals (CuentaCredito cuentaCreditoComparar){
        return numeroCuenta.equals(cuentaCreditoComparar.numeroCuenta);
    }

    //toString
    public String toString(){
        return "Numero de cuenta: " + numeroCuenta + "\n" +
                "Saldo: $" + saldo + "\n" +
                "Estado: " + estaActiva + "\n" +
                "Límite de Crédito: " + limiteCredito  + "\n" +
                "Tipo: " + tipo + "\n" +
                "Cliente: " + cliente.getNombreCompleto()  + ".\n";
    }

}

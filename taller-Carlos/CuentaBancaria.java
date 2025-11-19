public class CuentaBancaria {
    private String numeroCuenta;
private String titular;
private double saldo;

public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
    this.numeroCuenta = numeroCuenta;
    this.titular = titular;
    this.saldo = saldo;
}


public String getNumeroCuenta() {
    return numeroCuenta;
}

public String getTitular() {
    return titular;
}

public double getSaldo() {
    return saldo;
}


public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
}

public void setTitular(String titular) {
    this.titular = titular;
}

public void setSaldo(double saldo) {
    this.saldo = saldo;
}


public void depositar(double monto) {
    if (monto > 0) {
        saldo += monto;
        System.out.println("Depósito exitoso de $" + monto);
    } else {
        System.out.println("El monto debe ser positivo.");
    }
}


public void retirar(double monto) {
    if (monto > 0 && monto <= saldo) {
        saldo -= monto;
        System.out.println("Retiro exitoso de $" + monto);
    } else {
        System.out.println("Fondos insuficientes o monto inválido.");
    }
}

public void mostrarDatos() {
    System.out.println("Número de Cuenta: " + numeroCuenta);
    System.out.println("Titular: " + titular);
    System.out.println("Saldo disponible: $" + saldo);
}

}

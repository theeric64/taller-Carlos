public class Main { public static void main(String[] args) { CuentaBancaria cuenta = new CuentaBancaria("123456789", "Eric", 1000.0);
 cuenta.mostrarDatos();
    cuenta.depositar(500.0);
    cuenta.retirar(300.0);
    cuenta.mostrarDatos();
}
}

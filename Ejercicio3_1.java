// Excepción checked personalizada
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente. Saldo actual: " + saldo + 
                ", monto solicitado: " + monto
            );
        }
        saldo -= monto;
        System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
    }
}

public class Ejercicio3_1 {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(100.0);
        
        try {
            cuenta.retirar(150.0); // Intentará fallar
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
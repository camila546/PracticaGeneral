import java.time.LocalDate;
import java.util.Objects;

public class CuentaDebito {
    private double saldo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private double porcentajeInteres;

    //constructor
    public CuentaDebito(double saldoInicial, double porcentajeInteres, LocalDate fechaEmision, LocalDate fechaVencimiento) {
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.porcentajeInteres = porcentajeInteres;
        if (saldoInicial < 0.0) {
            this.saldo = 0.0;
        } else {
            this.saldo = saldoInicial;
        }
    }
    //getters setters
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }
    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public double getPorcentajeInteres() {
        return porcentajeInteres;
    }
    public void setPorcentajeInteres(double porcentajeInteres) {
        this.porcentajeInteres = porcentajeInteres;
    }

    private boolean validarVencimiento(){
        // Si la fecha de hoy es posterior o igual a la fecha de vencimiento
        if (LocalDate.now().isAfter(fechaVencimiento) || LocalDate.now().isEqual(fechaVencimiento)) {
            System.out.println("Ha fallado debido a que su cuenta ha vencido.");
            return false; // Bloquea la transacción
        }
        return true; // Permite la transacción
    }
    public void realizarPago(double monto){
        if (!validarVencimiento()) return;
        if (this.saldo - monto >= 0.0) {
            this.saldo -= monto;
            System.out.println("Pago de: " + monto + " exitoso.");
        } else {
            System.out.println("Rechazado. Fondos insuficientes.");
        }
    }
    public void realizarDeposito(double monto) {
        if (!validarVencimiento()) return;
        this.saldo += monto;
        System.out.println("Depósito de: " + monto + " exitoso.");
    }
    public void generarIntereses() {
        this.saldo += (this.saldo * (this.porcentajeInteres / 100.0));
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CuentaDebito other = (CuentaDebito) obj;
        return Double.compare(other.saldo, this.saldo) == 0 && Objects.equals(this.fechaVencimiento, other.fechaVencimiento);
    }
    @Override
    public String toString() {
        return "Cuenta Debito: Saldo: " + saldo + " | vencimiento: " + fechaVencimiento;
    }
}

import java.time.LocalDate;
import java.util.Objects;

public class CuentaCredito {
    private double saldo;  // la deuda
    private double limiteCredito;
    private String tipo;  // lo de casback, millas
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private double porcentajeInteres;

    //constructor
    public CuentaCredito(double limiteCredito, String tipo, LocalDate fechaEmision,
                         LocalDate fechaVencimiento, double porcentajeInteres) {
        this.saldo = 0.0; //inicia en 0
        this.limiteCredito = limiteCredito;
        this.tipo = tipo;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.porcentajeInteres = porcentajeInteres;
    }
    //getters setters
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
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
        if (this.saldo + monto <= limiteCredito) {
            this.saldo += monto;
            System.out.println("Pago de: " + monto + " aprobado. Deudad actual de: " + saldo);
        } else {
            System.out.println("Rechazado. Supera el limite disponible.");
        }
    }
    //disminuye la deuda con el banco
    public void realizarAbono(double monto) {
        if (!validarVencimiento()) return;
        if (this.saldo - monto >= 0.0) {
            this.saldo -= monto;
            System.out.println("Abono de: " + monto + " realizado. Su deuda actual es de: " + saldo);
        } else {
            this.saldo= 0.0;
            System.out.println("Abono realizado, la deuda ha sido saldada");
        }
    }
    //aumenta la deud aplicando interes
    public void generarIntereses(){
        this.saldo += (this.saldo * (this.porcentajeInteres / 100.0));
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CuentaCredito other = (CuentaCredito) obj;
        return Double.compare(other.limiteCredito, this.limiteCredito) == 0 && Objects.equals(this.tipo, other.tipo);
    }
    @Override
    public String toString() {
        return "Cuenta Crédito (" + tipo + ")| Deuda: " + saldo + " | Límite: " + limiteCredito + " | Vence: " + fechaVencimiento;
    }
}

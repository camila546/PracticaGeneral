import java.util.ArrayList;
import java.util.Objects;

public class Cliente {
    private String nombreCompleto;
    private String cedula;
    private char sexo;
    private String correoElectronico;
    private String profesion;
    private String direccion;
    private String contrasenia;

    private ArrayList<CuentaAhorro> cuentasAhorro;
    private ArrayList<CuentaDebito> cuentasDebito;
    private ArrayList<CuentaCredito> cuentasCredito;

    //constructor
    public Cliente(String nombreCompleto, String cedula, char sexo, String correoElectronico,
                   String profesion, String direccion, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.sexo = sexo;
        this.correoElectronico = correoElectronico;
        this.profesion = profesion;
        this.direccion = direccion;
        this.contrasenia = contrasenia;

        //inicializar para evitar errores
        this.cuentasAhorro = new ArrayList<>();
        this.cuentasDebito = new ArrayList<>();
        this.cuentasCredito = new ArrayList<>();
    }

    //getter y setters
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public boolean validarContrasenia(){
        if(contrasenia ==null) return false;
        String patron="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d]).{8,}$";
        return contrasenia.matches(patron);
    }

    public void agregarCuentaAhorro(CuentaAhorro cuenta) {
        this.cuentasAhorro.add(cuenta);
    }

    public void agregarCuentaDebito(CuentaDebito cuenta) {
        this.cuentasDebito.add(cuenta);
    }

    public void agregarCuentaCredito(CuentaCredito cuenta) {
        this.cuentasCredito.add(cuenta);
    }

    public ArrayList<CuentaAhorro> getCuentasAhorro() {
        return cuentasAhorro;
    }

    public ArrayList<CuentaDebito> getCuentasDebito() {
        return cuentasDebito;
    }

    public ArrayList<CuentaCredito> getCuentasCredito() {
        return cuentasCredito;
    }

    public void imprimirReporteCuentas() {
        System.out.println("Reporte de cuentas: " + nombreCompleto.toUpperCase());
        double saldoConsolidado = 0.0;

        System.out.println("Cuentas de Ahorro");
        for (CuentaAhorro ca : cuentasAhorro) {
            System.out.println(ca);
            saldoConsolidado += ca.getSaldo();
        }

        System.out.println("Cuentas de Debito");
        for (CuentaDebito cd : cuentasDebito) {
            System.out.println(cd);
            saldoConsolidado += cd.getSaldo();
        }

        System.out.println("Cuentas de Crédito (Deudas)");
        for (CuentaCredito cc : cuentasCredito) {
            System.out.println(cc);
            saldoConsolidado -= cc.getSaldo(); //represtenta la deuda
        }

        System.out.println("Saldo final consolidado: " + saldoConsolidado);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente other = (Cliente) obj;
        return Objects.equals(this.cedula, other.cedula);
    }
    @Override
    public String toString() {
        return "Cliente: " + nombreCompleto + " | Cédula: " + cedula;
    }
}

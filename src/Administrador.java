import java.util.ArrayList;
import java.util.Objects;

public class Administrador {
    private String nombreCompleto;
    private String cedula;
    private String correoElectronico;
    private String contrasenia;

    //constructor
    public Administrador(String nombreCompleto, String cedula, String correoElectronico, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.correoElectronico = correoElectronico;
        this.contrasenia = contrasenia;
    }
    //getters y setters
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

    public String getCorreoElectronico() {
        return correoElectronico;
    }
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContrasenia() {
        return contrasenia;
    }
    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    public boolean validarContrasenia(){
        if(contrasenia ==null) return false;
        String patron="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d]).{8,}$";
        return contrasenia.matches(patron);
    }
    public void mostrarClientesLista(ArrayList<Cliente> listaClientes){
        System.out.println("Clientes Registrados:");
        if(listaClientes==null || listaClientes.isEmpty()){
            System.out.println("No hay clientes registardos");
        }else{
            for(Cliente c : listaClientes){
                System.out.println("-" + c.getNombreCompleto() + " (Cedula: " + c.getCedula() + ")");
            }
        }
    }
    public void imprimirCunetas(ArrayList<Cliente>listaClientes){
        System.out.println("Reporte de cuentas: ");
        if(listaClientes == null || listaClientes.isEmpty()) {
            System.out.println("No hay clientes en el sistema");
            return;
        }
        System.out.println("Cuenta de Ahorro:");
        for(Cliente c: listaClientes){
            for(CuentaAhorro ca : c.getCuentasAhorro()){
                System.out.println("Cliente: " + c.getNombreCompleto() + " | " + ca);
            }
        }
        System.out.println("Cuenta de Debito:");
        for(Cliente c : listaClientes){
            for(CuentaDebito cd : c.getCuentasDebito()){
                System.out.println("Cliente: " + c.getNombreCompleto() + " | " + cd);
            }
        }
        System.out.println("Cuenta de Credito: ");
        for(Cliente c : listaClientes){
            for(CuentaCredito cc : c.getCuentasCredito()){
                System.out.println("Cliente: " + c.getNombreCompleto() + " | " + cc);
            }
        }
    }
    public void mostrarReporte(ArrayList<Cliente>listaClientes){
        System.out.println("Repoorte general: ");
        this.mostrarClientesLista(listaClientes);
        this.imprimirCunetas(listaClientes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Administrador other = (Administrador) obj;
        return Objects.equals(this.cedula, other.cedula);
    }
    @Override
    public String toString() {
        return "Administrador: " + nombreCompleto + " | Cédula: " + cedula + " | Correo: " + correoElectronico;
    }
}

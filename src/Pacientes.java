public class Pacientes {
    int dpi;
    String Correo;
    String nombre;
    String direccion;
    int telefono;


    Pacientes(int dpi, String Correo, String nombre, String direccion, int telefono, String rol) {
        this.dpi = dpi;
        this.Correo = Correo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    void mostrarInfo() {
        System.out.println("dpi:" + dpi );
        System.out.println("Correo:" + Correo);
        System.out.println("Nombre:" + nombre);
        System.out.println("Direccion:" + direccion);
        System.out.println("Telefono:" + telefono);
    }
}

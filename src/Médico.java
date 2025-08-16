public class Médico {

    int Id;
    String Correo;
    String nombre;
    String direccion;
    int telefono;
    String rol;

    Médico(int Id, String Correo, String nombre, String direccion, int telefono, String rol) {
        this.Id = Id;
        this.Correo = Correo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.rol = rol;
    }

    void mostrarInfo() {
        System.out.println("Id:" + Id );
        System.out.println("Correo:" + Correo);
        System.out.println("Nombre:" + nombre);
        System.out.println("Direccion:" + direccion);
        System.out.println("Telefono:" + telefono);
        System.out.println("rol:" + rol);
    }

}

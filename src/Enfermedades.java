public class Enfermedades {
    int codigo;
    String descripcion;
    String sintomas;

    Enfermedades(int codigo, String descripcion, String sintomas){
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.sintomas = sintomas;
    }

    void mostrarInfo(){
        System.out.println("Codigo: " + codigo);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Sintomas: " + sintomas);
    }
}

public class Diagnostico {
    int codigo;
    String nombreDiagnostico;
    String tipoDianostico;
    int fechaDiagnostico;

    Diagnostico(int codigo, String nombreDiagnostico,String tipoDianostico, int fechaDiagnostico){
        this.codigo = codigo;
        this.nombreDiagnostico = nombreDiagnostico;
        this.tipoDianostico = tipoDianostico;
        this.fechaDiagnostico = fechaDiagnostico;
    }

    void mostrarInfo(){
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombreDiagnostico);
        System.out.println("Tipo: " + tipoDianostico);
        System.out.println("Fecha: " + fechaDiagnostico);
    }
}

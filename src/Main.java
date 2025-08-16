//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Médico m1 = new Médico(321, "medico1", "Lucas", "Colonia San Manuel", 32128025, "Jefe de Cirugia");
        Médico m2 = new Médico(457, "medico2", "Julio", "El rastro", 54355689, "Médico General");
        Médico m3 = new Médico(457, "medico3", "Alexis", "Colonia de los Gringos", 45892456, "Residente");

        m1.mostrarInfo();
        m2.mostrarInfo();
        m3.mostrarInfo();
        }
    }
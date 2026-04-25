import java.util.ArrayList;
import java.util.List;

public class EnsambladorCarros {
    public static void main(String[] args) {
        List<Carro> carros = new ArrayList<>();

        // POLIMORFISMO: se usan referencias de interfaces para crear componentes en tiempo de corrida.
        Motor[] motoresDiesel = {new Motor5000Diesel(), new Motor6000Diesel()};
        Motor[] motoresGasolina = {new Motor5000Gasolina(), new Motor6000Gasolina()};
        RelacionesDiferenciales[] relaciones = {new Relaciones47(), new Relaciones49()};
        Suspension[] suspensiones = {new SuspensionARB25(), new SuspensionTJM35()};

        // CONSTRUCCION DINAMICA EN TIEMPO DE CORRIDA:
        // se recorren todas las combinaciones posibles.
        for (Motor motorDiesel : motoresDiesel) {
            for (RelacionesDiferenciales relacion : relaciones) {
                for (Suspension suspension : suspensiones) {
                    carros.add(new CarroDiesel(motorDiesel, relacion, suspension));
                }
            }
        }

        for (Motor motorGasolina : motoresGasolina) {
            for (RelacionesDiferenciales relacion : relaciones) {
                for (Suspension suspension : suspensiones) {
                    carros.add(new CarroGasolina(motorGasolina, relacion, suspension));
                }
            }
        }

        int contador = 1;
        System.out.println("\nTotal de carros ensamblados: " + carros.size() + "\n");

        for (Carro carro : carros) {
            // POLIMORFISMO: una referencia Carro invoca comportamiento real de CarroDiesel/CarroGasolina.
            System.out.println("=== Combinacion " + contador++ + " ===");
            carro.tipoCarroOffRoad();
            System.out.println();
        }
    }
}

public class CarroDiesel extends Carro {
    // COMPOSICION + INMUTABILIDAD: el carro se compone de piezas finales (final).
    private final Motor motor;
    private final RelacionesDiferenciales relaciones;
    private final Suspension suspension;
    private final String etiqueta;

    // INYECCION DE DEPENDENCIAS: piezas recibidas por el constructor.
    public CarroDiesel(Motor motor, RelacionesDiferenciales relaciones, Suspension suspension) {
        this(motor, relaciones, suspension, "OffRoad Diesel");
    }

    // SOBRECARGA DE METODOS (constructor): segunda firma con etiqueta personalizada.
    public CarroDiesel(Motor motor, RelacionesDiferenciales relaciones, Suspension suspension, String etiqueta) {
        this.motor = motor;
        this.relaciones = relaciones;
        this.suspension = suspension;
        this.etiqueta = etiqueta;
        System.out.println("Carro de Diesel");
    }

    @Override
    // SOBRESCRITURA: implementación concreta del método abstracto.
    public void tipoCarroOffRoad() {
        System.out.println("Tipo: " + etiqueta);
        motor.tipo();
        relaciones.tipo();
        suspension.tipo();
    }
}

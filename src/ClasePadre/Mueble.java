package ClasePadre;

public class Mueble {
    private static final double TARIFA_POR_KG = 600; // envío estándar

    protected String material;
    protected String color;
    protected double pesoKg;

    public Mueble(String material, String color, double pesoKg) {
        this.material = material;
        this.color = color;
        this.pesoKg = pesoKg;
    }

    public String getMaterial() { return material; }
    public String getColor() { return color; }
    public double getPesoKg() { return pesoKg; }

    public String getTipo() { return "MUEBLE GENÉRICO"; }

    // Envío estándar: proporcional al peso
    public double calcularCostoEnvio() {
        return pesoKg * TARIFA_POR_KG;
    }

    // Por defecto el mueble se entrega armado
    public double calcularCostoEnsamble() {
        return 0;
    }

    public boolean requiereManipulacionEspecial() {
        return false;
    }

    public double calcularCostoTotalEntrega() {
        return calcularCostoEnvio() + calcularCostoEnsamble();
    }

    public void mostrarFicha() {
        System.out.println("--- [" + getTipo() + "] ---");
        System.out.println("Material: " + material + " | Color: " + color +
                " | Peso: " + String.format("%.2f", pesoKg) + " kg");
        System.out.println("Manipulación especial: " + (requiereManipulacionEspecial() ? "Sí" : "No"));
        System.out.println("Costo de envío: $" + String.format("%.2f", calcularCostoEnvio()));
        System.out.println("Costo de ensamble: $" + String.format("%.2f", calcularCostoEnsamble()));
        System.out.println("Costo total de entrega: $" + String.format("%.2f", calcularCostoTotalEntrega()));
    }
}
package ClasesHija;

import ClasePadre.Mueble;

public class EscritorioModular extends Mueble {
    private static final double SUPERFICIE_VOLUMINOSA_M2 = 1.0; // desde acá se considera voluminoso
    private static final double RECARGO_POR_M2 = 2500;
    private static final double ENSAMBLE_BASE = 15000;
    private static final double ENSAMBLE_POR_CAJONERA = 6000;

    private int largoCm;
    private int anchoCm;
    private int cantidadCajoneras;

    public EscritorioModular(String material, String color, double pesoKg,
                             int largoCm, int anchoCm, int cantidadCajoneras) {
        super(material, color, pesoKg);
        this.largoCm = largoCm;
        this.anchoCm = anchoCm;
        this.cantidadCajoneras = cantidadCajoneras;
    }

    public int getCantidadCajoneras() { return cantidadCajoneras; }

    public double getSuperficieM2() {
        return (largoCm / 100.0) * (anchoCm / 100.0);
    }

    @Override
    public String getTipo() { return "ESCRITORIO MODULAR"; }

    @Override
    public boolean requiereManipulacionEspecial() {
        return getSuperficieM2() > SUPERFICIE_VOLUMINOSA_M2;
    }

    // Si es voluminoso, se suma un flete por superficie
    @Override
    public double calcularCostoEnvio() {
        double envioBase = super.calcularCostoEnvio();
        if (requiereManipulacionEspecial()) {
            return envioBase + getSuperficieM2() * RECARGO_POR_M2;
        }
        return envioBase;
    }

    @Override
    public double calcularCostoEnsamble() {
        return ENSAMBLE_BASE + cantidadCajoneras * ENSAMBLE_POR_CAJONERA;
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Superficie: " + largoCm + " x " + anchoCm + " cm (" +
                String.format("%.2f", getSuperficieM2()) + " m²) | Cajoneras: " + cantidadCajoneras);
    }
}
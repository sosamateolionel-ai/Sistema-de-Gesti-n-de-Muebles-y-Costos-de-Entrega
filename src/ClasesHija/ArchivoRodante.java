package ClasesHija;

import ClasePadre.Mueble;

public class ArchivoRodante extends Mueble {
    private static final double PESO_LIMITE_KG = 50;     // desde acá se necesita carro de transporte
    private static final double RECARGO_PESADO = 0.25;   // 25%
    private static final double ENSAMBLE_BASE = 4000;
    private static final double ENSAMBLE_POR_GAVETA = 1500;

    private int cantidadGavetas;
    private String sistemaSeguridad; // "Cerradura electrónica", "Cerradura de llave" o "Ninguno"

    public ArchivoRodante(String material, String color, double pesoKg,
                          int cantidadGavetas, String sistemaSeguridad) {
        super(material, color, pesoKg);
        this.cantidadGavetas = cantidadGavetas;
        this.sistemaSeguridad = sistemaSeguridad;
    }

    public int getCantidadGavetas() { return cantidadGavetas; }
    public String getSistemaSeguridad() { return sistemaSeguridad; }

    private double getCostoInstalacionSeguridad() {
        switch (sistemaSeguridad) {
            case "Cerradura electrónica": return 7000;
            case "Cerradura de llave":    return 2000;
            default:                      return 0;
        }
    }

    @Override
    public String getTipo() { return "ARCHIVO RODANTE"; }

    @Override
    public boolean requiereManipulacionEspecial() {
        return pesoKg > PESO_LIMITE_KG;
    }

    @Override
    public double calcularCostoEnvio() {
        double envioBase = super.calcularCostoEnvio();
        return requiereManipulacionEspecial() ? envioBase * (1 + RECARGO_PESADO) : envioBase;
    }

    @Override
    public double calcularCostoEnsamble() {
        return ENSAMBLE_BASE + cantidadGavetas * ENSAMBLE_POR_GAVETA + getCostoInstalacionSeguridad();
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Gavetas: " + cantidadGavetas + " | Seguridad: " + sistemaSeguridad);
    }
}
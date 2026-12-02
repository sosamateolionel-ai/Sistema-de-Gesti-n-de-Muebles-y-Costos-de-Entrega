package ClasesHija;

import ClasePadre.Mueble;

public class SillaErgonomica extends Mueble {
    private static final double RECARGO_EMBALAJE = 0.15; // 15% por embalaje de mecanismos
    private static final double ENSAMBLE_BASE = 8000;
    private static final double ENSAMBLE_LUMBAR = 2500;

    private int ajusteAlturaCm;    // rango de ajuste de altura
    private boolean soporteLumbar;

    public SillaErgonomica(String material, String color, double pesoKg,
                           int ajusteAlturaCm, boolean soporteLumbar) {
        super(material, color, pesoKg);
        this.ajusteAlturaCm = ajusteAlturaCm;
        this.soporteLumbar = soporteLumbar;
    }

    public int getAjusteAlturaCm() { return ajusteAlturaCm; }
    public boolean tieneSoporteLumbar() { return soporteLumbar; }

    @Override
    public String getTipo() { return "SILLA ERGONÓMICA"; }

    // Los mecanismos de ajuste exigen embalaje reforzado
    @Override
    public boolean requiereManipulacionEspecial() {
        return true;
    }

    @Override
    public double calcularCostoEnvio() {
        return super.calcularCostoEnvio() * (1 + RECARGO_EMBALAJE);
    }

    // Llega desarmada; el soporte lumbar suma trabajo de montaje
    @Override
    public double calcularCostoEnsamble() {
        return ENSAMBLE_BASE + (soporteLumbar ? ENSAMBLE_LUMBAR : 0);
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Ajuste de altura: " + ajusteAlturaCm + " cm | Soporte lumbar: " +
                (soporteLumbar ? "Sí" : "No"));
    }
}
import ClasePadre.Mueble;
import ClasesHija.ArchivoRodante;
import ClasesHija.EscritorioModular;
import ClasesHija.SillaErgonomica;

void main() {

    Mueble[] catalogo = {
            new Mueble("Madera", "Natural", 10),
            new SillaErgonomica("Plástico y malla", "Negro", 14, 12, true),
            new EscritorioModular("Melamina", "Blanco", 38, 160, 80, 2),
            new EscritorioModular("Pino", "Natural", 22, 100, 50, 1),
            new ArchivoRodante("Metal", "Gris", 62, 4, "Cerradura electrónica")
    };

    System.out.println("=== CATÁLOGO DE MOBILIARIO ===\n");
    double pesoTotal = 0;
    double costoTotal = 0;
    for (Mueble m : catalogo) {
        m.mostrarFicha();
        System.out.println();
        pesoTotal += m.getPesoKg();
        costoTotal += m.calcularCostoTotalEntrega();
    }

    System.out.println("------------------------------------");
    System.out.println("Total de muebles: " + catalogo.length);
    System.out.printf("Peso total: %.2f kg%n", pesoTotal);
    System.out.printf("Costo total de entrega: $%.2f%n", costoTotal);

}

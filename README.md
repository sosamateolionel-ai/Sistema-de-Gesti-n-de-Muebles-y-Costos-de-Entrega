# Sistema de Gestión de Muebles y Costos de Entrega

## Descripción

Este proyecto consiste en un sistema de gestión de mobiliario desarrollado en Java. Permite administrar diferentes tipos de muebles, calcular sus costos de envío y ensamble, determinar si requieren manipulación especial y generar un resumen general del catálogo.

El programa utiliza herencia y polimorfismo para establecer reglas de entrega específicas según las características de cada mueble.

## Funcionamiento del programa

El sistema contempla cuatro tipos de muebles:

- **Mueble genérico:** utiliza una tarifa de envío estándar según su peso y no tiene costo adicional de ensamble.
- **Silla ergonómica:** requiere embalaje especial, tiene un recargo del 15% en el envío y un costo de ensamble que depende de si posee soporte lumbar.
- **Escritorio modular:** calcula su superficie y aplica un recargo de envío cuando supera 1 m². Su ensamble depende de la cantidad de cajoneras.
- **Archivo rodante:** aplica un recargo del 25% en el envío cuando supera los 50 kg. Su ensamble depende de la cantidad de gavetas y del sistema de seguridad instalado.

### Flujo de ejecución

1. Se crea un catálogo con cinco muebles de diferentes características.
2. Se almacenan los objetos en un arreglo de tipo `Mueble`.
3. Se recorre el catálogo mediante un ciclo `for`.
4. Se muestra la ficha de cada mueble.
5. Se calcula el costo de envío y ensamble de cada producto.
6. Se acumulan el peso y el costo total de entrega.
7. Se muestra un resumen general del catálogo.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `Mueble` | Define los atributos y comportamientos generales de los muebles. |
| `SillaErgonomica` | Calcula recargos de embalaje y costos de ensamble de sillas. |
| `EscritorioModular` | Calcula la superficie, los recargos por volumen y el ensamble. |
| `ArchivoRodante` | Gestiona recargos por peso y costos de instalación de seguridad. |
| `Main` | Crea el catálogo, muestra las fichas y calcula los totales. |

## Reglas de cálculo

### Mueble genérico
- Envío: $600 por kilogramo.
- Ensamble: $0.

### Silla ergonómica
- Envío: tarifa estándar más un recargo del 15%.
- Ensamble base: $8.000.
- Adicional por soporte lumbar: $2.500.

### Escritorio modular
- Se calcula la superficie en metros cuadrados.
- Si supera 1 m², se agrega un recargo de $2.500 por m².
- Ensamble base: $15.000.
- Adicional por cajonera: $6.000.

### Archivo rodante
- Si pesa más de 50 kg, se aplica un recargo del 25% al envío.
- Ensamble base: $4.000.
- Adicional por gaveta: $1.500.
- Instalación de cerradura electrónica: $7.000.
- Instalación de cerradura de llave: $2.000.
- Sin sistema de seguridad: $0.

## Datos de prueba

| Mueble | Material | Peso | Características |
|---|---|---:|---|
| Mueble genérico | Madera | 10 kg | Color natural |
| Silla ergonómica | Plástico y malla | 14 kg | Negra, 12 cm de ajuste, soporte lumbar |
| Escritorio modular | Melamina | 38 kg | Blanco, 160 x 80 cm, 2 cajoneras |
| Escritorio modular | Pino | 22 kg | Natural, 100 x 50 cm, 1 cajonera |
| Archivo rodante | Metal | 62 kg | Gris, 4 gavetas, cerradura electrónica |

## Resultados esperados

| Mueble | Envío | Ensamble | Total |
|---|---:|---:|---:|
| Mueble genérico | $6.000,00 | $0,00 | $6.000,00 |
| Silla ergonómica | $9.660,00 | $10.500,00 | $20.160,00 |
| Escritorio de melamina | $25.320,00 | $27.000,00 | $52.320,00 |
| Escritorio de pino | $13.200,00 | $21.000,00 | $34.200,00 |
| Archivo rodante | $46.500,00 | $17.000,00 | $63.500,00 |

<text weight="semibold">Resumen general</text>

- Total de muebles: 5.
- Peso total: 146 kg.
- Costo total de entrega: $176.180,00.

## Conceptos de programación aplicados

- **Herencia:** las clases `SillaErgonomica`, `EscritorioModular` y `ArchivoRodante` heredan de `Mueble`.
- **Encapsulamiento:** se utilizan atributos privados y protegidos, junto con métodos de acceso.
- **Polimorfismo:** los diferentes muebles se almacenan en un arreglo del tipo `Mueble`.
- **Sobrescritura (`@Override`):** las subclases redefinen métodos como `getTipo()`, `calcularCostoEnvio()`, `calcularCostoEnsamble()` y `mostrarFicha()`.
- **Reutilización de código:** se utiliza `super` para aprovechar los métodos de la clase padre.
- **Métodos condicionales:** permiten aplicar recargos según el peso, la superficie y las características del mobiliario.
- **Constantes (`static final`):** establecen tarifas y porcentajes fijos.
- **Arreglos:** almacenan los muebles del catálogo.
- **Ciclos:** permiten recorrer los objetos y acumular los valores generales.
- **Métodos auxiliares:** permiten organizar los cálculos específicos de cada tipo de mueble.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Programación orientada a objetos.
- Arreglos y estructuras de control.

## Ejecución

<img width="520" height="718" alt="image" src="https://github.com/user-attachments/assets/2a385945-3589-4f0d-8c0a-1345ae3f2ba5" />
<img width="393" height="323" alt="image" src="https://github.com/user-attachments/assets/96973a94-2821-497e-9e84-53894839bc18" />

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema que utiliza herencia y polimorfismo para representar diferentes tipos de mobiliario, calculando sus costos de envío, ensamble y manipulación según sus características particulares.

## Estructura del proyecto

```text
SistemaGestionMuebles/
├── src/
│   ├── Mueble.java
│   ├── SillaErgonomica.java
│   ├── EscritorioModular.java
│   ├── ArchivoRodante.java
│   └── Main.java
└── README.md
```

## Capturas de pantalla

Agregar capturas de pantalla de la ejecución del programa en IntelliJ IDEA, mostrando:

- Las fichas de los diferentes muebles.
- Los costos de envío y ensamble.
- La identificación de muebles que requieren manipulación especial.
- El resumen final con el peso y el costo total de entrega.

**Nombre sugerido para el repositorio:** `sistema-gestion-muebles`

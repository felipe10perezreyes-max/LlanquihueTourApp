# LlanquihueTourApp - Semana 6

## Objetivo de la semana
Implementar una jerarquía de clases con herencia simple en Java para modelar distintos servicios turísticos de la agencia Llanquihue Tour, aplicando atributos heredados, uso de `super(...)`, sobrescritura del método `toString()` y organización lógica del proyecto.

## Clases creadas
- `ServicioTuristico`: Superclase con los atributos comunes `nombre` y `duracionHoras`.
- `RutaGastronomica`: Subclase de `ServicioTuristico` con el atributo `numeroDeParadas`.
- `PaseoLacustre`: Subclase de `ServicioTuristico` con el atributo `tipoEmbarcacion`.
- `ExcursionCultural`: Subclase de `ServicioTuristico` con el atributo `lugarHistorico`.
- `GestorServicios`: Crea instancias de prueba de cada subclase.
- `Main`: Ejecuta el programa y muestra los servicios por consola mediante `toString()`.

## Instrucciones para ejecutar `Main`
1. Abre el proyecto **LlanquihueTourApp** en Apache NetBeans.
2. Asegúrate de que la clase principal de ejecución sea `com.actividad.llanquihuetourapp.Main`.
3. Ejecuta el proyecto (**Run** o `F6`) para ver los servicios en la consola.

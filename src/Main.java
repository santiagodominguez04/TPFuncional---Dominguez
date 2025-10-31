import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        // --- Caso Práctico 1: Alumno ---
        System.out.println("--- Caso Práctico 1: Alumnos ---");
        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Ana", 8.5, "Java"),
                new Alumno("Luis", 6.2, "Python"),
                new Alumno("Marta", 9.0, "Java"),
                new Alumno("Carlos", 5.8, "C++"),
                new Alumno("Sofia", 7.9, "Python"),
                new Alumno("Pedro", 9.5, "Java")
        );

        // 1. Nombres de alumnos aprobados en mayúsculas y ordenados
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1. Alumnos aprobados: " + aprobados);

        // 2. Promedio notas
        double promedioGeneral = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("2. Promedio general de notas: " + String.format("%.2f", promedioGeneral));

        // 3. Agrupar alumnos por curso.
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("3. Alumnos agrupados por curso: " + alumnosPorCurso);

        // 4. Obtener los 3 mejores promedios
        List<Double> mejoresNotas = alumnos.stream()
                .map(Alumno::getNota)
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("4. Las 3 mejores notas son: " + mejoresNotas);


        // --- Caso Práctico 2: Producto ---
        System.out.println("\n--- Caso Práctico 2: Productos ---");
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop", "Electrónica", 1200.0, 10),
                new Producto("Mouse", "Electrónica", 25.0, 150),
                new Producto("Teclado", "Electrónica", 75.0, 80),
                new Producto("Silla", "Hogar", 150.0, 30),
                new Producto("Mesa", "Hogar", 350.0, 15)
        );

        // 1. Productos con precio > 100 ordenados por precio descendente.
        List<Producto> productosCaros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparing(Producto::getPrecio).reversed())
                .collect(Collectors.toList());
        System.out.println("1. Productos con precio mayor a 100: " + productosCaros);

        // 2. Agrupar productos por categoría y calcular el stock total.
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        System.out.println("2. Stock total por categoría: " + stockPorCategoria);

        // 3. String con "nombre;precio".
        String productosString = productos.stream()
                .map(p -> p.getNombre() + ":" + p.getPrecio())
                .collect(Collectors.joining("; "));
        System.out.println("3. String de productos: " + productosString);

        // 4. Calcular el precio promedio general y por categoría.
        double promedioPrecioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
        System.out.println("4a. Precio promedio general: " + String.format("%.2f", promedioPrecioGeneral));

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("4b. Precio promedio por categoría: " + promedioPorCategoria);


        // --- Caso Práctico 3: Libro ---
        System.out.println("\n--- Caso Práctico 3: Libros ---");
        List<Libro> libros = Arrays.asList(
                new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1200, 25.50),
                new Libro("Cien Años de Soledad", "Gabriel García Márquez", 450, 18.00),
                new Libro("El Código Da Vinci", "Dan Brown", 500, 20.00),
                new Libro("La Sombra del Viento", "Carlos Ruiz Zafón", 550, 22.75),
                new Libro("Ficciones", "Jorge Luis Borges", 250, 15.00)
        );

        // 1. Títulos de libros con más de 300 páginas, ordenados alfabéticamente.
        List<String> titulosLargos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1. Títulos de libros con más de 300 páginas: " + titulosLargos);

        // 2. Promedio de páginas.
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);
        System.out.println("2. Promedio de páginas: " + String.format("%.2f", promedioPaginas));

        // 3. Agrupar libros por autor y contar cuántos tiene cada uno.
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println("3. Cantidad de libros por autor: " + librosPorAutor);

        // 4. Obtener el libro más caro.
        Optional<Libro> libroMasCaro = libros.stream()
                .max(Comparator.comparing(Libro::getPrecio));
        libroMasCaro.ifPresent(libro -> System.out.println("4. El libro más caro es: " + libro));


        // --- Caso Práctico 4: Empleado ---
        System.out.println("\n--- Caso Práctico 4: Empleados ---");
        List<Empleado> empleados = Arrays.asList(
                new Empleado("Juan", "Ventas", 2500.0, 35),
                new Empleado("Maria", "IT", 3200.0, 28),
                new Empleado("Pedro", "Ventas", 1800.0, 42),
                new Empleado("Ana", "IT", 3500.0, 31),
                new Empleado("Laura", "RRHH", 2100.0, 25)
        );

        // 1. Empleados con salario > 2000, ordenados por salario descendente.
        List<Empleado> empleadosMejorPagados = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .collect(Collectors.toList());
        System.out.println("1. Empleados con salario mayor a 2000: " + empleadosMejorPagados);

        // 2. Calcular el salario promedio general.
        double salarioPromedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);
        System.out.println("2. Salario promedio general: " + String.format("%.2f", salarioPromedio));

        // 3. Agrupar empleados por departamento y sumar salarios.
        Map<String, Double> salariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        System.out.println("3. Suma de salarios por departamento: " + salariosPorDepto);

        // 4. Nombres de los 2 empleados más jóvenes.
        List<String> empleadosMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
        System.out.println("4. Los 2 empleados más jóvenes son: " + empleadosMasJovenes);
    }
}
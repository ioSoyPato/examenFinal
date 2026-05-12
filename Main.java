import java.time.LocalDate;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args){
        // pruebas
        LinkedList<String> prueba = new LinkedList<>();
        prueba.addFirst("Sandia");
        prueba.addFirst("Melon");
        System.out.println(prueba);


        // Problema 1:
        List<LocalDate> registrationDates = List.of(
                LocalDate.of(2026,5,20),
                LocalDate.of(2026,5,18),
                LocalDate.of(2026,5,20),
                LocalDate.of(2026,4,30),
                LocalDate.of(2026,5,18),
                LocalDate.of(2026,6,1)
        );

        List<LocalDate> Sorted = registrationDates.stream().sorted().toList();
        Set<LocalDate> uniqueSorted = new HashSet<>(Set.of(Sorted.getFirst()));

        for (int i=0; i< Sorted.size(); i++){
            uniqueSorted.add(Sorted.get(i));
        }

        System.out.println(uniqueSorted);

        // Problema 2:

        List<Double> precios = List.of(100.0, 200.0, 50.0);
        Set<Double> preciosFinal = new HashSet<>();

        for (Double precio : precios) {
            preciosFinal.add(precio * 0.16 + precio);
        }

        System.out.println(preciosFinal.stream().sorted().toList());

        // Problema 3:




        // Problema 4:
        List<String> palabras = Arrays.asList("perro","sol","gato","nube","luz","playa","perro");
        Set<String> palabras5 = new HashSet<>();

        for (String palabra : palabras) {
            if (palabra.length() >= 5) {
                palabras5.add(palabra);
            } else{
                continue;
            }
        }

        System.out.println(palabras5.stream().sorted().toList());
    }

    // Problema 5 en mi otra clase :)

}

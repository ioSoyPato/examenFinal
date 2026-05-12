import java.util.HashMap;

public class DerryMap {
    static void main(String[] args) {
        HashMap<String, Incident> derryMap = new HashMap<>();

        derryMap.put("The Black Spot",new Incident(1930, "Incendio del Club", 90));
        derryMap.put("Kitchener Ironworks", new Incident(1906, "Explosión de la fundición", 95));
        derryMap.put("The Barrens", new Incident(1958, "Persecución en el río", 40));
        derryMap.put("Neibolt Street", new Incident(1989, "Encuentro con el Payaso", 85));
        derryMap.put("Canal", new Incident(1957, "Desaparición de niño", 60));


        Incident found = derryMap.get("The Black Spot");
        System.out.println("Reporte encontrado: " + found.toString());

        if (derryMap.containsKey("Biblioteca Pública")){
            System.out.println("Existe un registro en esa ubicación.");
        } else {
            System.out.println("No hay registros en esa ubicación.");
        }
    }
}

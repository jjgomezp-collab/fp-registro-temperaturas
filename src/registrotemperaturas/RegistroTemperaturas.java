package registrotemperaturas;

public class RegistroTemperaturas {
    public static void main(String[] args) {
        // Lista de ciudades
        String[] ciudades = {"Quito", "Guayaquil"};
        
        // Lista de días (7)
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        
        // Cantidad de semanas
        int semanas = 2;
        
        // Matriz 3D: [ciudad][día][semana]
        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];
        
        // Llenar la matriz con valores simulados (ejemplo)
        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < semanas; s++) {
                for (int d = 0; d < dias.length; d++) {
                    // Generar temperatura aleatoria entre 15 y 35
                    temperaturas[c][d][s] = 15 + Math.random() * 20;
                }
            }
        }
        
        // Mostrar promedios por ciudad y semana
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("\nCiudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("Semana %d → Promedio: %.2f °C%n", (s + 1), promedio);
            }
        }
    }
}

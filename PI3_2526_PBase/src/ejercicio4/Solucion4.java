package ejercicio4;

import java.util.List;
import java.util.stream.Collectors;

import us.lsi.common.List2;

public class Solucion4 {

    public static Solucion4 create(List<Integer> ls) {
        return new Solucion4(ls);
    }

    private String camino, txt;
    private Double totalTime, totalEffort;
    private Double avgTime, avgEffort, monCons;

    private Solucion4(List<Integer> ls) {
    	txt = "";
    	
    	// El profesor cierra el ciclo añadiendo el inicio al final (Efecto Pac-Man automático)
        List<Integer> aux = List2.addLast(ls, ls.getFirst());
        
    	camino = aux.stream().map(i -> Datos4.getVertex(i)+"")
        	.collect(Collectors.joining(" ->\n\t", "Recorrido:\n\t", ""));
        	
        // 1. CURAMOS AL BECARIO: Inicializamos a 0.0 (¡Adiós NullPointerException!)
        totalTime = 0.0; 
        totalEffort = 0.0; 
        monCons = 0.0; 
        
        // 2. EL BECARIO HACE LAS SUMAS DE LA RUTA GANADORA
        // Recorremos la lista original (tamaño N), pero miramos en 'aux' (tamaño N+1)
        for (int i = 0; i < ls.size(); i++) {
        	int origen = aux.get(i);
        	int destino = aux.get(i+1); // Seguro porque aux tiene 1 elemento más
        	
        	totalTime += Datos4.tiempo(origen, destino);
        	totalEffort += Datos4.esfuerzo(origen, destino);
        	
        	// Contamos intersecciones consecutivas con monumento [1, 2]
        	if (Datos4.sonMonumentos(origen, destino)) {
        		monCons++;
        	}
        }
        
        // 3. Calculamos las medias AHORA, cuando ya tenemos los totales reales
        avgTime = totalTime / Datos4.N;
        avgEffort = totalEffort / Datos4.N;
     }

	@Override
    public String toString() {
    	String s1 = String.format("\nTiempos (total/medio/maximo): %.1f / %.1f / %.1f", totalTime, avgTime, Datos4.maxTime);
    	String s2 = String.format("\nEsfuerzos (total/medio): %.1f / %.1f", totalEffort, avgEffort);
    	String s3 = String.format("\nNº de lugares con monumento consecutivos a otro con monumento: %d", monCons.intValue());
        return txt+camino+s1+s2+s3;
    }
}



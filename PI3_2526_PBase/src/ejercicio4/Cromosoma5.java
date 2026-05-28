package ejercicio4;

import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.PermutationData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;


public class Cromosoma5 implements PermutationData<Solucion4> {
	public Cromosoma5(String file) {
		Datos4.iniDatos(file);
	}

	@Override
	public ChromosomeType type() {
		return ChromosomeType.Permutation;
	}
	
	@Override
	public Integer size() {
		return Datos4.N;
	}
	
	@Override
	public Double fitnessFunction(List<Integer> ls) {
		double goal = 0.0, duracionCromosoma = 0.0, error1 = 0, error2 = 0, monumentosConsecutivos = 0, rko = 0; 
		
		int n = size();
		
		for (int i = 0; i < n; i++) {
			int origen = ls.get(i);
			int destino = ls.get((i+1)%n);
			
			Double esfuerzoEdge = Datos4.esfuerzo(origen, destino);
			
			// EL INSPECTOR: ¿Es radiactiva? (Calle falsa)
			if (esfuerzoEdge >= 1000. || Datos4.tiempo(origen, destino)>= 1000.) {
				rko++; 
			} else {
				// ZONA SEGURA (SA): Solo si la calle es 100% real, sumamos tiempo y esfuerzo
				goal += esfuerzoEdge;
				duracionCromosoma += Datos4.tiempo(origen, destino);
				
				// R2: Monumentos
				if (Datos4.sonMonumentos(origen, destino)) {
					monumentosConsecutivos++;
				}
			}
		}
		
		// Las distancias dle(x) elevan el exceso al cuadrado internamente [1]
		error1 = AuxiliaryAg.distanceToLeZero(duracionCromosoma - Datos4.maxTime);
		error2 = AuxiliaryAg.distanceToGeZero(monumentosConsecutivos - 1.0);
		
		// Fitness: - SA - K*Errores - K*RKO [2]
		return -goal - 10000.0 * (error1 + error2) - 1000000000.0 * rko;
	}
	
	@Override
	public Solucion4 solution(List<Integer> value) {
		return Solucion4.create(value);
	}

}

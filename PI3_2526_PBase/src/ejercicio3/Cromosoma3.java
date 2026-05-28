package ejercicio3;

import java.util.List;
import java.util.Map;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.RangeIntegerData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma3 implements RangeIntegerData<Solucion3> {

	public Cromosoma3(String linea) {
		Datos3.iniDatos(linea);
	}

	@Override
	public Integer size() {
		return Datos3.getNumElementos(); // Tantos dados como elementos
	}	
	
	@Override
	public Integer min(Integer i) {
		return 1; // Contenedor 1 ignoramos el 0
	}
	
	@Override
	public Integer max(Integer i) {
		return Datos3.getNumContenedores() + 1;
	}

	@Override
	public Double fitnessFunction(List<Integer> ls) {
		double goal=0.0, error1=0.0, error2=0.0, k=1000.0;
		
		Integer numElementos = Datos3.getNumElementos();
		Integer numContenedores = Datos3.getNumContenedores();
		
		int[] tamañoTotalElementos = new int[numContenedores];
		
		for(int elemento = 0; elemento<numElementos; elemento++) {
			
			if(ls.get(elemento)<numContenedores) {
				
				//R1
			
				if(Datos3.getNoPuedeUbicarse(elemento, ls.get(elemento))) {
					error1+=1;
				}
				
				tamañoTotalElementos[ls.get(elemento)] += Datos3.getTamElemento(elemento);
				
			}
			
			if(ls.get(elemento) < Datos3.getNumContenedores()) {
				goal += 1;
			}
		}
		
		for(int tamaño=0; tamaño<numContenedores; tamaño++) {
			
			error2 += AuxiliaryAg.distanceToLeZero((double) (tamañoTotalElementos[tamaño] - Datos3.getTamContenedor(tamaño)));
		}
		
		return goal -k*error2 - k*k*error1;
	}
	
	@Override
	public Solucion3 solution(List<Integer> ls) {
		return Solucion3.create(ls);
	}	

	@Override
	public ChromosomeType type() {
		return ChromosomeType.RangeInteger;
	}
	
	

}
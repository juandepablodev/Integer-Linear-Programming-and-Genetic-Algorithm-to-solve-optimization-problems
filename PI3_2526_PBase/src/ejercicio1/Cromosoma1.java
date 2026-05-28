package ejercicio1;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.BinaryData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma1 implements BinaryData<Solucion1> {
	public Cromosoma1(String file) {
		Datos1.iniDatos(file);
	}

	@Override
	public ChromosomeType type() {
		// TODO Cromosoma de tipo binario
		return ChromosomeType.Binary;
	}
	
	@Override
	public Integer size() {
		// TODO Tantos genes como candidatos
		return Datos1.getNumCandidatos();
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		// TODO Implementar segun el modelo
		Double goal=0.0, error1=0.0, error2=0.0, error3=0.0, sumSueldos=0.0, k=10000.0;
		
		Integer candidatos = Datos1.getNumCandidatos();
		Integer cualidades = Datos1.getNumCualidades();
		
		Set<Integer> cualidadesCromosoma = new HashSet<>();
		
		for(int i=0;i<candidatos;i++) {
			if(value.get(i) == 1) {
				
				//Función objetivo
				
				goal += Datos1.getValoracion(i);
				
				//R1
				
				for(int j=i+1;j<candidatos;j++){
					if(value.get(j) == 1) {
						if (Datos1.getSonIncompatibles(i, j)) {
							error1++;
						}
					}
				}
				
				//R2
				
				sumSueldos += Datos1.getSueldoMin(i);
				
				//R3
				
				for(int l=0;l<cualidades;l++) {
					if(Datos1.getTieneCualidad(i, l)) {
						cualidadesCromosoma.add(l);
					}
				}
				
				
			}
		}
		
		//R2
		error2 = AuxiliaryAg.distanceToLeZero(sumSueldos-Datos1.getPresupuestoMax());
		
		//R3
		error3 = AuxiliaryAg.distanceToGeZero((double) cualidadesCromosoma.size()-cualidades);
		
		//Solución
		return +goal - k*(error3+error2) - k*k*error1;
	}

	@Override
	public Solucion1 solution(List<Integer> value) {
		return Solucion1.create(value);
	}

}
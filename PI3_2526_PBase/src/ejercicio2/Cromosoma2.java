package ejercicio2;
import java.util.List;

import us.lsi.ag.AuxiliaryAg;
import us.lsi.ag.RangeIntegerData;
import us.lsi.ag.agchromosomes.Chromosomes.ChromosomeType;

public class Cromosoma2 implements RangeIntegerData<Solucion2>{

	public Cromosoma2(String linea) {
		Datos2.iniDatos(linea);
	}
	
	@Override
	public Integer max(Integer i) {
		return Datos2.getUnidsSemanaProd(i)+1;
	}

	@Override
	public Integer min(Integer i) {
		return 0;
	}

	@Override
	public Integer size() {
		return Datos2.getNumProductos();
	}

	@Override
	public Double fitnessFunction(List<Integer> value) {
		Double goal=0.0,error1=0.0,error2=0.0,K=10000.0;
		
		Integer numProductos = Datos2.getNumProductos();
		Integer numComponentes = Datos2.getNumComponentes();
		Double sumTiempoP = 0.0;
		Double sumTiempoE = 0.0;
		
			
		for(int producto=0; producto<numProductos; producto++) {
			if(value.get(producto) != 0) {
				
				//Función objetivo
				goal += Datos2.getPrecioProd(producto) * value.get(producto);
				
				//R1 y R2
				for(int componente=0;componente<numComponentes;componente++) {
					sumTiempoP += Datos2.getTiempoProduccCompProd(producto, componente)*value.get(producto);
					sumTiempoE += Datos2.getTiempoElabCompProd(producto, componente)*value.get(producto);
				}
			}
		}
		
		error1 += AuxiliaryAg.distanceToLeZero(sumTiempoP - Datos2.getTiempoProdTotal());
		error2 += AuxiliaryAg.distanceToLeZero(sumTiempoE - Datos2.getTiempoElabTotal());
		
		return goal -K*(error1+error2);
	}

	@Override
	public Solucion2 solution(List<Integer> value) {
		return Solucion2.create(value);
	}

	@Override
	public ChromosomeType type() {
		return ChromosomeType.RangeInteger;
	}

	
}

package tests.ag;

import java.util.List;

import ejercicio4.Cromosoma5;

import us.lsi.ag.agchromosomes.AlgoritmoAG;
import us.lsi.ag.agstopping.StoppingConditionFactory;

public class TestsE4 {

	public static void main(String[] args) {
		AlgoritmoAG.POPULATION_SIZE = 5000;  
		StoppingConditionFactory.NUM_GENERATIONS = 500; 
		
		List.of(1,2,3).forEach(i -> { // indique los tests a realizar
			var cr = new Cromosoma5("datos_entrada/ejercicio4/DatosEntrada"+i+".txt");
			var ag = AlgoritmoAG.of(cr);
			ag.ejecuta();
			
			System.out.println("================================");
			System.out.println(ag.bestSolution());
			System.out.println("================================");
		});
	}	
}
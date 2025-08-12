package Controller;

public class RecursividadeController {

	public RecursividadeController() {
		super();
	}
	
	// Somar n primeiros números naturais
	// A função deve retornar 0 para números negativos
	
	 public int somaNaturais (int numero) {
	  
		 // Ponto de parada: quando o número recebido for = 0
	  if(numero == 0 ) {
	  
	  return 0;
	  
	  } else {
		  
		  return  numero +  somaNaturais(numero - 1);
		  
		  // O retorno é dado com o ultimo valor natural, somando com os anteriores até chegar no número inserido no inicio
	  }
	  
	}
	
}

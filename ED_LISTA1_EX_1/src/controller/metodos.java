package controller;

public class metodos {
	
	public metodos () {
		super();
	}
	
	   public int soma(int n) {

	        // CONDIÇÃO DE PARADA:
	        // Se n for menor ou igual a 0, retorna 0.
	        if (n <= 0) {
	            return 0;
	        }

	        // S(n) = n + S(n - 1)
	        return n + soma(n - 1);
	    }
	}



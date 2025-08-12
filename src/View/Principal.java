package View;

import Controller.RecursividadeController;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	 RecursividadeController rc = new RecursividadeController();
	 
	 int somaNaturais = rc.somaNaturais(5);
		
	System.out.println(somaNaturais);
		
	}

}

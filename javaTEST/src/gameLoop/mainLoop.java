package gameLoop;

import javaTEST.Living;
import javaTEST.Warrior;
import javaTEST.Wimp;
import javaTEST.Human;

public class mainLoop {

	public static void main(String[] args) {
		Living player1 = new Wimp("Winston");
		Living player2 = new Warrior("Will");
		System.out.println("Player 1: " + player1.getName() + " Player 2: " + player2.getName());
		while ((player1.getHP() > 0)&&(player2.getHP()> 0)) {
			System.out.println(player1.getName()+" attacks!");
			if(player1.attack(player2)) {
				System.out.println("Hits!");
			}else {
				System.out.println("Fails...");
			}
			System.out.println(player2.getName()+" attacks!");
			if(player2.attack(player1)) {
				System.out.println("Hits!");
			}else {
				System.out.println("Fails...");
			}
			System.out.println(player1.getName()+" HP: "+player1.getHP() + " "+
			player2.getName()+ " HP: "+ player2.getHP());
		}
		System.out.println("The battle's over!");
		if ((player1.getHP()<= 0)&&(player2.getHP()<= 0)) {
			System.out.println("It's a draw!");
		}else if (player1.getHP()<= 0) {
			System.out.println("Player 2 wins!");
		}else if (player2.getHP()<= 0) {
			System.out.println("Player 1 wins!");
		}else {
			System.out.println("It's always good practice to expect the unexpected...");
		}
	}

}

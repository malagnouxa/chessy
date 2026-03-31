import game.chess.Echiquier;
import java.util.Scanner;
import game.Position;
import game.InvalidMoveException;

public class Programme {
    public static void main(String[] args) {
        Echiquier monPlateau = new Echiquier();
        monPlateau.conditionsInitiales();

        boolean tourNoir = false; // permet de gérer le tour
        Scanner scanner = new Scanner(System.in); // scanner pour lire les input du joeur

        while(true) {
          System.out.println(monPlateau.toString()); // on affiche le plateau
          if (tourNoir) {                              // on vérifie à qui c'est le tour
            System.out.println("C'est au tour des noirs"); 
          }
          else {
            System.out.println("C'est au tour des blancs");
          }
          System.out.println("Veuillez entrer votre coup (ex : E2 E4) : ");

          String commande = scanner.nextLine(); // on récupère l'input du joueur

          if (commande.equals("quit")) { // si quit > on quitte le programme
            System.out.println("Au revoir !");
            break;
          }

          try{
          String[] cases = commande.split(" "); // découpage de la commande
          Position start = new Position(cases[0]); // création de vraies coordonnées à l'aide de Position
          Position end = new Position(cases[1]);

          monPlateau.joue(start, end, tourNoir); // on tente de jouer le coup
          tourNoir = !tourNoir; // si c'est fait on change le tour

          }
          catch (InvalidMoveException e){
            String error = e.getMessage(); // récupère le message de l'erreur
            System.out.println(error); // et l'affcihe
          }
          catch (Exception e){ // permet de capter toutes les exceptions possible ce qui vas etre utile pour les fautes de frappes
            System.out.println("Format Invalide, ex : E2 E4"); 
          }

  
        }
        scanner.close(); // pour éviter que le scanner tourne indéfiniment
    }
}


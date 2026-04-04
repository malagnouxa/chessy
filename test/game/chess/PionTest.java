package game.chess;
// l'organisation de nos tests unitaire reposent grandement sur le cours fourni par M. Corsini : https://moodle.u-bordeaux.fr/pluginfile.php/1904297/mod_resource/content/1/cours_Junit.pdf
import org.junit.*;
import static org.junit.Assert.*;

import game.Position;

public class PionTest {
  private Echiquier boardTest;
  private Pion whitePion;

  @Before // permet de faire tourner ce code avant chaque test pour l'initialisation
  public void initialiser() {
    boardTest = new Echiquier();
    whitePion = new Pion(false);
  }

  @Test
  public void testFirstMove() { // test pour vérifier que le Pion peut avancer de 2 cases lors de son premier mouvement
    Position start = new Position("E2");
    Position end = new Position("E4");

    boardTest.ajoute(whitePion, start);

    assertTrue("Le Pion est censé pouvoir avancer de 2 cases lors de son premier mouvement", whitePion.isValidMove(start, end, false, boardTest));

  }

  @Test
  public void testSecMouv() { // on vérifie maintenant que le Pion ne pas avancer de 2 cases aprés son premier mouvement
    Position start = new Position("E3");
    Position end = new Position("E5"); 

    boardTest.ajoute(whitePion, start);

    whitePion.firstMove = false; // on simule que le Pion à déjà bouger

    assertFalse("Le Pion ne peut plus avancer de 2 cases après son 1er coup", whitePion.isValidMove(start, end, false, boardTest));
  }

  @Test
  public void testObstacle() {
    Position start = new Position("E2");
    Position end = new Position("E3");

    boardTest.ajoute(whitePion, start);

    boardTest.ajoute(new Pion(true), end); // place un obtacle (Pion noir) sur la case d'arrivé du Pion blanc

    assertFalse("Le Pion ne peut pas manger une pièce qui est devant lui", whitePion.isValidMove(start, end, true, boardTest));
  }

  @Test
  public void testObstacle2() {
    Position start = new Position("E2");
    Position end = new Position("F3"); // diagonale

    boardTest.ajoute(whitePion, start);

    boardTest.ajoute(new Pion(true), end); // place un obtacle (Pion noir) sur la diagonale du Pion blanc

    assertTrue("Le Pion peut manger une pièce qui est à sa diagonale", whitePion.isValidMove(start, end, true, boardTest));
  }
}
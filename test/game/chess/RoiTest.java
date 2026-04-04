package game.chess;
// l'organisation de nos tests unitaire reposent grandement sur le cours fourni par M. Corsini : https://moodle.u-bordeaux.fr/pluginfile.php/1904297/mod_resource/content/1/cours_Junit.pdf
import org.junit.*;
import static org.junit.Assert.*;

import game.Position;

public class RoiTest {
  private Echiquier boardTest;
  private Roi whiteRoi;

  @Before // permet de faire tourner ce code avant chaque test pour l'initialisation
  public void initialiser() {
    boardTest = new Echiquier();
    whiteRoi = new Roi(false);
  }

  @Test
  public void testMouvVal() {
    Position start = new Position("E4");
    boardTest.ajoute(whiteRoi, start);
    Position end = new Position("F5");

    assertTrue("Le roi est censé pouvoir se déplacer d'une case en diagonale", whiteRoi.isValidMove(start, end, false, boardTest));
    assertFalse("Le roi ne peut passe déplacer de 2 cases en diagonale", whiteRoi.isValidMove(start, new Position ("E6"), false, boardTest));

  }

  @Test
  public void testPetitRoque() {
    Position start = new Position("E1");

    boardTest.ajoute(whiteRoi, start);
    Position end = new Position("G1"); // case du petit roque

    Tour wTour = new Tour(false);
    boardTest.ajoute(wTour, new Position("H1")); // place la tour à sa position de départ


    assertTrue("Le roi doit pouvoir faire un petit roque si le chemin est libre et que c'est son premier déplacement", whiteRoi.isValidMove(start, end, false, boardTest));
  }

  @Test
  public void testRoqueInval() { // test que roque invalide si le roi à déjà bougé
    Position start = new Position("E1");
    Position end = new Position("G1");

    boardTest.ajoute(whiteRoi, start);
    boardTest.ajoute(new Tour(false), new Position("H1"));

    whiteRoi.firstMove = false; // le roi à déjà bougé

    assertFalse("Le roi ne peut pas roquer si il a déjà bouger", whiteRoi.isValidMove(start, end, false, boardTest));
  }

  @Test
  public void testRoqueInval2() { // test que roque invalide si le chemin est occupé
    Position start = new Position("E1");
    Position end = new Position("G1");

    boardTest.ajoute(whiteRoi, start);
    boardTest.ajoute(new Tour(false), new Position("H1"));

    boardTest.ajoute(new Fou(false), new Position("F1"));

    whiteRoi.firstMove = false; // le roi à déjà bougé

    assertFalse("Le roi ne peut pas roquer si le chemin entre lui et la tour n'est pas libre", whiteRoi.isValidMove(start, end, false, boardTest));
  }
}
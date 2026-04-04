package game.chess;
// l'organisation de nos tests unitaire reposent grandement sur le cours fourni par M. Corsini : https://moodle.u-bordeaux.fr/pluginfile.php/1904297/mod_resource/content/1/cours_Junit.pdf
import org.junit.*;
import static org.junit.Assert.*;

import game.Position;

public class TourTest {
  private Echiquier boardTest;
  private Tour whiteTour;

  @Before // permet de faire tourner ce code avant chaque test pour l'initialisation
  public void initialiser() {
    boardTest = new Echiquier();
    whiteTour = new Tour(false);
  }

  @Test
  public void testMouvVal() {
    Position postart = new Position("D4");
    boardTest.ajoute(whiteTour, postart);
    Position posend = new Position("D8");

    assertTrue("La tour est censé pouvoir monter verticalemennt sur un chemin vide", whiteTour.isValidMove(postart, posend, false, boardTest));

  }

  @Test
  public void testMouvInval() {
    Position postart = new Position("D4");

    boardTest.ajoute(whiteTour, postart);
    Position posend = new Position("E5"); // case en diag de la tour

    assertFalse("La tour n'est pas censé pouvoir se déplacer en diagoanel", whiteTour.isValidMove(postart, posend, false, boardTest));
  }

  @Test
  public void testObstacle() {
    Position postart = new Position("D4");
    
    boardTest.ajoute(whiteTour, postart);
    Position posend = new Position("D8");

    Pion pion = new Pion(true);
    boardTest.ajoute(pion, new Position("D6")); // place un obstacle (pion) en D6 donc entre la tour et sa case d'arrivé

    assertFalse("La tour n'est pas censé pouvoir sauter par dessus une pièce", whiteTour.isValidMove(postart, posend, false, boardTest));
  }
}
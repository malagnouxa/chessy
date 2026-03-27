package game.chess;
// l'organisation de nos tests unitaire reposent grandement sur le cours fourni par M. Corsini : https://moodle.u-bordeaux.fr/pluginfile.php/1904297/mod_resource/content/1/cours_Junit.pdf
import org.junit.*;
import static org.junit.Assert.*;

import game.Position;

public class CavalierTest {

    private Echiquier plateauTest;
    private Cavalier cavBlanc;

    @Before
    public void init() throws Exception{
        plateauTest = new Echiquier();
        cavBlanc = new Cavalier(false);
    }

    @Test
    public void testMouvement() {
        Position posDepart = new Position("D4");
        plateauTest.ajoute(cavBlanc, posDepart);

        Position posValide = new Position("E6");
        assertTrue("Le cavalier peut aller en  E6", cavBlanc.isValidMove(posDepart, posValide, false, plateauTest));

        Position posInvalide = new Position("D5");
        assertFalse("le cavalier ne peut pas aller en D5", cavBlanc.isValidMove(posDepart, posInvalide, false, plateauTest));
    }

    @Test
    public void testCapturePiece(){
        Position posDepart = new Position("D4");
        plateauTest.ajoute(cavBlanc, posDepart);

        Pion pionNoir = new Pion(true);
        Position posArrivee = new Position("E6");
        plateauTest.ajoute(pionNoir, posArrivee);

        System.out.println(plateauTest.toString());

        assertTrue("Le cavalier blanc peut capturer un pion noir E6", cavBlanc.isValidMove(posDepart, posArrivee, true, plateauTest));
    }

    @Test
    public void bloqueParPieceAlliee(){
        Position posDepart = new Position("D4");
        plateauTest.ajoute(cavBlanc, posDepart);

        Pion pionBlanc = new Pion(false);
        Position posArrivee = new Position("E6");
        plateauTest.ajoute(pionBlanc, posArrivee);


        assertFalse("Le cavalier peut pas 'manger' une piece de sa propre couleur", cavBlanc.isValidMove(posDepart, posArrivee, false, plateauTest));
    }
}

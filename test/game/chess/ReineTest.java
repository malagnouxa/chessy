package game.chess;
// l'organisation de nos tests unitaire reposent grandement sur le cours fourni par M. Corsini : https://moodle.u-bordeaux.fr/pluginfile.php/1904297/mod_resource/content/1/cours_Junit.pdf
import org.junit.*;
import static org.junit.Assert.*;
import java.util.List;
import game.Position;

public class ReineTest {

    @Test
    public void testReineCentrePlateauVide() throws Exception{
        Echiquier plateau = new Echiquier();
        Reine reineBlanche = new Reine(false);
        Position start = new Position("D4");
        plateau.ajoute(reineBlanche, start);

        List<Position> moves = reineBlanche.getValidMoves(start, plateau);

        assertNotNull("La liste ne doit pas être nulle", moves);
        assertEquals("Sur un plateau vide, la Reine D4 a 27 mouvements", 27, moves.size());
    }

    @Test
    public void testReineBloqueeParAllie() throws Exception{
        Echiquier plateau = new Echiquier();
        Reine reineBlanche = new Reine(false);
        Position start = new Position("A1");
        plateau.ajoute(reineBlanche, start);

        Pion pionBlanc = new Pion(false);
        plateau.ajoute(pionBlanc, new Position("A2"));

        List<Position> moves = reineBlanche.getValidMoves(start, plateau);

        assertFalse("La reine ne doit pas pourvoir manger son allié", moves.contains(new Position("A2")));
        assertFalse("la trajectoire est bloquée, A3 est inaccessible", moves.contains(new Position("A3")));
    }

    @Test
    public void testReineCaptureEnnemi() throws Exception{
        Echiquier plateau = new Echiquier();
        Reine reineBlanche = new Reine(false);
        Position start = new Position("A1");
        plateau.ajoute(reineBlanche, start);

        Pion pionNoir = new Pion(true);
        plateau.ajoute(pionNoir, new Position("A4"));

        List<Position> moves = reineBlanche.getValidMoves(start, plateau);

        assertTrue("La reine doit pouvoir capturer un pion ennemi A4", moves.contains(new Position("A4")));
        assertFalse("La reine ne peut pas sauter par dessus le pion A4, pour aller en A5", moves.contains(new Position("A5")));
    }
}

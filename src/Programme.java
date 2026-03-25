import game.chess.Echiquier;

public class Programme {
    public static void main(String[] args) {
        Echiquier monPlateau = new Echiquier();
        monPlateau.conditionsInitiales();
        System.out.println(monPlateau.toString());
    }
}
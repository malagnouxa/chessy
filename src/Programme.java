import game.Position; // On importe ta classe

public class Programme {
    public static void main(String[] args) throws Exception {
        System.out.println("--- Chessy ---");

        Position p = new Position("D4");
        System.out.println("Position créée : " + p.toString());
        System.out.println("x=" + p.x + " y=" + p.y);
    }
}
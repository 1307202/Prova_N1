import java.util.Scanner;

public class PontoPrincipal {

    public static double distanciaEuclidiana(Ponto A, Ponto B) {
        double dx = B.getX() - A.getX();
        double dy = B.getY() - A.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite xa: ");
        double xa = sc.nextDouble();
        System.out.print("Digite ya: ");
        double ya = sc.nextDouble();
        System.out.print("Digite xb: ");
        double xb = sc.nextDouble();
        System.out.print("Digite yb: ");
        double yb = sc.nextDouble();

        Ponto A = new Ponto(xa, ya);
        Ponto B = new Ponto(xb, yb);

        double distancia = distanciaEuclidiana(A, B);
        System.out.printf("Distância Euclidiana entre A%s e B%s = %.4f%n", A, B, distancia);

        sc.close();
    }
}

import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        int[][] mundo = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
            {1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1},
            {1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1},
            {1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1},
            {1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1},
            {1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };

        int[] posicionPersonaje = {7, 11};
        int pollasCapturadas = 0;
        boolean estaJugando = true;

        do {
            imprimir(mundo, posicionPersonaje, pollasCapturadas);
            mover(posicionPersonaje, mundo);
            pollasCapturadas = capturarPollo(mundo, posicionPersonaje, pollasCapturadas);
            
if (pollasCapturadas == 5) {
                estaJugando = false;
                System.out.println("\n¡¡¡ FELICIDADES !!! ¡¡¡ CAPTURASTE TODAS LAS GALLINAS !!!");
            }
        } while (estaJugando);
    }

    static void mover(int[] posicionPersonaje, int[][] mundo) {

        final int FILA = 0, COLUMNA = 1;
        Scanner scanner = new Scanner(System.in);

        int filaOriginal = posicionPersonaje[FILA];
        int columnaOriginal = posicionPersonaje[COLUMNA];

        System.out.print("WASD > ");
        String opcionDelUsuario = scanner.nextLine();

        if (opcionDelUsuario.equalsIgnoreCase("w")) {
            posicionPersonaje[FILA]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("a")) {
            posicionPersonaje[COLUMNA]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("s")) {
            posicionPersonaje[FILA]++;
        } else if (opcionDelUsuario.equalsIgnoreCase("d")) {
            posicionPersonaje[COLUMNA]++;
        }

        if (mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] % 2 != 0) {
            posicionPersonaje[FILA] = filaOriginal;
            posicionPersonaje[COLUMNA] = columnaOriginal;
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void imprimir(int[][] mundo, int[] posicionPersonaje, int pollasCapturadas) {

        final int FILA = 0, COLUMNA = 1;
        final String PERSONAJE = "_O_";
        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};

        limpiarPantalla();
        System.out.println("Gallinas capturadas: " + pollasCapturadas + "/5\n");
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == posicionPersonaje[FILA] && columna == posicionPersonaje[COLUMNA]) {
                    System.out.print(PERSONAJE);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

}

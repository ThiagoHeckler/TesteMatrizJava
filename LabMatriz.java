import java.util.Arrays;

public class LabMatriz {
    static final int N = 10_000;
    static final int AQUECIMENTO = 15;
    static final int RODADAS = 15;

    static long porLinha(int[][] m) {
        long total = 0;
        for (int l = 0; l < N; l++)
            for (int c = 0; c < N; c++)
                total += m[l][c];
        return total;
    }

    static long porColuna(int[][] m) {
        long total = 0;
        for (int c = 0; c < N; c++)
            for (int l = 0; l < N; l++)
                total += m[l][c];
        return total;
    }

    public static void main(String[] args) {
        int[][] m = new int[N][N];
        for (int l = 0; l < N; l++)
            for (int c = 0; c < N; c++)
                m[l][c] = (l + c) % 10;

        double[] linha = new double[RODADAS];
        double[] coluna = new double[RODADAS];

        for (int r = -AQUECIMENTO; r < RODADAS; r++) {
            long t0 = System.nanoTime();
            long a = porLinha(m);
            long t1 = System.nanoTime();
            long b = porColuna(m);
            long t2 = System.nanoTime();

            if (a != b) throw new IllegalStateException("Totais diferentes");
            if (r < 0) continue; // aquecimento da JVM, descartado

            linha[r] = (t1 - t0) / 1e6;
            coluna[r] = (t2 - t1) / 1e6;
            System.out.printf("rodada %2d | linha %8.1f ms | coluna %8.1f ms%n",
                    r + 1, linha[r], coluna[r]);
        }

        Arrays.sort(linha);
        Arrays.sort(coluna);
        double ml = linha[RODADAS / 2], mc = coluna[RODADAS / 2];
        System.out.printf("%nmediana linha:  %.1f ms%nmediana coluna: %.1f ms%ncoluna / linha: %.1fx%n",
                ml, mc, mc / ml);
    }
}
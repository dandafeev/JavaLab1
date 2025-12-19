public class Main {

    public static double f1(double x){
        return Math.sin((3 - Math.cbrt(x)) / Math.pow(x + 1, 3));
    }

    public static double f2 ( double x){
        return 2 * Math.pow(3 * (x - 0.25), 0.5 + Math.exp(x));
    }

    public static double f3 ( double x){
        double first = (3 - Math.asin((x - 2.5)/11)/0.25);
        double second = Math.pow(first, Math.pow(((x/2 + 0.5)/2), 2));
        return Math.pow(second, 4/(1 - Math.tan(Math.cos(Math.pow(x, 2*x)))));

    }

    public static void main(String[] args) {

        short[] w = new short[9];
        for (int i = 0; i < w.length; i++) {
            w[i] = (short) (5 + (i * 2));
        }

        float[] x = new float[19];
        for (int j = 0; j < x.length; j++) {
            x[j] = (float) Math.random() * 11 - 3;
        }

        double[][] f = new double[9][19];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 19; j++) {
                double w1 = w[i];
                double currentX = x[j];

                if (w1 == 9) {
                    f[i][j] = f1(currentX);
                } else if (w1 == 5 || w1 == 13 || w1 == 15 || w1 == 21) {
                    f[i][j] = f2(currentX);
                } else {
                    f[i][j] = f3(currentX);
                }

            }
        }
        printMatrix(f);
    }
    public static void printMatrix ( double[][] a){
        for (double[] line : a) {
            for (double col : line) {
                System.out.printf("%15.5e", col);


            }
            System.out.println();
        }


    }
}
public class App {
    public static void main(String[] args) throws Exception {
        int  n = Integer.parseInt(System.console().readLine("Introduzca el número de veces que quiere que ser repita: "));
        long a = 0;
        long b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            long siguiente = a + b;
            a = b;
            b = siguiente;
            System.out.println();
        }
    }
}
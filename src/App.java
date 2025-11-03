public class App {
    public static long InvertirNumero(long num) {
        long invertido = 0;
        int digito;
        while (num > 0) {
            digito = (int) num % 10;
            invertido = invertido * 10 + digito;
            num /= 10;
        }
        return invertido;
    }

    public static int ContarDigitos(long num) {
        int contador = 0;
        while (num > 0) {
            num /= 10;
            contador++;
        }
        return contador;

    }

    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca un número entero positivo: ");
        long num = Long.parseLong(System.console().readLine());
        long invertido = InvertirNumero(num);
        System.out.print("Introduzca la posición dentro del número: ");
        int pos = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca el nuevo dígito: ");
        int digitoAInsertar = Integer.parseInt(System.console().readLine());
        long numPartido1 = 0;
        int numDigitos = ContarDigitos(invertido);
        long numConDigitoInsertado = 0;
        long numPartido2 = 0;
        
        for (int i = 1; i <= pos; i++) {
            int digitoInvertido = (int) invertido % 10;
            numPartido1 = numPartido1 * 10 + digitoInvertido;
            invertido /= 10;
            if (i == pos-1)
                numConDigitoInsertado = numPartido1 * 10 + digitoAInsertar;
        }

        for (int i = 0; i < numDigitos - pos; i++) {
            int digito = (int) invertido % 10;
            numPartido2 = numPartido2 * 10 + digito;
            invertido /= 10;
        }

        System.out.printf("El número resultante es %d%d", numConDigitoInsertado, numPartido2);

    }
}
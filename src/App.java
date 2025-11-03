public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer
                .parseInt(System.console().readLine("Por favor, introduzca la altura del reloj de arena: "));
        int limite = altura / 2 + 1;
        if (altura % 2 != 0 && altura >= 3) {

            for (int i = limite; i > 1; i--) {
                System.out.printf("%" + (limite + 1 - i) + "s", "");
                for (int j = 0; j < i * 2 - 1; j++) {
                    System.out.printf("*");
                }
                System.out.println();
            }

            for (int i = 1; i <= limite; i++) {
                System.out.printf("%" + (limite + 1 - i) + "s", "");
                for (int j = 0; j < i * 2 - 1; j++) {
                    System.out.printf("*");
                }
                System.out.println();
            }
        } else {
            System.out.println("Datos incorrectos. Debe introducir una altura impar mayor o igual a 3.");
        }
    }
}

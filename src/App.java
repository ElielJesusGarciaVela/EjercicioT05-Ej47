public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int altura = 0;
        while (!correcto) {
            try {
                altura = Integer
                        .parseInt(System.console().readLine(
                            "Por favor, introduzca la altura (número impar mayor o igual a 5): "));
                correcto = (altura >= 5 && altura % 2 != 0) ? true : false;
                if (!correcto)
                    System.out.println("Introduzca un número impar mayor o igual que 5.");
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        String relleno = "";
        int linea = 1;
        while (linea <= altura) {
            System.out.print("M");
            for (int i = 0; i < 6 - 2; i++) {
                relleno = (linea == 1 || linea == Math.ceil(altura / 2.0) || linea == altura) ? "M" : " ";
                System.out.print(relleno);
            }
            System.out.println("M");
            linea++;
        }
    }
}

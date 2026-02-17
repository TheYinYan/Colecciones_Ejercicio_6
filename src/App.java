import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<Integer, String> map = new HashMap<Integer, String>();
        map.put(2412, "Samuel Ruiz");
        map.put(140, "Miguel Trujillo");
        map.put(5050, "Eliel Jesus");

        int intentos = 3;
        boolean fin = false;
        int pasword = 0;
        String usuario = "";

        System.out.println("""
                ************************
                *                      *
                *   Área Restringida   *
                *                      *
                ************************
                """);

        while (intentos > 0 && !fin) {
            usuario = System.console().readLine("Usuario: ");
            pasword = Integer.parseInt(System.console().readLine("Contraseña: "));

            for (Integer key : map.keySet()) {
                if (map.get(key).equals(usuario) && key == pasword) {
                    System.out.println("Ha accedido al área restringida");
                    fin = true;
                    break;
                }
            }
            if (!fin) {
                intentos--;
                System.out.printf("""

                        Contraseña o Usuario invalido
                        Intentos restantes %d

                        """, intentos);
            }
        }
        if (intentos <= 0) {
            System.out.println("Lo siento, no tiene acceso al área restringida");
        }

    }
}

public class Main {
    public static void main(String[] args) {

        String str = "Hola Mundo";
        String invertido = invertirString(str);
        System.out.println("String original: " + str);
        System.out.println("String invertido: " + invertido);


    }

    private static String invertirString(String str) {
        StringBuilder inverted = new StringBuilder();
        for (int i = str.length()-1; i >= 0; i--) {
            inverted.append(str.charAt(i));
        }
        return inverted.toString();
    }
}

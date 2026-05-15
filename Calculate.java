public class Calculate {

    public static void main(String[] args) {

        int x = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[3]);

        if (args[0].equals("soma")) {

            sum(x, y);

        } else if (args[0].equals("subtraia")) {

            minus(x, y);

        } else {

            System.out.println("nenhuma instrução recebida.");
        }
    }

    static void sum(int x, int y) {

        System.out.println(x + y);

    }

    static void minus(int x, int y) {

        System.out.println(x - y);

    }
}
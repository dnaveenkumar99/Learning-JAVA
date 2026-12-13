public class Main {

    public static void main(String[] args) {

        Main obj = new Main();
        obj.print();
    }

    public void print() {

        for (int i = 0; i <= 5; i++) {

            if (i == 2) continue;
            if (i == 4) break;

            System.out.println(i);
        }

        System.out.println("Hello");
    }
}

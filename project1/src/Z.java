public class Z {
    Z() {
        System.out.println("Z constructor called");
    }
}
    class Y extends Z {
        Y() {
            System.out.println("Y constructor called");
        }
    }

    class X extends Y {
        X() {
            System.out.println("X constructor called");
        }


        public static void main(String[] args) {
            new X();
        }
    }

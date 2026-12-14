 public class Computer {

        protected int wordsize;
        protected int memorysize;
        protected int storagesize;
        protected double speed;
        public Computer() {
            wordsize = 32;
            memorysize = 8;
            storagesize = 512;
            speed = 2400;
        }
        public Computer(int w, int m, int s, double sp) {
            wordsize = w;
            memorysize = m;
            storagesize = s;
            speed = sp;
        }
        public void display() {
            System.out.println("Word size: " + wordsize + " bits");
            System.out.println("Memory size: " + memorysize + " MB");
            System.out.println("Storage size: " + storagesize + " MB");
            System.out.println("Speed: " + speed + " MHz");
        }
    }

//----------------------------------
    class Laptop extends Computer {

        private double length;
        private double width;
        private double height;
        private double weight;
        public Laptop() {
            super();

            length = 14;
            width = 10;
            height = 1;
            weight = 2;
        }
        public Laptop(int w, int m, int s, double sp,
                      double l, double wi, double h, double we) {

            super(w, m, s, sp);

            length = l;
            width = wi;
            height = h;
            weight = we;
        }
        public void display() {

            super.display();

            System.out.println("Length: " + length);
            System.out.println("Width: " + width);
            System.out.println("Height: " + height);
            System.out.println("Weight: " + weight);
        }
    }
//----------------------------------
    class runner {

        public static void main(String[] args) {

            Laptop l1 = new Laptop();

            System.out.println("----- DEFAULT LAPTOP -----");
            l1.display();
            Laptop l2 = new Laptop(64, 16, 1024, 3200,
                    15, 11, 2, 2.5);

            System.out.println("\n----- PARAMETERIZED LAPTOP -----");
            l2.display();
        }
    }

}

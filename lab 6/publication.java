import java.util.Scanner;
public class publication {
    protected String title;
    protected double price;

    public publication(){
        title = "Thouand splendid sun";
        price = 40000;
    }
    public publication(String t,double p){
        title = t;
        price = p;
    }
    public void settitle(String title){
        this.title = title;
    }
    public void setprice(double price){
        this.price = price;
    }

    public String getTitle(){return title;}
    public double getPrice(){return price;}

    public void display(){
        System.out.println("Title of book is:" + title);
        System.out.println("Price of book is:" + price);
    }

    public static class book extends publication{
        private int count;
        public book(){
            super();
            count = 1;
        }
        public book(int c,String tit,double p){
            super(tit,p);
            count = c;
        }

        public void setCount(int count){
            this.count = count;
        }
        public int getCount(){return count;}
        public void display(){
            super.display();
            System.out.println("total book count:" + count);
        }
    }
    public static class tape extends publication{
        private int time;
        public tape(){
            super();
            time = 33;
        }
        public tape(int time,String tit,double p){
            super(tit,p);
            this.time = time;
        }
        public void setTime(int time){
            this.time = time;
        }
        public int getTime(){return time;}
        public void display(){
            super.display();
            System.out.println("Time in minutes:" + time);
        }
    }
}
class Runner1{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        publication.book b = new publication.book();

        System.out.println("Enter book title:");
        b.settitle(input.nextLine());

        System.out.println("Enter book price:");
        b.setprice(input.nextDouble());

        System.out.println("Enter page count:");
        b.setCount(input.nextInt());

        System.out.println("\n----- BOOK DETAILS -----");
        b.display();
        input.nextLine();

        // TAPE OBJECT
        publication.tape t = new publication.tape();
        System.out.println("\nEnter tape title:");
        t.settitle(input.nextLine());

        System.out.println("Enter tape price:");
        t.setprice(input.nextDouble());

        System.out.println("Enter playing time in minutes:");
        t.setTime(input.nextInt());

        System.out.println("\n----- TAPE DETAILS -----");
        t.display();
        input.close();
    }
}


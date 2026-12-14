import java.util.Date;
public class person {
    protected String name;
    protected String address;
    protected String phone_no;
    protected String email;

    public person(){
        name = "Ayesha";
        address = "Lahore";
        phone_no = "12345";
        email = "ayesha";
    }
    public person(String name,String address,String phone_no,String email){
        this.name = name;
        this.address = address;
        this.phone_no = phone_no;
        this.email = email;
    }
    public void setname(String n){ name = n;}
    public void setaddress(String a){ address = a;}
    public void setPhone_no(String p){ phone_no = p;}
    public void setEmail(String e){ email = e;}

    public String getName(){ return name;}
    public String getAddress(){ return address;}
    public String getPhone_no(){ return phone_no;}
    public String getEmail(){ return email;}

    void display(){
        System.out.println("Name :" + name);
        System.out.println("Address :" + address);
        System.out.println("phone number :" + phone_no);
        System.out.println("Email :" + email);
    }
    //------------------------------------
    public static class student extends person{
        private String status;

        public student(){
            super();
            status = "Present";
        }
        public student(String n,String a,String p,String e,String status){
            super(n,a,p,e);
            this.status = status;
        }
        public void setStatus(String s){  status = s;}
        public String getStatus(){return status;}

        public void display(){
            super.display();
            System.out.println("Status of student :" + status);
        }
    }
    //-------------------------------
    public static class employee extends person {
        private String office;
        private double salary;
        private Date datehired;

        public employee() {
            super();
            office = "cs";
            salary = 450000;
            datehired = new Date();
        }
        public employee(String a, String b, String c, String d, String e, double f, Date g) {
            super(a, b, c, d);
            office = e;
            salary = f;
            datehired = g;
        }

        public void setoffice(String office) {
            this.office = office;
        }
        public void setsalary(double s) {
            salary = s;
        }
        public void setdatehired(Date d) {
            datehired = d;
        }
        public String getoffice() {return office;}
        public double getsalary() {return salary;}
        public Date getdatehired() {return datehired;}

        public void display() {
            super.display();
            System.out.println("Office: " + office);
            System.out.println("Salary: " + salary);
            System.out.println("Date hired: " + datehired);
        }

    }
    //--------------------------------
    public static class faculty extends employee {
        private String officeHours;
        private String rank;
        public faculty() {
            super();
            officeHours = "9 AM - 2 PM";
            rank = "Professor";
        }
        public faculty(String a, String b, String c, String d,
                       String e, double f, Date g,
                       String hours, String rank) {
            super(a, b, c, d, e, f, g);
            this.officeHours = hours;
            this.rank = rank;
        }
        public void setOfficeHours(String h) {
            officeHours = h;
        }
        public void setRank(String r) {
            rank = r;
        }
        public String getOfficeHours() { return officeHours; }
        public String getRank() { return rank; }
        public void display() {
            super.display();
            System.out.println("Office hours: " + officeHours);
            System.out.println("Rank: " + rank);
        }
    }
    //------------------------------------
    public static class staff extends employee {
        private String title;
        public staff() {
            super();
            title = "Manager";
        }
        public staff(String a, String b, String c, String d,
                     String e, double f, Date g, String title) {

            super(a, b, c, d, e, f, g);
            this.title = title;
        }
        public void setTitle(String t) {
            title = t;
        }
        public String getTitle() {
            return title;
        }
        public void display() {
            super.display();
            System.out.println("Title: " + title);
        }
    }
}
class RunnerRun {
    public static void main(String[] args) {

        person.student s = new person.student();
        person.employee e = new person.employee();
        person.faculty f = new person.faculty();
        person.staff st = new person.staff();

        System.out.println("----- STUDENT DETAILS -----");
        s.display();

        System.out.println("\n----- EMPLOYEE DETAILS -----");
        e.display();

        System.out.println("\n----- FACULTY DETAILS -----");
        f.display();

        System.out.println("\n----- STAFF DETAILS -----");
        st.display();
    }
}



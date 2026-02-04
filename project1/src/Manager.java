public class Manager extends Person {

    public Manager(int pid, String pname, float psalary, String location, String state){
        super(pid,pname,psalary);
        this.location=location;
        this.state=state;
    }
    private String location;
    private String state;

    public static void main(String[] args) {
        //Manager manager=new Manager();
//        manager.pid= 909;
//        manager.pname="Niharika";
//        manager.psalary=90000.0f;
//        manager.location="Guntur";
//        manager.state="Andhra";
//
//        System.out.println("manager data");
//        System.out.println("\t id:"+manager.getpersonid());
//        System.out.println("\t name:"+manager.getpersonname());
//        System.out.println("\t salary:"+manager.getpersonsalary());
//        System.out.println("\t location:"+manager.location);
//        System.out.println("\t state:"+manager.state);
    }
}
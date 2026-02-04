public class Person {
    protected  int pid;
    protected  String pname;
    protected  float psalary;

    public Person(int pid, String pname, float psalary) {
        this.pid = pid;
        this.pname = pname;
        this.psalary = psalary;
    }


    public int getpersonid(){
        return pid;
    }
    public String getpersonname(){
        return pname;
    }
    public float getpersonsalary(){
        return psalary;
    }
}

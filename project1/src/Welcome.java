//overriding example

//the overriden methods can't have a weaker access modifier.

public class Welcome {
    void show(String s){
        System.out.println("hello" +s);
    }
}
class Greet extends Welcome{
    void show(String s){
        System.out.println("Greeting  " +s);
    }
    public static void main(String[] args){
        Greet greet=new Greet();
        greet.show("niharika ");
    }

}

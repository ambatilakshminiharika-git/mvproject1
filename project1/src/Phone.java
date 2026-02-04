public abstract interface Phone {
    void call();

    void message();
    String country="india";
}
interface BudgetPhone extends Phone{
    void audioplay();
}
//multiple inheritence - an interface can extend multiple interfaces.
interface SmartPhone extends Phone,BudgetPhone{
    void internetsurfing();
    void banking();
    void videoplay();
    void gameplay();
}

//one class can extend only 1 class(A) but multiple interfaces.
class Myphone extends A implements Phone,SmartPhone,BudgetPhone{

    @Override
    public void internetsurfing() {
        System.out.println("Myphone can do internetsurfing");
    }

    @Override
    public void banking() {
        System.out.println("Myphone can do banking");
    }

    @Override
    public void videoplay() {
        System.out.println("Myphone can do videoplay");
    }

    @Override
    public void gameplay() {
        System.out.println("Myphone can do gameplay");
    }

    @Override
    public void audioplay() {
        System.out.println("Myphone can do audioplay");
    }

    @Override
    public void call() {
        System.out.println("Myphone can do calls");
    }

    @Override
    public void message() {
        System.out.println("Myphone can do messages");
    }

    public static void main(String[] args) {
        Myphone myphone=new Myphone();
        System.out.println("Myphone features");
        myphone.call();
        myphone.message();
        myphone.audioplay();
        myphone.videoplay();
        myphone.gameplay();
        myphone.internetsurfing();
        System.out.println("country name: "+Phone.country);
    }
}
class A{

}

class B{

}
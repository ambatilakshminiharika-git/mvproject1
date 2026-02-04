package Collections;

interface Addition{
    float sum(float a, float b);
}
public class AnonymousExample {
    public static void main(String[] args) {
        Addition addition=(float x, float y)->x+y;
        System.out.println("addition = "+addition.sum(11.2f,19.4f));
    }

}

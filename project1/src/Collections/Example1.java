package Collections;

import java.util.ArrayList;
import java.util.List;
public class Example1 {
    public static void main(String[] args) {
        List list1=new ArrayList();
        list1.add(7287);
        list1.add(8378);
        list1.add("hello");
        list1.add(8378);
        list1.add("ok");
        list1.add(4684);
        list1.add(1000);
        System.out.println(list1);
        System.out.println(list1.get(2));

        for(Object o:list1)
            System.out.println(o+ " ");
        list1.remove(3);
        list1.remove("ok");

        System.out.println("after removing elements");
        for(Object o:list1)
            System.out.println(o+ " ");
    }
}

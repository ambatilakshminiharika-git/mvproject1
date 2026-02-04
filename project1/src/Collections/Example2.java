package Collections;

import javax.xml.transform.Source;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

//import java.util.set;
public class Example2 {
    public static void main(String[] args) {
        Set<String> languageSet1=new HashSet<>();
        languageSet1.add("java");
        languageSet1.add("python");
        languageSet1.add("C");
        languageSet1.add("C++");
        languageSet1.add("angular");
        languageSet1.add("html");
        System.out.println(languageSet1);

        System.out.println("printing all elements using iterator");
        Iterator<String> iterator=languageSet1.iterator();
        System.out.println("using iterator");
        while (iterator.hasNext())
            System.out.print(iterator.next()+",");

        System.out.println("\n using for loop");
        for(String s:languageSet1)
            System.out.print(s+",");
    }
}

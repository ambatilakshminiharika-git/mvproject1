package Collections;
import java.util.Arrays;
import java.util.Comparator;

//import java.util.ArrayList;
public class UserMain {
    public static void main(String[] args) {

        Comparator<User> comparatorId=new Comparator<User>() {
            @Override
            public int compare(User o1, User o2) {
                return Integer.valueOf(o1.getId()).compareTo(Integer.valueOf(o2.getId()));
            }
        };
        User user[] = new User[3];
        int id1[] = {2, 1, 3};
        String nm[] = {"nikki", "chikki", "tikki"};
        for (int i = 0; i < user.length; i++) {
            user[i] = new User();
            user[i].setId(id1[i]);
            user[i].setName(nm[i]);
        }
        for (User u : user) {
            System.out.println(u);
        }
        Arrays.sort(user, comparatorId);

        System.out.println("sorted ");
        for (User u : user) {
            System.out.println(u);
        }
    }
}

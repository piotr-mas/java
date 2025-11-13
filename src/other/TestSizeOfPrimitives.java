package other;

import java.util.*;

public class TestSizeOfPrimitives {
    public void test(){
        Scanner sc = new Scanner(System.in);
        System.out.println("");
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            String s = sc.nextLine();
            try {
                long x= Long.parseLong(s);
               // sc.nextLine();
               /* if(x>=Byte.MIN_VALUE && x<=Byte.MAX_VALUE)System.out.println("* byte");
                if(x>=Short.MIN_VALUE && x<=Short.MAX_VALUE)System.out.println("* short");
                if(x>=Integer.MIN_VALUE && x<=Integer.MAX_VALUE)System.out.println("* int");
                System.out.println("* long");*/
                System.out.println(x+" can be fitted in:");
                if(x>=-128 && x<=127)
                    System.out.println("* byte");
                //Complete the code
                if(x>=-32768 && x<=32767)
                    System.out.println("* short");
                if(x>= Math.pow(-2, 31) && x<= Math.pow(2, 31))
                    System.out.println("* int");
                System.out.println("* long");
            }
            catch(Exception e) {
                System.out.println(s+" can't be fitted anywhere.");
            }
        }
    }

    public Map<Object, Object> countOccurrence(List<?> list) {
        Map<Object, Object> map = new LinkedHashMap<>();
        for (int i = 0; i < list.size(); i++) {
            map.putIfAbsent(list.get(i), Collections.frequency(list, list.get(i)));
        }
        List<Object> test = new LinkedList<>();
        test.add("one");
        test.add("two");
        test.forEach(System.out::println);
        return map;
    }
}

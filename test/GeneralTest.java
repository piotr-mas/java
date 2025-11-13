import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;


public class GeneralTest {


    @Test
    void testStringArray() throws FileNotFoundException {
        long startTime = System.nanoTime();
        int numOfPairs = 0;
        String[][] allData = getData();
        String [] pair_left = allData[0];
        String [] pair_right = allData[1];
        for (int i = 0; i < pair_left.length; i++) {
            String left =  pair_left[i];
            String right = pair_right[i];
            if (left.equals(right)) {
                System.out.println(numOfPairs);
            }else if (i == 0) {
                System.out.println(++numOfPairs);
            } else {
                boolean isDuplicate = false;
                for (int x = i - 1; x >= 0; x--) {
                    if (left.equals(pair_left[x]) && right.equals(pair_right[x])) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (isDuplicate) {
                    System.out.println(numOfPairs);
                } else {
                    System.out.println(++numOfPairs);
                }
            }
        }
        long endTime = System.nanoTime();
        System.out.println("Array Total time: "+  (endTime-startTime));
    }

    @Test
    void testArrayList() throws FileNotFoundException {
        String[][] allData = getData();
        String [] pair_left = allData[0];
        String [] pair_right = allData[1];
        long startTime = System.nanoTime();
        List<String> list = new ArrayList<>();
        for (int i = 0; i < pair_left.length; i++) {
            if (pair_left[i].equals(pair_right[i])) {
                list.add(null);
            }else {
                list.add(pair_left[i]+pair_right[i]);
            }
        }
        int numOfPairs = list.isEmpty() ? 0 : 1;

        System.out.println(numOfPairs);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) == null) {
                System.out.println(numOfPairs);
            }else {
                boolean isDuplicate = false;
                for (int j = i-1; j >= 0; j--) {
                    if (list.get(i).equals(list.get(j))) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (isDuplicate){
                    System.out.println(numOfPairs);
                }else {
                    System.out.println(++numOfPairs);
                }
            }
        }

        long endTime = System.nanoTime();
        System.out.println("List Total time: "+  (endTime-startTime));
    }


    @Test
    void testHashSet() throws FileNotFoundException {
        List<Integer> actualList = new ArrayList<>();
        String[][] allData = getData();
        String [] pair_left = allData[0];
        String [] pair_right = allData[1];
        long startTime = System.nanoTime();
        HashSet<String> uniquePairs = new HashSet<>();
        int numOfPairs = 0;
        for (int i = 0; i < pair_left.length; i++) {
            String pair = pair_left[i] +" "+  pair_right[i];
            if (uniquePairs.add(pair)) {
                numOfPairs++;
            }
            //System.out.println(numOfPairs);
            actualList.add(numOfPairs);
        }
        long endTime = System.nanoTime();
        System.out.println("Hash Total time: "+  (endTime-startTime));
        List<Integer> expectedList = getExpectedOutput();
        for (int i = 0; i < actualList.size(); i++) {
            if (actualList.get(i) != expectedList.get(i)) {
                System.out.println("Index: " +i + " pair: "+actualList.get(i) + "  " + expectedList.get(i));
            }
        }
    }


    String[][] getData() throws FileNotFoundException {
        File file = new File("test/data.txt");
        Scanner sc = new Scanner(file);
        int t = sc.nextInt();
        String [] pair_left = new String[t];
        String [] pair_right = new String[t];
        for (int i = 0; i < t; i++) {
            pair_left[i] = sc.next();
            pair_right[i] = sc.next();
        }
        return new String[][]{pair_left, pair_right};
    }

    List<Integer> getExpectedOutput() throws FileNotFoundException {
        List<Integer> list = new ArrayList<>();
        File file = new File("test/expectedOutput.txt");
        Scanner sc = new Scanner(file);
        while (sc.hasNextLine()) {
            list.add(sc.nextInt());
        }
        return list;
    }

}

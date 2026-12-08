package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BitPattern {
  

public static List<String> bitPattern(List<Integer> num) {
    List<String> result=new ArrayList<>();
 
    StringBuilder result1=new StringBuilder();
    StringBuilder result2=new StringBuilder();
  
    Set<Integer> seen = new HashSet<>();
    Map<Integer, Integer> futureCount = new HashMap<>();

    for (Integer value :num)
    {
      futureCount.put(value, futureCount.getOrDefault(value, 0) + 1);
    }

    for(Integer value : num) {
        futureCount.put(value, futureCount.get(value) - 1);

         result1.append(seen.contains(value) ? '1' : '0');
         result2.append(futureCount.get(value) > 0 ? '1' : '0');
         seen.add(value);

    }
     result.add(result1.toString());
     result.add(result2.toString());

    return result;
}


public static List<String> myCode(List<Integer> num) {
    List<String> result=new ArrayList<>();
    if(num==null || num.size()==0)
    {
       result.add("");
       result.add("");
       return result;
    }

   
    StringBuilder result1=new StringBuilder();
    StringBuilder result2=new StringBuilder();



    Map<Integer, Integer> futureCount = new HashMap<>();

    for(Integer value:num)
    {
        futureCount.put(value,futureCount.getOrDefault(value,0)+1);
    }

    Set<Integer> seen = new HashSet<>();

    for(Integer value:num)
    {
        futureCount.put(value,futureCount.get(value)-1);

        result1.append(seen.contains(value) ? '1' : '0');
        result2.append(futureCount.get(value) > 0 ? '1' : '0');
        seen.add(value);
    }


return result;
}
public static void main(String[] args) {
    List<Integer> num = Arrays.asList(1, 2, 1, 3, 1);
    List<String> result = bitPattern(num);
    System.out.println(result); // [00101, 10100]

}
}

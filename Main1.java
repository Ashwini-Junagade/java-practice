//import java.util.ArrayList;
//import java.util.HashMap;
import java.util.*;
import java.util.stream.*;
public class Main1{
    public static void main(String args[])

    {
        List<Integer> list=Arrays.asList(20,10,90,80);
        list.stream()
        .filter(n->n <30)
        .forEach(n -> System.out.println(n));
       long cout= list.stream()
        .filter(n-> n >20)
        .count();
 System.out.println(cout);
 int min=list.stream()
 .min(Integer::compare)
 .get();
 System.out.println(min);
        /*int sum=list.stream()
        .mapToInt(n->n)
        .sum();
         System.out.println(sum);*/
         /*int max=list.stream()
         .max(Integer::compare)
         .get();
         System.out.println(max);*/
    }
}
        
       /* int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
       
        map.put(1,"Ram");
        map.put(2,"laxaman");
        map.put(3,"balraj");
        map.put(1,22);
        map.put(2,31);
        map.put(3,89);
 int min=map.get(1);
for(Integer key:map.keySet()){
int value=map.get(key);
if(value<min){
min=value;
}
if(value>50){
count++;
}

}
System.out.println(min);
System.out.println(count);
//System.out.println(map.get(key));
        //System.out.println(map);
      //  System.out.println(map.get(2));
    }
}*/
        /*{ArrayList<Integer> list =new ArrayList<>();
        list.add(3);
        list.add(9);
        list.add(11);
        int sum=0;
        int max=list.get(0);
        int count =0;
        for (int i=list.size()-1;i>=0;i--)
        {
int value=list.get(i);
sum+=value;
if(value>max){
    max=value;
}
if(value>20){
    count++;
}
        
        System.out.println(list.get(i));
        }
        System.out.println(sum);
        System.out.println(max);
        System.out.println(count);
    
    }
}*/

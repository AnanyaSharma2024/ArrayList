package arrayList;

import java.util.*;

public class hello {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list.size());//0
        list.add(10);
        list.add(20);
        System.out.println(list.size());//2
        list.add(1,15);//index 1 pr 15 add hoga
        list.addLast(30);//list ke last pr 30 add hoga
        list.add(2,-7);//index 2 pr -7 add hoga
        System.out.println(list);//[10, 15, 20, 30]
        list.remove(2);//index 2 pr jo element h usko remove krdega
        list.get(2);//index 2 pr jo element h usko return krdega
        list.set(3, 10);//index 3 pr jo element h usko 10 se replace krdega
        Collections.sort(list);//list ko ascending order m sort krdega
        //iski time complexity O(nlogn) h
        Collections.reverse(list);//list ko reverse krdega
        //iski time complexity O(n) h
        for(int x : list){
            System.out.print(x+" ");//10 15 10 30
        }
    }
}

package Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class test1 {

    public static void main(String[] args) {

        List<String> a= new ArrayList<String>();
        a.add("mam");
        a.add("ty");
        test2 p=new test2();
        Collections.sort(a,new test2());
        System.out.println(a);

    }
}



class test2 implements Comparator<String>{




    @Override
    public int compare(String o1, String o2) {
        return o2.length()-o1.length();
    }
}
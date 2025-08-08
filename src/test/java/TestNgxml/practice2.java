package TestNgxml;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class practice2 extends pr3{

    protected  int p=10;

    @Test
    public void test2(){

        System.out.println("this is an test2");

    }


    public practice2(){

        System.out.println("constructor of practice2");
    }

    @BeforeClass
    public void up(){

        System.out.println("this is before class");
    }
}



class io extends practice2{

    public void pui(){

        System.out.println(p);
    }


}
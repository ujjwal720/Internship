package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class prac2 extends prac3{

    public prac2(){

        System.out.println("i am prac2");
    }

    @BeforeClass
    public void Pahinit(){

        System.out.println("this is page intilization in prac2");
    }


    @Test
    public void test1(){
        System.out.println("Hello test2");
        System.out.println(x);
    }

    @AfterClass
    public void quit(){

        x=0;
        System.out.println(x);
    }
}

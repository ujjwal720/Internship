package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class prac1 extends prac3{


    public prac1(){

        System.out.println("i am prac 1");
    }

    @BeforeClass
    public void pageinit(){

        System.out.println("intilization in prac1");
    }


    @Test
    public void test2(){
        System.out.println("Hello test1");
        System.out.println(x);
    }

    @AfterClass
    public void quit1(){

        x=0;
        System.out.println(x);
    }
}

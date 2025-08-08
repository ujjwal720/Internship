package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class prac3 {

    int x=20;

    public prac3(){

        System.out.println("it is an scam");
    }

    @BeforeClass
    public void setup(){
        System.out.println("before class runs");
        x=30;

    }

    @AfterClass
    public void ms(){

        System.out.println("this is cromption after classs");
    }
}

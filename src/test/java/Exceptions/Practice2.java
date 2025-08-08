package Exceptions;

import java.util.ArrayList;
import java.util.List;

public class Practice2 {

    public void getProducts(List<String> a,int index){

        try{


            System.out.println(a.get(index)+" "+"Product Available");
        }

        catch(ProductNotFound e){

            throw new ProductNotFound("Here the Product is not found with that key");
        }



    }
}

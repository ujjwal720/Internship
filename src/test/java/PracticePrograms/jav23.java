package PracticePrograms;

import java.util.ArrayList;
import java.util.List;

public class jav23 {

    public static void main(String[] args) {

           /*
           licence key formatting
            */

           String io="5F3Z-2e-9-w-891-2";
           int patt=4;
           String patt1="";
           String[] iop= io.split("-");
           List<String> op=new ArrayList<String>();

           for(int i=1;i<=iop.length-1;i++){

               String[] y=iop[i].split("");

               for(int j=0;j<=y.length-1;j++){

                   op.add(y[j]);
               }
           }


           












    }
}

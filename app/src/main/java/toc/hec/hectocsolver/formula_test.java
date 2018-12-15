package toc.hec.hectocsolver;
import java.text.*;
import java.util.*;




public class formula_test {


    private static void solve(List<String> form, int err, double expected_result){
        List<String> formula_string = new ArrayList<>();
        Formula f = new Formula();
        double result=0;
        int ret =0;
       


        //System.out.println("TESTING:");  
        System.out.print("  "+String.valueOf(form)+ " = " + String.valueOf(expected_result));  


        formula_string.addAll(form);
        f.set_formula(formula_string);
        ret =  f.solve();
        if (ret ==err){
            result = f.get_result();
            if(result == expected_result){
                System.out.println("  Erfolgreich");  
            }
            else {
                System.out.println("  "); 
                System.out.println("  !!!!!!    Nicht das richtige Ergebnis       !!!!!!!");  
                System.out.println("  "); 
            }
        }
        else{
            System.out.println("  "); 
            System.out.println("  !!!!!!!   Nicht erfolgreich gerechnet     !!!!!!!"); 
            System.out.println("  "); 
        }


       
    }

    public static void main(String[] args) {
      
        System.out.println("FormulaTest");

        //addition subtraction
        solve(Arrays.asList("1","+","2","+","3","+","4","+","5","+","7"),0, 22);
        solve(Arrays.asList("1","-","2","+","3","+","4","+","5","-","7"),0, 4);
        solve(Arrays.asList("100","-","2","-","2","-","4","-","10","-","2"),0, 80);
        solve(Arrays.asList("0","-","2","-","2","-","4","-","10","-","2"),0, -20);

        //combine
        solve(Arrays.asList(  "1","","2","+","3","+","4","+","5","+","7"),0, 31);
        solve(Arrays.asList( "0","","0","","0","","1","","0","","0"),0, 100);
        solve(Arrays.asList("0","","5","","0","+","0","","5","","0"),0, 100);
        solve(Arrays.asList("", "1", "", "", "", "2", "", "", "", "3", "", "", "", "4", "", "", "", "5", "", "", "", "6", ""),0,123456);
        solve(Arrays.asList("3","*","","4"),0,12);


        //multiplication / division
        solve(Arrays.asList("1","*","2","+","3","+","4","*","5","+","7"),0,32);
        solve(Arrays.asList("10","*","2","-","3","*","4","*","5","/","4"),0,5);

        //bracket
        solve(Arrays.asList( "1","*","(","3","+","4",")","*","5"),0,35);
        solve(Arrays.asList("2","*","(","3","+","4",")","*","5"), 0,70);
        solve(Arrays.asList("2","*","(","3","+","4",")","+","(","5","-","2",")","*","2") ,0,20);
        solve(Arrays.asList("(","3","+","4",")","*","(","5","-","2",")") ,0,21);
        solve(Arrays.asList("(","5","+","4",")","/","(","5","-","2",")"),0,3);
        solve(Arrays.asList("3","","+","","4","","-","7.0") ,0,0);


        //Test nested bracket!!!!!!!
        solve(Arrays.asList("(","(","5","+","4",")","*","(","6","-","2",")",")","/","(","2","+","4",")"),0,6);

        //(((2+3)*(4+5)))*3+2*(4+5) =  153
        solve(Arrays.asList("(","(","(","2","+","3",")","*","(","4","+","5",")",")",")","*","3","+","2","*","(","4","+","5",")"),0,153);


        //Power
        solve(Arrays.asList( "3","^","2"),0,9);
        solve(Arrays.asList("(", "3","*","2",")", "^","4"), 0,1296);
        solve(Arrays.asList("(", "3","*","2",")", "^","4","-","3","*","2","^","4"),0,1248);
        //Test Null hoch negative Zahl
        solve(Arrays.asList("0","^","-2"),1,0);
        //Test negative Zahl hoch Kommazahl => Imaginäre Zahl        
        solve(Arrays.asList("", "2", "", "+", "(", "7", "", "-", "", "1", "", "", "", "1", ")", "^", "(", "2", "", "/", "", "7", ")"),3,0);

    }

}


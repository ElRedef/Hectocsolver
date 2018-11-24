
import java.text.*;
import java.util.*;




public class formula_test {


    private static void solve(List<String> form, double expected_result){
        List<String> formula_string = new ArrayList<>();
        formula f = new formula();
        double result=0;
        int ret =0;

        System.out.println("TESTING:");  
        System.out.println("  "+String.valueOf(form)+ " = " + String.valueOf(expected_result));  


        formula_string.addAll(form);
        f.set_formula(formula_string);
        ret =  f.solve();
        if (ret ==0){
            result = f.get_result();
            if(result == expected_result){
                System.out.println("  Erfolgreich");  
            }
            else {
                System.out.println("  Nicht das richtige Ergebnis");  
            }
        }
        else{
            System.out.println("  Nicht erfolgreich gerechnet"); 
        }
    }

    public static void main(String[] args) {
      
        System.out.println("FormulaTest");

        //combine
        solve(Arrays.asList(  "1","","2","+","3","+","4","+","5","+","7"),31);
        solve(Arrays.asList( "0","","0","","0","","1","","0","","0"),100);
        solve(Arrays.asList("0","","5","","0","+","0","","5","","0"),100);

        //addition subtraction
        solve(Arrays.asList("1","+","2","+","3","+","4","+","5","+","7"),22);
        solve(Arrays.asList("1","-","2","+","3","+","4","+","5","-","7"),4);
        solve(Arrays.asList("100","-","2","-","2","-","4","-","10","-","2"),80);
        solve(Arrays.asList("0","-","2","-","2","-","4","-","10","-","2"),-20);
 
    
        //multiplication / division
        solve(Arrays.asList("1","*","2","+","3","+","4","*","5","+","7"),32);
        solve(Arrays.asList("10","*","2","-","3","*","4","*","5","/","4"),5);

    }

}


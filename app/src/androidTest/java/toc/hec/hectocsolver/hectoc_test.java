import java.text.*;
import java.util.*;
import hectoc;
import Solution;



class hectoc_test
{

    private static void solve(List<String> form){

        Hectoc myHecToc = new Hectoc();
        ArrayList<Solution> solutions = new ArrayList<Solution>();

        int nrOfSolutions = myHecToc.solve(form);
        solutions = myHecToc.getSolutions();

        System.out.print(nrOfSolutions);
        System.out.println(" Solutions found");

        for (Solution s: solutions){
            System.out.println(s.getName());
        }

    }

    public static void main(String[] args) {
        System.out.println("Hectoc Test");



        
        //solve(Arrays.asList("0","0","0","1","0","0"));
        solve(Arrays.asList("0","5","0","0","5","0")); //050 + 050

        solve(Arrays.asList("4","0","0","0","2","5")); //4* + 00025
        

        //solve(Arrays.asList("1","2","3","4","5","6"));  //1+(2+3+4)*(5+6)
        //solve(Arrays.asList("3","5","2","2","5","2")); //352 - 252


         

    }




}
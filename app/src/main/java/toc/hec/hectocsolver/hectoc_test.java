package toc.hec.hectocsolver;

import java.text.*;
import java.util.*;




class hectoc_test
{

    private static void solve(List<String> form){

        Hectoc myHecToc = new Hectoc();
        ArrayList<Solution> solutions = new ArrayList<Solution>();
        long zstVorher =System.currentTimeMillis();
        long zstNacher;

        myHecToc.setProblem(form);
        int nrOfSolutions = myHecToc.solve();
        solutions = myHecToc.getSolutions();

        

        for (Solution s: solutions){
            System.out.println(s.getName());
        }

        System.out.print(nrOfSolutions);
        System.out.println(" Solutions found");
        zstNacher = System.currentTimeMillis();
        System.out.println("Laufzeit: " + ((zstNacher-zstVorher)/1000.0) + " s");

    }

    public static void main(String[] args) {
        System.out.println("Hectoc Test");



        
        //solve(Arrays.asList("0","0","0","1","0","0"));
        //solve(Arrays.asList("0","5","0","0","5","0")); //050 + 050
        //solve(Arrays.asList("4","0","0","0","2","5")); //4* + 00025
        //solve(Arrays.asList("3","5","2","2","5","2"));
        //solve(Arrays.asList("1","2","3","4","5","6"));  //1+(2+3+4)*(5+6)
        //solve(Arrays.asList("2","7","1","1","2","7"));
        solve(Arrays.asList("1","1","1","1","1","1")); //352 - 252


         

    }




}
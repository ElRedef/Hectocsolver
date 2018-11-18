package toc.hec.hectocsolver;


import java.util.ArrayList;

public class Solution {
    private String mFormula;
    private static String mProblem;

   public Solution(String formula ) {
        mFormula = formula;
    }

    public String getName() {
        return mFormula;
    }



   public static void setProblem(String p){
       mProblem = p;
   }

    public static ArrayList<Solution> getSolutions() {
        ArrayList<Solution> solutions = new ArrayList<Solution>();

        /*for (int i = 1; i <= 3; i++) {
            solutions.add(new Solution("a+b+c+2xd " ));
        }*/

        solutions.add( new Solution(mProblem));
        solutions.add( new Solution("a+b"));
        solutions.add( new Solution("1+(2+3+4)*(5+6)"));


        return solutions;
    }

}
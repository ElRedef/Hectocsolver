
package toc.hec.hectocsolver;

import java.text.*;
import java.util.*;


/**
 * Loest ein Hectoc Raetes
 */
class Hectoc{

    private ArrayList<Solution> solutions = new ArrayList<Solution>();  //hier werden die Loesungen gespeichert
    private List<String> signs = Arrays.asList( "", "+","-","*","/"); //Diese zeichen werden iteriert
    private int progress =0; //aktueller Fortschritt beim loesen

    /**
     *  Stellt ein welche Zeichen fuer die Loesung verwendet werden sollen
     * @param switch_multiplication Soll eine Multiplikation verwendet werden
     * @param switch_division Soll eine Division verwendet werden
     * @param switch_power Soll die "Hoch" Funktion verwendet werden
     * @param switch_brackets Sollen Klammern verwendet werden
     */
    public void setSolverOptions(Boolean switch_multiplication, Boolean switch_division, Boolean switch_power, Boolean switch_brackets)
    {
        signs = new ArrayList();
        signs.add("");
        signs.add("+");
        signs.add("-");

        if(switch_multiplication) signs.add("*");
        if(switch_division) signs.add("/");
    }

    /**
     *
     * @param switch_filter_brackets  Filtert Klammern raus die keine neue Lösung bilden
     * @param switch_filter_trivials  Filtert Lösungen die sich "trivial" aus anderen ergeben
     */
    public void setFilterOptions(Boolean switch_filter_brackets,Boolean switch_filter_trivials){

    }


    /**
     *  Gibt die Lösungen zurück. 
      * @return Alle bekannten Lösungen
     */
   public ArrayList<Solution> getSolutions(){
       return solutions;
   }

    /**
     *  Gibt den aktuellen Fortschritt beim loesen zurueck
     * @return Fortschritt in Prozent
     */
    public int getProgress(){
        double maxval = 3150;

        double retval = 100.0 *(double) progress;
        retval = retval / maxval;

        return (int) retval;
    }


   private String formatProposal(List<String> a,List<String> s){
 
        String out = new String();

        for(int i =0;i<5;i++){
            out = out + a.get(i);
            if(s.get(i)!=""){
                out = out +" " +s.get(i)+ " ";
            }
        }
        out = out + a.get(5);
        return out;
    }


   private int  solveProposal(List<String> a,List<String> s, Double[] ret_val){
        List<String> f = new ArrayList();
        Formula form = new Formula();

        f.add(a.get(0));
        f.add(s.get(0));
        
        f.add(a.get(1));
        f.add(s.get(1));
        
        f.add(a.get(2));
        f.add(s.get(2));

        f.add(a.get(3));
        f.add(s.get(3));

        f.add(a.get(4));
        f.add(s.get(4));

        f.add(a.get(5));

        form.set_formula(f);
        int ret = form.solve();

        if (ret ==0){
            ret_val[0] = form.get_result();
            return 0;
        }
        else{
            return ret;
        }
   }


   public int solve(List<String> problem){
       solutions.clear();
       Double ret_val[] = new Double[1];
 
       List<String> proposal = Arrays.asList( "", "","","","");
 
        for(String s0: signs){
            proposal.set(0, s0);
            for(String s1: signs){
                proposal.set(1, s1);
                for(String s2: signs){
                    proposal.set(2, s2);
                    for(String s3: signs){
                        proposal.set(3, s3);
                        for(String s4: signs){
                            proposal.set(4, s4);
                            int ret = solveProposal(problem, proposal,ret_val);
                            try {
                                Thread.sleep(1);
                            } catch (InterruptedException e) {}

                            progress++;

                            if(ret == 0){
                                if (ret_val[0]==100.0){
                                    String s = formatProposal(problem, proposal);
                                    solutions.add( new Solution(s));
                                    //System.out.println(s);
                                }
                            }
                        }
                    }
                }
            }
        }
       return solutions.size();
   }


}
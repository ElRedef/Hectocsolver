
package toc.hec.hectocsolver;

import java.util.*;



/**
 * Loest ein Hectoc Raetsel
 */
class Hectoc extends  Thread
{

    private ArrayList<Solution> solutions = new ArrayList<Solution>();  //hier werden die Loesungen gespeichert
    private List<String> signs; //Diese zeichen werden interiert
    private List<List> bracket_list_o = new ArrayList<List>();  // alle Moeglichkeiten offener Klammern
    private List<List> bracket_list_c = new ArrayList<List>();  //alle Moeglichkeiten geschlossener Klammern
    private int tries = 0; //Anzahl durchgefuerhter Versuche
    private Boolean use_brackets;
    private Boolean isRunning;
    private List<String> problem;


    public Hectoc()
    {
        build_bracket_list();

    }

    public void setProblem(List<String> prob){
        problem = prob;
    }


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
        if(switch_power) signs.add("^");

        use_brackets = switch_brackets;

    }


    /**
     *  Gibt die Loesungen zuroeck.
      * @return Alle bekannten Loesungen
     */
   public ArrayList<Solution> getSolutions(){
       return solutions;
   }

    /**
     *  Gibt den aktuellen Fortschritt beim loesen zurueck
     * @return Fortschritt in Prozent
     */
    public int getProgress(){
        double maxval = Math.pow(signs.size(),5);

        double retval = 100.0 *(double) tries;
        retval = retval / maxval;

        if ( retval > 99.0) retval = 99.0;
        if(isRunning) return (int) retval;
        else return 100;
    }

   
/***********************************************************************************************************
 * 
 * LIST MIT SINNVOLLEN KLAMMERN BAUEN
 * 
 ***********************************************************************************************************/
   public void build_bracket_list()
   {
        List<String> o,c;
        int i =0;
        //List<String> a = Arrays.asList("0","0","0","1","0","0");
        //List<String> s = Arrays.asList("+","+","+","+","+","+");

        List<String> so = Arrays.asList("","(");
        List<String> sc = Arrays.asList("",")");

        String    o5 = "";  // am Schluss offen macht keinen sinn
        String    c0 = "";  // am Anfang geschlossen macht keinen Sinn

        for (String o0 :so) {
            for (String o1 : so) {
                for (String o2 : so) {
                    for (String o3 : so) {
                        for (String o4 : so) {
                            //for (String o5 : so) {
                                //for (String : in sc) {
                                    for (String c1 : sc) {
                                        for (String c2 : sc) {
                                            for (String c3 : sc) {
                                                for (String c4 : sc) {
                                                    for (String c5 : sc) {
                                                        i++;
                                                       
                                                        o =  Arrays.asList(o0,o1,o2,o3,o4,o5);
                                                        c =  Arrays.asList(c0,c1,c2,c3,c4,c5);
                                                        //printFormula(a, s, o, c);
                                                        if (check_brackets(o,c) == 0)
                                                        {
                                                            bracket_list_o.add(o);
                                                            bracket_list_c.add(c);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                        }
                    }
                }
            }
        }    

        //System.out.println("Number of sucesfull solutions:" + bracket_list_c.size());
        //System.out.println("Number of tries:" +i);

   }// public void build_bracket_list()



   int check_brackets(List<String>o , List<String> c)
   {
    //Ueberprueft ob die klammern korrekt gesetzt sind.    

        int oc =0;
        int cc = 0;
        int o_count = 0;
        int c_count =0;

        for (int i=0;i<o.size();i++){
            //offene /geschlossene Zahelen
            if (o.get(i) == "(") o_count ++;
            if (c.get(i) == ")") c_count ++;


            //Filtern wenn eine Klammer nur um eine Zahl herum ist
            if (o.get(i) == "("){  
                if (c.get(i) == ")"){
                    return 2;
                }
            }

            //Schauen ob an einer position in der formel mehr Klammern geschlossen wurden als offen sind
            if (o.get(i) == "(") oc = oc+1;
            if (c.get(i) == ")") cc = cc+1;
            if (cc > oc){
                 return 3;
            }
        }

        //gleich viele offene wie geschlossene Klammern
        if (o_count != c_count) {
            return 1;
        }

        return 0;
   }





  /***********************************************************************************************************
 * 
 * HELFERLEIN
 * 
 ***********************************************************************************************************/
    public void printFormula(List<String>a , List<String> s,List<String>o , List<String> c){
   
    /*       if o is None:
               o = ["","","","","",""]
   
           if c is None:
               c = ["","","","","",""]*/
   
        List<String> f = get_formula_from_bracket(a,s,o,c);

        String out = " ";
        for (String ch : f){
            out = out + ch;
        }
        System.out.println(out);
       }



/***********************************************************************************************************
 * 
 * HELFERLEIN
 * 
 ***********************************************************************************************************/
    private List<String> get_formula_from_bracket(List<String>a , List<String> s,List<String>o , List<String> c){
        List<String> f = Arrays.asList(o.get(0), a.get(0), c.get(0), s.get(0) , o.get(1), a.get(1), c.get(1) , s.get(1), o.get(2), a.get(2), c.get(2) , s.get(2) , o.get(3), a.get(3), c.get(3) , s.get(3) , o.get(4), a.get(4), c.get(4) , s.get(4) , o.get(5),a.get(5), c.get(5));
        
        List<String> f_new = new ArrayList(f); //In neue Liste kopieren damit diese modifiziert werden kann
        
        return f_new;
    }
    
    
    private int process_bracket_proposal(List<String>a , List<String> s,List<String>o , List<String> c,Double[] ret_val){
        
        Formula form = new Formula();

        List<String> f = get_formula_from_bracket(a,s,o,c);

        //System.out.println(f);
        //print(o)
        //print(c)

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


    private String formatProposal(List<String>a , List<String> s,List<String>o , List<String> c){
 
        String out = new String();

        /*for(int i =0;i<5;i++){
            out = out + a.get(i);
            if(s.get(i)!=""){
                out = out +" " +s.get(i)+ " ";
            }
        }
        out = out + a.get(5);*/

        List<String> f = get_formula_from_bracket(a, s, o, c);

        for(int i =0; i<f.size();i++)
        {
            out = out + f.get(i);

        }

        return out;
    }


     /**
     * Fuegt eine neue Loesung der Liste hinzu
     * @param a Zahlen
     * @param s Zeichen
     * @param o Offene Klammern
     * @param c Geschlossene Klammern
     */
    private void addSolution(List<String>a , List<String> s,List<String>o , List<String> c)  {
        //printFormula(a,s,o,c);
        String sol = formatProposal(a,s,o,c);
        solutions.add( new Solution(sol));
    }
  


/***********************************************************************************************************
 * 
 * SOLVER
 * 
 ***********************************************************************************************************/
    private int solveProposal_brackets_no(List<String>a , List<String> s)
    {
        List<String> o = Arrays.asList("","","","","","");
        List<String> c = Arrays.asList("","","","","","");
        Double ret_val[] = new Double[1];
        ret_val[0] = 0.0;
        int ret = 0;

        ret = process_bracket_proposal(a,s,o,c,ret_val);
        if ((ret == 0 ) & (ret_val[0] == 100)){
            addSolution(a, s, o, c);
        }
        return ret;

    }


    private int solveProposal_brackets_fast(List<String>a , List<String> s){
        Double ret_val[] = new Double[1];
        ret_val[0] = 0.0;
        int ret = 0;
        int i;
    
        //for i in range(0,len(self.bracket_list_o)): # Alle Klammerkombinationen durchprobieren
        for (i = 0 ; i< bracket_list_o.size(); i++)
        {

            ret = process_bracket_proposal(a,s,bracket_list_o.get(i),bracket_list_c.get(i),ret_val);
            if ((ret == 0 ) & (ret_val[0] == 100)){
                addSolution(a,s,bracket_list_o.get(i),bracket_list_c.get(i));
                return 0;
            }
          
        }
        return 1;

    }



   


    public int solve(){
        solutions.clear();
        isRunning = true;
        //Double ret_val[] = new Double[1];
  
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
                                tries = tries +1;
                                if(use_brackets){
                                    solveProposal_brackets_fast(problem, proposal);
                                }
                                else{
                                    solveProposal_brackets_no(problem, proposal);
                                }
                         }
                     }
                 }
             }
         }
         isRunning = false;
        //System.out.println("Versuche: "+ Integer.toString(tries));
        return solutions.size();
    }





    /***********************************************************************************************************
     *
     * Vorbereitungen ParallelProzessing
     *
     ***********************************************************************************************************/

    public void run(){
        solve();
    }

    private String mySingleSign;

    public void setSingleSign(String SingleSign){
        mySingleSign = SingleSign;
    }





    public void start_solver(List<String> problem){
        solutions.clear();
        isRunning = true;
        for(String s0: signs) {
            solve_one(s0, problem);
        }
        isRunning = false;
    }



    public void solve_one(String s0, List<String> problem){
        solutions.clear();
        isRunning = true;
        //Double ret_val[] = new Double[1];

        List<String> proposal = Arrays.asList( "", "","","","");

        //for(String s0: signs){
            proposal.set(0, s0);
            for(String s1: signs){
                proposal.set(1, s1);
                for(String s2: signs){
                    proposal.set(2, s2);
                    for(String s3: signs){
                        proposal.set(3, s3);
                        for(String s4: signs){
                            proposal.set(4, s4);
                            tries = tries +1;
                            if(use_brackets){
                                solveProposal_brackets_fast(problem, proposal);
                            }
                            else{
                                solveProposal_brackets_no(problem, proposal);
                            }
                        }
                    }
                }
            }
        //}
        isRunning = false;
        //System.out.println("Versuche: "+ Integer.toString(tries));
    }






    public void solve_one_old(String s0, List<String> problem){
        List<String> proposal = Arrays.asList( "", "","","","");


        proposal.set(0, s0);
        for(String s1: signs){
            proposal.set(1, s1);
            for(String s2: signs){
                proposal.set(2, s2);
                for(String s3: signs){
                    proposal.set(3, s3);
                    for(String s4: signs){
                        proposal.set(4, s4);
                        tries = tries +1;
                        if(use_brackets){
                            solveProposal_brackets_fast(problem, proposal);
                        }
                        else{
                            solveProposal_brackets_no(problem, proposal);
                        }
                    }
                }
            }
        }

    }


}






















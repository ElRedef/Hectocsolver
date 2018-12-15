
package toc.hec.hectocsolver;


import java.text.*;
import java.util.*;



public class Formula{

    private List<String> f; //die Formel die geloest werden soll
    private double result;

    public void set_formula(List<String> form){
        f = form;
    }


    public double get_result(){
        return result;
    }   
 
    
    private void addition(){
        double e =0;
        int ps, po1,po2;

        while(f.contains("+")){
            ps = f.indexOf("+");
            po1 = ps-1; // Position des ersten operanden
            po2 = ps+1; // Position des zweiten operanden
            e = Double.parseDouble(f.get(po1)) + Double.parseDouble(f.get(po2));
            f.remove(po2);
            f.remove(ps);
            f.set(po1, Double.toString(e));
        }
    }

   
    private void subtraction(){
        double e =0;
        int ps, po2;

        while(f.contains("-")){
            ps = f.indexOf("-");
            po2 = ps+1; // Position des zweiten operanden
            e = -1*Double.parseDouble(f.get(po2)) ;
            f.set(ps,"+");
            f.set(po2, Double.toString(e));
        }
    }


    private void multiplication(){
        double e =0;
        int ps, po1,po2;

        while(f.contains("*")){
            ps = f.indexOf("*");
            po1 = ps-1; // Position des ersten operanden
            po2 = ps+1; // Position des zweiten operanden
            e = Double.parseDouble(f.get(po1)) * Double.parseDouble(f.get(po2));
            f.remove(po2);
            f.remove(ps);
            f.set(po1, Double.toString(e));
        }
    }


    private int power(){
        double e =0;
        int ps, po1,po2;

        while(f.contains("^")){
            ps = f.indexOf("^");
            po1 = ps-1; // Position des ersten operanden
            po2 = ps+1; // Position des zweiten operanden
            if ((Double.parseDouble(f.get(po1)) ==0 ) & (Double.parseDouble(f.get(po2))<0))   return 1;
            e = Math.pow(Double.parseDouble(f.get(po1)) , Double.parseDouble(f.get(po2)));

            if (Double.isNaN(e)) return 3; 
        
            
            f.remove(po2);
            f.remove(ps);
            f.set(po1, Double.toString(e));
        }

        return 0;
    }

    private int division(){
        double e =0;
        int ps, po2;

        while(f.contains("/")){
            ps = f.indexOf("/");
            po2 = ps+1; // Position des zweiten operanden
            if(Double.parseDouble(f.get(po2))!=0){
                e = 1/Double.parseDouble(f.get(po2)) ;
            }
            else{
                return 1;
            }
            
            f.set(ps,"*");
            f.set(po2, Double.toString(e));
        }
        return 0;
    }


    private int solve_brackets_nested()
    {
        double e =0;
        int po=0,pc=0;
        Formula form = new Formula();

        while(f.contains("("))
        {

            int nPo = 0; // Anzahl offener Klammern
            int nPc = 0; // Anzahl geschlossener Klammern

            for (int i=0; i<f.size(); i++){ //die aktuelle Formel durchgehen 
                String c = f.get(i);
        
                if (c == "("){
                    nPo = nPo + 1;
                    if (nPo == 1)  po = i; //  erste offene Klammer ist der Start
                }        
                if (c == ")"){
                    nPc = nPc + 1;
                    if (nPc == nPo){ //Wenn Anzahl offene und und geschlossene gleich 
                        pc = i ;  // haben wir das ende gefunden
                        break;
                    }
                }
            }

            List<String> f_new = new ArrayList(f.subList(po+1, pc));
            //System.out.println(f_new);

    
            form.set_formula(f_new);
            e = form.solve(); // neue Formel rekursic loesen

            if (e == 0){ //Wenn loesen der inneren Klammer geklappt hat
                
                f.set(po,Double.toString(form.get_result()));  // Klammer auf mit Ergbnis ueberschrieben
                
                for (int i=pc; i>po; i--){ //Den Rest der Klammer löschen
                    f.remove(i);
                }
            }
            else return 1;
        
        }//while(f.contains("(")){
        return 0;


    }//private int solve_brackets_nested(){


    private void preprozes(){
        double e =0;
        int ps, po1,po2;

        while(f.contains("")){
            ps = f.indexOf("");
            po1 = ps-1; // Position des ersten operanden
            po2 = ps+1; // Position des zweiten operanden

            /*if (ps ==0) {
                f.remove(ps);
                continue;
            }*/

            try{
                e = Double.parseDouble(f.get(po1))*10 + Double.parseDouble(f.get(po2));
                f.remove(po2);
                f.remove(ps);
                f.set(po1, Double.toString(e));
            }
            catch(Exception except){
                f.remove(ps);

            }
        }
    }


    public int solve(){
        int ret;
        
        preprozes();

        ret = solve_brackets_nested() ;
        if (ret != 0) return ret;

        ret = power();
        if (ret != 0) return ret;


        if(division()!=0){
            return 2;
        }
        
        multiplication();
        subtraction();
        addition();
     
        if(f.size()==1){
            result = Double.parseDouble(f.get(0));
            return 0;
        }
        else {
            return 1;
        }
      
    }//solve

     

}


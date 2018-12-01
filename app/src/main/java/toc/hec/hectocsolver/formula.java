
package toc.hec.hectocsolver;


import java.text.*;
import java.util.*;



public class Formula{

    private List<String> f; //die Fermel die geloest werden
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


    private void preprozes(){
        double e =0;
        int ps, po1,po2;

        while(f.contains("")){
            ps = f.indexOf("");
            po1 = ps-1; // Position des ersten operanden
            po2 = ps+1; // Position des zweiten operanden
            e = Double.parseDouble(f.get(po1))*10 + Double.parseDouble(f.get(po2));
            f.remove(po2);
            f.remove(ps);
            f.set(po1, Double.toString(e));
        }
    }


    public int solve(){

        preprozes();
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
      
    }

     

}


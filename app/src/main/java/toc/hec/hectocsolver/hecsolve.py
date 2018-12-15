import formula
import time

print ("Hec-solve 0.0.1")


class hecSolve:

    form = formula.formula()
    bracket_list_o = []
    bracket_list_c = []


    def __init__(self):
        self.tries =0
        self.succesfull_tries = 0
        self.solutions = 0
        self.build_bracket_list()


    def build_bracket_list(self):
        i=0

        so = ["","("]
        sc = ["",")"]

        o5 = ""  # am Schluss offen macht keinen sinn
        c0 = ""  # am Anfang geschlossen macht keinen Sinn

        for o0 in so:
            for o1 in so:
                for o2 in so:
                    for o3 in so:
                        for o4 in so:
                            #for o5 in so:
                                #for c0 in sc:
                                    for c1 in sc:
                                        for c2 in sc:
                                            for c3 in sc:
                                                for c4 in sc:
                                                    for c5 in sc:
                                                        o = [o0,o1,o2,o3,o4,o5]
                                                        c = [c0,c1,c2,c3,c4,c5] 
                                                        i=i+1
                                                        if self.check_brackets(o,c) == 0:
                                                            
                                                            self.bracket_list_o.append(o)
                                                            self.bracket_list_c.append(c)
        print(i)
 
  
    
##############################################################################################################
#
#   AUSGEBEN
#
#
#
###############################################################################################################
    def printFormula(self,a,s,o,c):

        if o is None:
            o = ["","","","","",""]

        if c is None:
            c = ["","","","","",""]

        f = self.get_formula_from_bracket(a,s,o,c)

        s = " "
        for c in f:
            s = s + str(c)
        print(s)



##############################################################################################################
#
#   HELFELEIN
#
#
#
###############################################################################################################
    def get_formula_from_bracket(self,a,s,o,c):
        f =  [o[0], a[0], c[0], s[0] , o[1], a[1], c[1] , s[1], o[2], a[2], c[2] , s[2] , o[3], a[3], c[3] , s[3] , o[4], a[4], c[4] , s[4] , o[5],a[5], c[5]]
        return f
        

   
    def process_bracket_proposal(self,a,s,o,c):
        ret_val = 0

        self.succesfull_tries = self.succesfull_tries +1

        f = self.get_formula_from_bracket(a,s,o,c)

        #print(f)
        #print(o)
        #print(c)

        self.form.set_formula(f)
        ret_val = self.form.solve()

        return ret_val



    def check_brackets(self,o,c):
        #Ueberprueft ob die klammern korrekt gesetzt sind.    

          #gleich viele offene wie geschlossene Klammern
        if o.count("(") != c.count(")"): return 1
        oc = cc = 0

        for i in range(0,5):
            #Filtern wenn eine Klammer nur um eine Zahl herum ist
            if o[i] == "(":  
                if c[i] == ")":
                    return 2
            #Schauen ob an einer position in der formel mehr Klammern geschlossen wurden als offen sind
            if o[i] == "(": oc = oc+1
            if c[i] == ")": cc = cc+1
            if cc > oc:
                return 3
        return 0



##############################################################################################################
#
#   SOLVE PROPOSAL
#   Mehrere Optionen
#
###############################################################################################################
    def solveProposal_brackets_no(self,a,s):
        #f =  [a[0] , s[0] , a[1] , s[1], a[2] , s[2] , a[3] , s[3] , a[4] , s[4] , a[5]]
        #self.form.set_formula(f)
        #x = self.form.solve()
        #if x == 100:
        #    self.printFormula(a,s,None,None)
        #return x

        o = c = ["","","","","",""]
        ret_val = 0.0
            
        self.tries = self.tries +1 
        (ret, ret_val) = self.process_bracket_proposal(a,s,o,c)
        if (ret == 0 ) & (ret_val == 100):
            self.printFormula(a,s,o,c) 
            self.solutions = self.solutions +1 


    def solveProposal_brackets(self,a,s):
        ret_val = 0.0

        so = ["","("] # Diese Zeichen kann eine offene Klammer annehmen
        sc = ["",")"] # Diese Zeichen kann eine geschlossene klammer annehmen

        o5 = ""  # am Schluss offen macht keinen sinn
        c0 = ""  # am Anfang geschlossen macht keinen Sinn

        for o0 in so:
            for o1 in so:
                for o2 in so:
                    for o3 in so:
                        for o4 in so:
                            #for o5 in so:
                                #for c0 in sc:
                                    for c1 in sc:
                                        for c2 in sc:
                                            for c3 in sc:
                                                for c4 in sc:
                                                    for c5 in sc:
                                                        o = [o0,o1,o2,o3,o4,o5]
                                                        c = [c0,c1,c2,c3,c4,c5] 
                                                        self.tries = self.tries +1 
                                                        ret = self.check_brackets(o,c) 
                                                        if ret == 0:
                                                            (ret, ret_val) = self.process_bracket_proposal(a,s,o,c)
                                                            if (ret == 0 ) & (ret_val == 100):
                                                                self.printFormula(a,s,o,c) 
                                                                self.solutions = self.solutions +1 



    def solveProposal_brackets_fast(self,a,s):
        
        ret_val = 0.0
        #self.printFormula(a,s,None,None) 
    
        for i in range(0,len(self.bracket_list_o)): # Alle Klammerkombinationen durchprobieren
            self.tries = self.tries +1 
            (ret, ret_val) = self.process_bracket_proposal(a,s,self.bracket_list_o[i],self.bracket_list_c[i])
            if (ret == 0 ) & (ret_val == 100):
                self.printFormula(a,s,self.bracket_list_o[i],self.bracket_list_c[i]) 
                self.solutions = self.solutions +1 
                return

                                                        


##############################################################################################################
#
#   SOLVE HECTOC
#
###############################################################################################################                
    def solveHectoc(self,problem):
        self.tries=0
        self.succesfull_tries=0
        self.solutions=0
        
        print("--------------------------------")
        print ("Solving " + str(problem))

        signs = ["", "+","-","*","/","^"]
        solution = ["+","+","+","+","+"]

        start = time.time()
        for s0 in signs:
            solution[0]= s0
            for s1 in signs:
                solution[1]= s1
                for s2 in signs:
                    solution[2]= s2
                    for s3 in signs:
                        solution[3]= s3
                        for s4 in signs:
                            solution[4]= s4
                            self.solveProposal_brackets_fast(problem,solution) 
        
        ende = time.time()

        print("--------------------------------")
        print('Laufzeit: {:5.3f}s'.format(ende-start))
        print("tries: " + str(self.tries))
        print("succesfull tries: " + str(self.succesfull_tries))
        print("Solutions: " + str(self.solutions))



##############################################################################################################
#
#   MAIN
#
###############################################################################################################  
if __name__ == '__main__':

    solver = hecSolve()

    

    #solver.solveHectoc([0,0,0,1,0,0]) # 000100
    #solver.solveHectoc([0,5,0,0,5,0]) # 050 + 050 
    #solver.solveHectoc([4,0,0,0,2,5])  # 4 * 00025 
    #solver.solveHectoc([3,5,2,2,5,2])  # 352-252
    #solver.solveHectoc([1,2,3,4,5,6])
    #solver.solveHectoc([2,7,1,1,2,7])  #pow(2,7)-(1+1+2)*7
    solver.solveHectoc([1,1,1,1,1,1]) 



    #solver.solveProposal_brackets_fast([2,7,1,1,2,7],["+","-","","^","/"])

   


######################################
#TODO
#####################################
# Fuehrende Nullen und +-0 am Schluss aussortieren
# 0 * 0 aussortieren
# M *1  / 1 aussortieren
# ? Wenn klammer von Anfang bis Ende: aussortieren. Ist das schon weg ?
# verschachtelte Klammern ausprobieren?

    




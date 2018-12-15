import unittest

class formula:

    

    def set_formula(self,formula):
        self.f = formula
    
    def solve_addition(self):
        e = 0
        while "+" in self.f:
            ps = self.f.index("+") # Position des zeichens
            po1 = ps-1 # Position des ersten operanden
            po2 = ps+1 # Position des zweiten operanden
            e = float(self.f[po1]) + float(self.f[po2])
            self.f.pop(po2)
            self.f.pop(ps)
            self.f[po1]= e


    def solve_multiplication(self):
        e = 0
        while "*" in self.f:
            ps = self.f.index("*") # Position des zeichens
            po1 = ps-1 # Position des ersten operanden
            po2 = ps+1 # Position des zweiten operanden
            e = float(self.f[po1]) * float(self.f[po2])
            self.f.pop(po2)
            self.f.pop(ps)
            self.f[po1]= e


    def solve_division(self):
        e = 0
        while "/" in self.f:
            ps = self.f.index("/") # Position des zeichens
            #po1 = ps-1 # Position des ersten operanden
            po2 = ps+1 # Position des zweiten operanden
            if float(self.f[po2]) != 0:
                e =   1 / float(self.f[po2])
            else:
                return 1
            self.f[ps] = "*"
            self.f[po2]= e
        return 0 


    def solve_subtraction(self):
        e = 0
        while "-" in self.f:
            ps = self.f.index("-") # Position des zeichens
            #po1 = ps-1 # Position des ersten operanden
            po2 = ps+1 # Position des zweiten operanden
            e = -1 * float(self.f[po2])
            self.f[ps] = "+"
            self.f[po2]= e


    def solve_power(self):
        e = 0
        while "^" in self.f:
            ps = self.f.index("^") # Position des zeichens
            po1 = ps-1 # Position des ersten operanden
            po2 = ps+1 # Position des zweiten operanden
            if (float(self.f[po1])==0) & (float(self.f[po2]) < 0):  # Null hoch negative Zahl abfangen
                return 1

            # negative Zahlen duerfen keinen Nicht-Ganzzahligen Exponenten haben
        # 
                
            try:    
                e = pow(float(self.f[po1]) , float(self.f[po2]))
            except:
                return 2

     
            if isinstance(e, complex):
                return 3
            self.f.pop(po2)
            self.f.pop(ps)
            self.f[po1]= e
        return 0


    def solve_preprozess(self): # entfernt führende Nullen
        e = 0
        while "" in self.f:
            ps = self.f.index("") # Position des zeichens
            po1 = ps-1 # Position des ersten operanden
            po2 = ps+1 # Position des zweiten operanden

            try: # wenn beides zahlen sind dann zusammenfassen
                e = float(self.f[po1])*10 + float(self.f[po2])
                self.f.pop(po2)
                self.f.pop(ps)
                self.f[po1]= e
            except: # wenn kein Zahlen dann Leerzeichen entfernen
                self.f.pop(ps)

 


    def solve_brackets_nested(self):
        form = formula()
        while "(" in self.f:
            nPo = 0 # Anzahl offener Klammern
            nPc = 0 # Anzahl geschlossener Klammern

            for i in range(0,len(self.f)): # die aktuelle Formel durchgehen
                c = self.f[i]
                if c == "(":
                    nPo = nPo + 1
                    if nPo == 1: #erste offene Klammer ist der Start
                        po = i
                if c == ")":
                    nPc = nPc + 1
                    if nPc == nPo: #Wenn Anzahl offene und und geschlossene gleich 
                        pc = i   # haben wir das ende gefunden
                        break

            f_new = self.f[po+1:pc] # das innere der Klammer extrahieren
            #print(f_new)

            form.set_formula(f_new)
            e = form.solve() # neue Formel rekursic loesen

            if e[0] == 0: #Wenn loesen der inneren Klammer geklappt hat
                self.f[po] = e[1]  # Klammer auf mit Ergbnis ueberschrieben
                for i in range(pc,po,-1): # Den Rest loeschen
                    self.f.pop(i)
            else:
                return 1
        return 0
 

    def solve(self):

        #print (self.f)
        self.solve_preprozess()
       
        ret = self.solve_brackets_nested() 
        if ret != 0:
            return (ret,0)

        ret = self.solve_power()
        if ret != 0:
            return (ret,0)
            
        ret = self.solve_division()
        if ret != 0:
            return (ret,0)


        self.solve_multiplication()
        self.solve_subtraction()
        self.solve_addition()

        if len(self.f)==1:
            return (0,self.f[0])
        else:
            return (1,0)
        



class TestCases(unittest.TestCase):
   
 
    def problem2formula(self,problem,formula):
        a = problem
        s = formula
        result_string =  [a[0] , s[0] , a[1] , s[1], a[2] , s[2] , a[3] , s[3] , a[4] , s[4] , a[5]]
        return result_string


    def setUp(self):
        pass
 
    def test_addition_subtraction(self):
        form = formula()

        #problem1 = [1,2,3,4,5,6]
        #signs = ["+", "+","+","+","+"]
        #f = self.problem2formula(problem1,signs)
        #form.set_formula(f))
        #self.assertEqual(form.solve(),21)

        f = [1,"+",2,"+",3,"+",4,"+",5,"+",7]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,22))

        f = [1,"-",2,"+",3,"+",4,"+",5,"-",7]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,4))

        f = [100,"-",2,"-",2,"-",4,"-",10,"-",2]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,80))

        f = [0,"-",2,"-",2,"-",4,"-",10,"-",2]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,-20))


    def test_combine(self):
        form = formula()

        f = [1,"",2,"+",3,"+",4,"+",5,"+",7]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,31))

        f = [0,"",0,"",0,"",1,"",0,"",0]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,100))

        f = [0,"",5,"",0,"+",0,"",5,"",0]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,100))

        f = ['', 1, '', '', '', 2, '', '', '', 3, '', '', '', 4, '', '', '', 5, '', '', '', 6, '']
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,123456))



    def test_multiplication_division(self):
        form = formula()

        f = [1,"*",2,"+",3,"+",4,"*",5,"+",7]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,32))

        f = [10,"*",2,"-",3,"*",4,"*",5,"/",4]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,5))

        f = [10,"/","0"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(1,0))

    def test_bracket(self):
        form = formula()

        f = [1,"*","(",3,"+",4,")","*",5]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,35))

        f = [2,"*","(",3,"+",4,")","*",5]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,70))

        f = [2,"*","(",3,"+",4,")","+","(",5,"-",2,")","*","2"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,20))

        f = ["(",3,"+",4,")","*","(",5,"-",2,")"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,21))

        f = ["(",5,"+",4,")","/","(",5,"-",2,")"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,3))

        f = ["3","","+","",4,"","-",7.0]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,0))

       
    def test_wrong_bracket(self):
        form = formula()
       
        f = [1,"*","(",3,"+",4,")",5]
        form.set_formula(f)
        self.assertEqual(form.solve(),(1,0))


        #1*(2+3)*(4*5)6
        f = ["1","*","(","2","+","3",")","*","(","4","*","5",")","6",]
        form.set_formula(f)
        self.assertEqual(form.solve(),(1,0))


        f = ['(', 1, '', '', '(', 2, '', '', '(', 3, '', '', '', 4, ')', '', '', 5, ')', '+', '', 6, ')']
        form.set_formula(f)
        self.assertEqual(form.solve(),(1,0))


    def test_nested_bracket(self):
        form = formula()

        f = ["(","(",5,"+",4,")","*","(",6,"-",2,")",")","/","(",2,"+",4,")"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,6))

        #(((2+3)*(4+5)))*3+2*(4+5) =  153
        f = ["(","(","(","2","+","3",")","*","(","4","+","5",")",")",")","*","3","+","2","*","(","4","+","5",")"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,153))


    def test_power(self):
        form = formula()

        f = ["3","^","2"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,9))

        f = ["3","*","2","^","4"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,48))

        f = ["(", "3","*","2",")", "^","4"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,1296))

        f = ["(", "3","*","2",")", "^","4","-","3","*","2","^","4"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(0,1248))

        #Test Null hoch negative Zahl
        f = ["0","^","-2"]
        form.set_formula(f)
        self.assertEqual(form.solve(),(1,0))

        f = ['', 2, '', '+', '(', 7, '', '-', '', 1, '', '', '', 1, ')', '^', '(', 2, '', '/', '', 7, ')']
        form.set_formula(f)
        self.assertEqual(form.solve(),(3,0))


if __name__ == '__main__':
    #munittest.main()


    suite = unittest.TestSuite()
    suite.addTest(TestCases("test_addition_subtraction"))
    suite.addTest(TestCases("test_combine"))
    suite.addTest(TestCases("test_multiplication_division"))
    suite.addTest(TestCases("test_bracket"))
    suite.addTest(TestCases("test_wrong_bracket"))
    suite.addTest(TestCases("test_nested_bracket"))
    suite.addTest(TestCases("test_power"))
    runner = unittest.TextTestRunner()
    runner.run(suite)



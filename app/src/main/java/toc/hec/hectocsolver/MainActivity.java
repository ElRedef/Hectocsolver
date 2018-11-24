package toc.hec.hectocsolver;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ArrayList<Solution> solutions;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        final PinEntryEditText txtPinEntry =  findViewById(R.id.NumberInput);
        txtPinEntry.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() == 6) {
                    //Text (Toast) ausgeben
                    String text = "Searching Solution for ";
                    text = text + s;
                    Toast.makeText(MainActivity.this, text, Toast.LENGTH_SHORT).show();

                    //Array aus Text generieren
                    //List<String> problem = Arrays.asList("0", "5", "0", "0", "5", "0");
                    //List<String> problem = Arrays.asList();


                    String s1 = String.valueOf(s.charAt(0));
                    String s2 = String.valueOf(s.charAt(1));
                    String s3 = String.valueOf(s.charAt(2));
                    String s4 = String.valueOf(s.charAt(3));
                    String s5 = String.valueOf(s.charAt(4));
                    String s6 = String.valueOf(s.charAt(5));

                    List<String> problem = Arrays.asList(s1,s2,s3,s4,s5,s6);

                    /*for (int i = 0, n = s.length(); i < n; i++) {
                        char c = s.charAt(i);
                        String insert = String.valueOf(c);
                        problem.add("0");


                    }*/

                    //Loesen
                    Hectoc myHecToc = new Hectoc();
                    ArrayList<Solution> solutions = new ArrayList<Solution>();
                    int nrOfSolutions = myHecToc.solve(problem);
                    solutions = myHecToc.getSolutions();

                    //Anzeigen
                    RecyclerView rvSolutions = (RecyclerView) findViewById(R.id.rvSolutions);
                    SolutionsAdapter adapter = new SolutionsAdapter(solutions);
                    rvSolutions.setAdapter(adapter);

                }
            }
        });

        //Recyvlerview im Layout finden
        RecyclerView rvSolutions = (RecyclerView) findViewById(R.id.rvSolutions);

        // Solutions initialisieren
        ArrayList<Solution> solutions = new ArrayList<Solution>();
        /*for (int i = 1; i <= 3; i++) {
            solutions.add(new Solution("a+b+c+2xd " ));
        }
        solutions.add( new Solution("a+b"));
        solutions.add( new Solution("1+(2+3+4)*(5+6)"));*/




        //Adapter generieren und Daten übergeben
        SolutionsAdapter adapter = new SolutionsAdapter(solutions);
        //Adapter übergeben
        rvSolutions.setAdapter(adapter);
        rvSolutions.setLayoutManager(new LinearLayoutManager(this));


   }//on create
}

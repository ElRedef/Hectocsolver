package toc.hec.hectocsolver;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;

import java.util.ArrayList;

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
                    Toast.makeText(MainActivity.this, "Searching for Solution", Toast.LENGTH_SHORT).show();
                    Solution.setProblem("lalala");

                    solutions = Solution.getSolutions();

                    RecyclerView rvSolutions = (RecyclerView) findViewById(R.id.rvSolutions);

                    //Adapter generieren und Daten übergeben
                    SolutionsAdapter adapter = new SolutionsAdapter(solutions);
                    //Adapter übergeben
                    rvSolutions.setAdapter(adapter);

                }
            }
        });

        //Recyvlerview im Layout finden
        RecyclerView rvSolutions = (RecyclerView) findViewById(R.id.rvSolutions);

        // Solutions initialisieren
        /*ArrayList<Solution> solutions = new ArrayList<Solution>();
        for (int i = 1; i <= 3; i++) {
            solutions.add(new Solution("a+b+c+2xd " ));
        }
        solutions.add( new Solution("a+b"));
        solutions.add( new Solution("1+(2+3+4)*(5+6)"));*/

        solutions = Solution.getSolutions();


        //Adapter generieren und Daten übergeben
        SolutionsAdapter adapter = new SolutionsAdapter(solutions);
        //Adapter übergeben
        rvSolutions.setAdapter(adapter);
        rvSolutions.setLayoutManager(new LinearLayoutManager(this));


   }//on create
}

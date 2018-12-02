package toc.hec.hectocsolver;

import android.app.Activity;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Solution> solutions;
    private RecyclerView rvSolutions;
    private SolutionsAdapter adapter;
    private ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        final HectocEntryEditText txtHectocEntry =  findViewById(R.id.NumberInput);
        txtHectocEntry.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                solveHectoc();
            }
        });

        //Recyvlerview im Layout finden
        rvSolutions =  findViewById(R.id.rvSolutions);

        //ProgressBar im Layout finden
        progressBar = findViewById(R.id.progress);

        // Solutions initialisieren
        solutions = new ArrayList<>();

        //Adapter generieren und Daten übergeben
        adapter = new SolutionsAdapter(solutions);

        //Adapter übergeben
        rvSolutions.setAdapter(adapter);
        rvSolutions.setLayoutManager(new LinearLayoutManager(this));



   }//on create

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }


    private void solveHectoc() {
        final HectocEntryEditText txtHectocEntry =  findViewById(R.id.NumberInput);
        final Editable s = txtHectocEntry.getText();

        //Keyboard schliessen
        hideKeyboard(this);

        if (s.length() == 6) {

            //Worker Thread anöegen und starten
            new Thread(new Runnable() {
                public void run() {

                    //Array aus Text generieren
                    String s1 = String.valueOf(s.charAt(0));
                    String s2 = String.valueOf(s.charAt(1));
                    String s3 = String.valueOf(s.charAt(2));
                    String s4 = String.valueOf(s.charAt(3));
                    String s5 = String.valueOf(s.charAt(4));
                    String s6 = String.valueOf(s.charAt(5));
                    List<String> problem = Arrays.asList(s1,s2,s3,s4,s5,s6);

                    //Loesen
                    Hectoc myHecToc = new Hectoc();
                    final int nrOfSolutions = myHecToc.solve(problem);
                    solutions = myHecToc.getSolutions();


                    for(int i = 0; i< 10; i++) {
                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException e) {}

                        final int j = i+1;

                        progressBar.post(new Runnable() {
                            public void run() {
                                progressBar.setProgress(j*10);
                            }//run*/
                        });
                    }


                    rvSolutions.post(new Runnable() {
                        public void run() {
                            ///Text (Toast) ausgeben
                            String text = "";
                            text = text + String.valueOf(nrOfSolutions);
                            text = text + " solutions found for ";
                            text = text + s;
                            Toast.makeText(MainActivity.this, text, Toast.LENGTH_SHORT).show();

                            //Anzeigen
                            adapter.updateSolutions(solutions);
                        }//run*/
                    });
                }//run
            }).start();
        }//if (s.length() == 6) {

    }//solveHectoc




}//Main Activity

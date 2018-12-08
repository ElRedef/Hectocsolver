package toc.hec.hectocsolver;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * Main
 */
public class MainActivity extends AppCompatActivity
{
    private ArrayList<Solution> solutions;
    private RecyclerView rvSolutions;
    private SolutionsAdapter adapter;
    private ProgressBar progressBar;
    private HectocEntryEditText txtHectocEntry;

    /**
     * On create
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        txtHectocEntry =  findViewById(R.id.NumberInput);
        txtHectocEntry.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() == 6) {
                    solveHectoc();
                }
                else{
                    progressBar.setProgress(0);
                    solutions.clear();
                    adapter.updateSolutions(solutions);
                }

            }
        });

        //Recyvlerview im Layout finden
        rvSolutions =  findViewById(R.id.rvSolutions);

        //ProgressBar im Layout finden
        progressBar = findViewById(R.id.progress);

        // Solutions initialisieren
        solutions = new ArrayList<>();

        //Adapter generieren und Daten uebergeben
        adapter = new SolutionsAdapter(solutions);

        //Adapter uebergeben
        rvSolutions.setAdapter(adapter);
        rvSolutions.setLayoutManager(new LinearLayoutManager(this));

        PreferenceManager.setDefaultValues(this, R.xml.preferences, false);

   }//on create


    /**
     * Setzt alles auf den Anfangszustand zurueck
     */
    //
    private void clear()
    {
        progressBar.setProgress(0);
        solutions.clear();
        adapter.updateSolutions(solutions);
        txtHectocEntry.getText().clear();
    }


    /**
     *  Liest die Daten aus dem Feld, startet einen neuen Thread und loest das raetsel
     */
    private void solveHectoc()
    {
        final Editable s = txtHectocEntry.getText();

        //Keyboard schliessen
        hideKeyboard(this);

        //Settings auslesen
        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(this);
        final Boolean switch_multiplication = sharedPref.getBoolean(SettingsActivity.KEY_PREF_MULTIPLICATION_SWITCH, false);
        final Boolean switch_division = sharedPref.getBoolean(SettingsActivity.KEY_PREF_DIVISION_SWITCH, false);
        final Boolean switch_power = sharedPref.getBoolean(SettingsActivity.KEY_PREF_POWER_SWITCH, false);
        final Boolean switch_brackets = sharedPref.getBoolean(SettingsActivity.KEY_PREF_BRACKETS_SWITCH, false);
        final Boolean switch_filter_brackets = sharedPref.getBoolean(SettingsActivity.KEY_PREF_FILTERBRACKETS_SWITCH, false);
        final Boolean switch_filter_trivials = sharedPref.getBoolean(SettingsActivity.KEY_PREF_FILTERTRIVIALS_SWITCH, false);
        //Toast.makeText(this, "Multiplication: "+switch_multiplication.toString(), Toast.LENGTH_SHORT).show();
        //Toast.makeText(this, "Division: "+switch_division.toString(), Toast.LENGTH_SHORT).show();

        //Worker Thread anlegen und starten
        new Thread(new Runnable() {
            public void run()
            {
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
                myHecToc.setSolverOptions(switch_multiplication,switch_division,switch_power,switch_brackets);
                myHecToc.setFilterOptions(switch_filter_brackets,switch_filter_trivials);
                final int nrOfSolutions = myHecToc.solve(problem);
                solutions = myHecToc.getSolutions();

                //Dummy, damit das loesen etwas dauert
                for(int i = 0; i< 10; i++) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {}

                    final int j = i+1;

                    progressBar.post(new Runnable() {
                        public void run() {
                            progressBar.setProgress(j*10);
                        }//run*/
                    });
                }

                //Ergebnis schreiben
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
        }).start();  //WorkerThread start

    }//solveHectoc


    /**
     * Wird aufgerufen wenn die 3 Punkte oben angeklickt werden
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
            clear();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    /**
     *
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }


    /**
     * Keyboard ausblenden
     */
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


}//Main Activity

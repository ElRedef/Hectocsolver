package toc.hec.hectocsolver;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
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
    private boolean isRunning;
    private boolean isInterrupted;



/**************************************************************************************************
 *
 *
 * GUI
 *
 *
 *
 **************************************************************************************************/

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
        txtHectocEntry.addTextChangedListener(new TextWatcher()
        {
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

        txtHectocEntry.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              AskBeforeAbort();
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
     * Wird aufgerufen wenn ins Eingebefeld geklickt wurde
     */
    private void AskBeforeAbort()
    {
         if(isRunning) { //wenn gerade gerechnet wird abfragen ob abgebrochen werden soll
             AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
             //builder.setMessage(R.string.DoYouWantToStop);
             builder.setTitle(R.string.DoYouWantToStop);

             builder.setCancelable(false);
             builder.setPositiveButton(R.string.Yes, new DialogInterface.OnClickListener()
             {
                @Override
                 public void onClick(DialogInterface dialog, int which) {
                    Clear();
                    isInterrupted=true; //Beendet den Timer
                 }
             });

             builder.setNegativeButton(R.string.No, new DialogInterface.OnClickListener()
             {
                @Override
                 public void onClick(DialogInterface dialog, int which) {
                     //Keyboard schliessen
                     hideKeyboard(MainActivity.this);
                 }
             });

             AlertDialog alert = builder.create();
             alert.show();

         }
         else Clear();//wenn nichts laeuf alles loeschen

    }

    /**
     * Liest das Problem aus
     * @return
     */
    private List<String> getProblem() {
        //Array aus Text generieren
        final Editable s = txtHectocEntry.getText();
        String s1 = String.valueOf(s.charAt(0));
        String s2 = String.valueOf(s.charAt(1));
        String s3 = String.valueOf(s.charAt(2));
        String s4 = String.valueOf(s.charAt(3));
        String s5 = String.valueOf(s.charAt(4));
        String s6 = String.valueOf(s.charAt(5));
        return Arrays.asList(s1,s2,s3,s4,s5,s6);
    }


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


    /**
     * Loescht alles und faengt von vorne an
     */
    private void Clear()
    {
        progressBar.setProgress(0);
        solutions.clear();
        adapter.updateSolutions(solutions);
        txtHectocEntry.setText("");
    }


/**************************************************************************************************
 *
 *
 * ALLES WAS ZUM LOESEN NOTWENDIG IST
 *
 *
 *
 **************************************************************************************************/

    /**
     *  Loest das Raetsel
     */
    private void solveHectoc()
    {
        //Startzeit speichern
        final long zstVorher =System.currentTimeMillis();

        //Flags setzen
        isRunning = true;
        isInterrupted = false;

        //Keyboard schliessen
        hideKeyboard(this);

        //Settings auslesen
        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(this);
        final Boolean switch_multiplication = sharedPref.getBoolean(SettingsActivity.KEY_PREF_MULTIPLICATION_SWITCH, false);
        final Boolean switch_division = sharedPref.getBoolean(SettingsActivity.KEY_PREF_DIVISION_SWITCH, false);
        final Boolean switch_power = sharedPref.getBoolean(SettingsActivity.KEY_PREF_POWER_SWITCH, false);
        final Boolean switch_brackets = sharedPref.getBoolean(SettingsActivity.KEY_PREF_BRACKETS_SWITCH, false);

        //Problem(Zahlen) abholen
        final List<String> problem = getProblem();

        //Liste der zu verwendenten Zeichen abholen
        List<String> signs = Hectoc.getSignsFromSettings(switch_multiplication, switch_division, switch_power);

        //Parallele Solver starten
        final List<Hectoc> hectocList = new ArrayList();
        for(String sign: signs) {
            final Hectoc h = new Hectoc();
            hectocList.add(h);
            h.setSolverOptions(switch_multiplication, switch_division, switch_power, switch_brackets);
            h.setProblem(problem);
            h.setFixedSignForParallel(sign);
            h.start();  //startet den Thread parallel
        }

        //Timer fuer die Anzeige starten
        startTimerThread(zstVorher, hectocList);

    }//solveHectoc



    /**
     * Timerthread der das GUI aktualisiert
     */
    private void startTimerThread(final long zstVorher, final List<Hectoc> hectocList)
    {
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable()
        {
            @Override
            public void run() {
                if(isInterrupted){ //wenn durch einen klick ins Zahlenfeld abgebrochen wurde
                    Clear();
                    //Toast.makeText(MainActivity.this, "Stopped", Toast.LENGTH_SHORT).show();
                    return;
                }

                //Fortschritt auslesen und Durchschnitt ausrechnen
                int addedProgress=0;
                Boolean fin = true; //zeigt an ob abgebrochen werden soll
                for(Hectoc h: hectocList)
                {
                    int p = h.getProgress();
                    if(p!=100) fin=false;
                    addedProgress +=p;
                }
                final int progress =addedProgress/hectocList.size();
                final Boolean finished = fin;

                //Timer stoppen und Fortschritt auf 100% stellen
                //Ergebnisse ausgeben
                rvSolutions.post(new Runnable()
                {
                    public void run() {
                        //Progress Bar setzen
                        progressBar.setProgress(progress);

                        //Liste updaten
                        for(Hectoc h: hectocList) {
                            ArrayList<Solution> sol = h.getSolutions();
                            for( Solution s: sol) {
                                if(!solutions.contains(s)) solutions.add(s); //wenn noch nicht in Liste dann dazu fuegen
                            }
                        }
                        adapter.updateSolutions(solutions);

                        ///Text (Toast) ausgeben
                        if(finished) {
                            double runtime = (System.currentTimeMillis() - zstVorher)/1000.0;
                            FinalToast(solutions.size(), runtime);
                        }
                    }//run*/
                });//rvSolutions.post

                //wenn noch nicht fertig (=99%) dann timer nochmal starten
                if(finished!= true)  handler.postDelayed(this, 500); //in x Milisekunden erneut starten
                else isRunning = false;

            }//run (timer)
        }, 1000);
    }

    /**
     * Gibt die finale Nachricht aus
     * @param numberOfSolutions Anzahl gefundener Loesung
     * @param runtime Wie lange es gebraucht hat die Loesung zu rechnen
     */
    private void FinalToast(int numberOfSolutions, double runtime) {
        String text;

        if(numberOfSolutions==0){
            text = "Sorry, no solution found in " + runtime + " s";
        }
        else if (numberOfSolutions ==1){
            text = "One solution found in " + runtime + " s";
        }
        else {
            text = String.valueOf(numberOfSolutions) + " solutions found in " + runtime + " s";
        }
        Toast.makeText(MainActivity.this, text, Toast.LENGTH_SHORT).show();
    }





}//Main Activity

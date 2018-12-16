package toc.hec.hectocsolver;

import android.os.Bundle;
import android.support.v4.app.NavUtils;
import android.support.v7.app.ActionBar;
import android.view.MenuItem;


public class SettingsActivity extends AppCompatPreferenceActivity {
    public static final String KEY_PREF_MULTIPLICATION_SWITCH = "switch_multiplication";
    public static final String KEY_PREF_DIVISION_SWITCH = "switch_division";
    public static final String KEY_PREF_POWER_SWITCH = "switch_power";
    public static final String KEY_PREF_BRACKETS_SWITCH = "switch_brackets";
    public static final String KEY_PREF_PARALLEL_SWITCH = "switch_parallel";


    @Override
    protected void onCreate(final Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        getFragmentManager().beginTransaction().replace(android.R.id.content, new SettingsFragment()).commit();
        super.onCreate(savedInstanceState);
        setupActionBar();

    }

    private void setupActionBar() {
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            // Show the Up button in the action bar.
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public void onBackPressed() {
        NavUtils.navigateUpFromSameTask(this);
    }

    @Override
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            if (!super.onMenuItemSelected(featureId, item)) {
                NavUtils.navigateUpFromSameTask(this);
            }
            return true;
        }
        return super.onMenuItemSelected(featureId, item);
    }


}
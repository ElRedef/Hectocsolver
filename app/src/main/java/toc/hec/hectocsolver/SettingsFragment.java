package toc.hec.hectocsolver;

//https://google-developer-training.gitbooks.io/android-developer-fundamentals-course-practicals/content/en/Unit%204/92_p_adding_settings_to_an_app.html
//http://www.programmierenlernenhq.de/tutorial-android-settings-preferences-und-einstellungen/



import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.os.Bundle;
import android.preference.PreferenceFragment;
import android.support.v7.app.AppCompatActivity;
import android.preference.Preference;
import android.preference.PreferenceActivity;




/**
 * A simple {@link Fragment} subclass.
 */
public class SettingsFragment extends android.preference.PreferenceFragment {


    public SettingsFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(final Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.preferences);
    }

}

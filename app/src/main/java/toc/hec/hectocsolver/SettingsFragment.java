package toc.hec.hectocsolver;

//https://google-developer-training.gitbooks.io/android-developer-fundamentals-course-practicals/content/en/Unit%204/92_p_adding_settings_to_an_app.html
//http://www.programmierenlernenhq.de/tutorial-android-settings-preferences-und-einstellungen/



import android.os.Bundle;
import android.preference.Preference;
import android.support.v4.app.Fragment;





public class SettingsFragment extends android.preference.PreferenceFragment {




    @Override
    public void onCreate(final Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.preferences);



    }

}

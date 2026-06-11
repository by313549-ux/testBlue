package sh.cfw.utility.activities;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.Toolbar;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ParamsViewerActivity;

/* loaded from: classes.dex */
public class ParamsViewerActivity extends c {
    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(View view) {
        finish();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    @SuppressLint({"SetTextI18n"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(R.style.AppTheme);
        setContentView(R.layout.activity_params_view);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("parameters");
        String stringExtra = getIntent().getStringExtra("fileName");
        boolean booleanExtra = getIntent().getBooleanExtra("isChangelog", false);
        ((TextView) findViewById(R.id.fw_params_title)).setText(stringExtra);
        ((Button) findViewById(R.id.params_viewer_button)).setOnClickListener(new View.OnClickListener() { // from class: z6.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParamsViewerActivity.this.a0(view);
            }
        });
        W((Toolbar) findViewById(R.id.toolbar_builder));
        ((ListView) findViewById(R.id.paramsListView)).setAdapter((ListAdapter) new ArrayAdapter(this, (int) R.layout.params_listview, stringArrayExtra));
        if (booleanExtra) {
            ((TextView) findViewById(R.id.params_activity_header)).setText(R.string.fw_changelog);
        }
    }
}

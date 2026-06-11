package sh.cfw.utility.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.Toolbar;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.EnrollActivity;
import t7.a;

/* loaded from: classes.dex */
public class EnrollActivity extends c {
    private b O0;
    private Button P0;
    private boolean L0 = false;
    private boolean M0 = false;
    private boolean N0 = false;
    private final a Q0 = new a(this, this);

    private void a0() {
        if (!this.N0) {
            if (!this.M0) {
                this.Q0.D("This model is not eligible for SHFW yet! Please check back later.", true);
                return;
            } else if (!((CheckBox) findViewById(R.id.shfwagreed)).isChecked()) {
                this.Q0.D("You must read & agree first.", true);
                return;
            } else {
                this.Q0.t(true);
                c0("Thanks for enrolling!", "Thanks for trying out our new firmware! You can now install it from the Load custom menu. Make sure to configure it afterwards at the bottom of the app.", true);
            }
        } else if (this.L0) {
            c0("Cannot opt-out", "Please remove SHFW before opting out of the program! Use the Load original > DRV menu on the app's main screen.", true);
            return;
        } else {
            this.Q0.t(false);
        }
        d0();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(View view) {
        a0();
    }

    private void c0(String str, String str2, boolean z7) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setGravity(17);
        textView.setPadding(0, 50, 0, 0);
        textView.setTextSize(18.0f);
        this.O0.j(textView);
        this.O0.k(str2);
        this.O0.setCancelable(z7);
        this.O0.show();
        ((TextView) this.O0.findViewById(16908299)).setGravity(17);
    }

    private void d0() {
        boolean e8 = this.Q0.e();
        this.N0 = e8;
        if (e8) {
            this.P0.setText("Opt-Out");
            ((CheckBox) findViewById(R.id.shfwagreed)).setChecked(true);
            findViewById(R.id.shfwagreed).setEnabled(false);
            return;
        }
        this.P0.setText("Opt-In");
        ((CheckBox) findViewById(R.id.shfwagreed)).setChecked(false);
        findViewById(R.id.shfwagreed).setEnabled(true);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(R.style.AppTheme);
        setContentView(R.layout.activity_enroll);
        W((Toolbar) findViewById(R.id.toolbar_enroll));
        if (O() != null) {
            O().v("Enroll in testing");
            O().s(true);
            O().t(true);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.L0 = extras.getBoolean("usingSHFW");
            this.M0 = extras.getBoolean("eligibleSHFW");
        }
        this.O0 = new m1.b(this).a();
        Button button = (Button) findViewById(R.id.shfwenroll);
        this.P0 = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: z6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnrollActivity.this.b0(view);
            }
        });
        d0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}

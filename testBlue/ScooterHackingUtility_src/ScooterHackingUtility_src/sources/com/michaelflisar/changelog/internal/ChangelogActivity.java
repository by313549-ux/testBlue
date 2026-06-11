package com.michaelflisar.changelog.internal;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import l2.b;
import l2.f;
import l2.g;
import o2.e;
import o2.i;

/* loaded from: classes.dex */
public class ChangelogActivity extends c implements View.OnClickListener {
    private b L0;
    private e M0 = null;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i.a(this);
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        int intExtra = getIntent().getIntExtra("theme", -1);
        if (intExtra > 0) {
            setTheme(intExtra);
        }
        super.onCreate(bundle);
        setContentView(g.a_res_0x7f0d0023);
        this.L0 = (b) getIntent().getParcelableExtra("builder");
        Toolbar toolbar = (Toolbar) findViewById(f.d_res_0x7f0a02f1);
        if (!getIntent().getBooleanExtra("themeHasActionBar", false)) {
            W(toolbar);
        } else {
            toolbar.setVisibility(8);
        }
        String w7 = this.L0.w();
        if (w7 == null) {
            w7 = getString(l2.i.e_res_0x7f120044, new Object[]{l2.e.e(this)});
        }
        Button button = (Button) findViewById(f.a_res_0x7f0a008c);
        String v7 = this.L0.v();
        if (v7 != null) {
            button.setText(v7);
        }
        if (!this.L0.B()) {
            button.setVisibility(8);
        }
        button.setOnClickListener(this);
        O().v(w7);
        O().s(true);
        e eVar = new e(this, (ProgressBar) findViewById(f.b_res_0x7f0a021f), this.L0.C((RecyclerView) findViewById(f.c_res_0x7f0a0244)), this.L0);
        this.M0 = eVar;
        eVar.execute(new Void[0]);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        e eVar = this.M0;
        if (eVar != null) {
            eVar.cancel(true);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}

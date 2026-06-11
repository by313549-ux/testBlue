package b7;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.text.Html;
import java.util.ArrayList;
import java.util.Arrays;
import m1.b;
import sh.cfw.utility.R;
import t7.a;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    Context f3906a;

    /* renamed from: b  reason: collision with root package name */
    Activity f3907b;

    /* renamed from: c  reason: collision with root package name */
    a f3908c;

    public c(Activity activity, Context context) {
        this.f3906a = context;
        this.f3907b = activity;
        this.f3908c = new a(activity, context);
        if (!d()) {
            g();
        }
    }

    private void c() {
        SharedPreferences.Editor edit = this.f3906a.getSharedPreferences("disclaimer", 0).edit();
        edit.putBoolean("accepted", true);
        edit.apply();
    }

    private boolean d() {
        return this.f3906a.getSharedPreferences("disclaimer", 0).getBoolean("accepted", false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(DialogInterface dialogInterface, int i8) {
        this.f3907b.finishAffinity();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(DialogInterface dialogInterface, int i8) {
        c();
    }

    private void g() {
        String str = h(this.f3906a) ? "https://utility.cfw.sh/gplay" : "https://utility.cfw.sh/";
        new b(this.f3906a).v(this.f3906a.getResources().getDrawable(R.drawable.alert_dialog_bg)).o(this.f3906a.getResources().getString(R.string.disclaimer_title)).A(Html.fromHtml(String.format(this.f3906a.getResources().getString(R.string.disclaimer_content), str, str))).w(false).B(this.f3906a.getResources().getString(R.string.disclaimer_quit), new DialogInterface.OnClickListener() { // from class: b7.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                c.this.e(dialogInterface, i8);
            }
        }).E(this.f3906a.getResources().getString(R.string.disclaimer_agree), new DialogInterface.OnClickListener() { // from class: b7.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                c.this.f(dialogInterface, i8);
            }
        }).q();
    }

    private boolean h(Context context) {
        ArrayList arrayList = new ArrayList(Arrays.asList("com.android.vending", "com.google.android.feedback"));
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null && arrayList.contains(installerPackageName);
    }
}

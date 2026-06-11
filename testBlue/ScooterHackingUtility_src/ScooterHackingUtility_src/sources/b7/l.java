package b7;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.FileProvider;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import m1.b;
import sh.cfw.utility.R;
import t7.a;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    Context f3920a;

    /* renamed from: b  reason: collision with root package name */
    Activity f3921b;

    /* renamed from: c  reason: collision with root package name */
    a f3922c;

    /* renamed from: d  reason: collision with root package name */
    public int f3923d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f3924e = 0;

    /* renamed from: f  reason: collision with root package name */
    public String f3925f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f3926g = "";

    /* renamed from: h  reason: collision with root package name */
    public boolean f3927h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3928i = false;

    public l(Activity activity, Context context) {
        this.f3920a = context;
        this.f3921b = activity;
        this.f3922c = new a(activity, context);
        i(false);
    }

    private void i(final boolean z7) {
        new Thread(new Runnable() { // from class: b7.k
            @Override // java.lang.Runnable
            public final void run() {
                l.this.n(z7);
            }
        }).start();
    }

    private void j() {
        new Thread(new Runnable() { // from class: b7.f
            @Override // java.lang.Runnable
            public final void run() {
                l.this.o();
            }
        }).start();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(DialogInterface dialogInterface, int i8) {
        if (s(this.f3920a)) {
            try {
                this.f3920a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=sh.cfw.utility")));
                i(false);
                return;
            } catch (ActivityNotFoundException unused) {
            }
        }
        j();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(int i8, boolean z7) {
        b H = new b(this.f3920a).v(this.f3920a.getResources().getDrawable(R.drawable.alert_dialog_bg)).o("App update available");
        b w7 = H.A("You are " + i8 + " build(s) behind!\nPlease update your app to v" + this.f3925f).E("Update now", new DialogInterface.OnClickListener() { // from class: b7.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                l.this.k(dialogInterface, i9);
            }
        }).w(false);
        if (this.f3924e <= 54) {
            w7.B("Later", e.f3910a);
        } else {
            this.f3927h = true;
        }
        w7.q();
        if (z7) {
            this.f3922c.B("App update failed", "App update failed! Try again later, or check your internet connection and app permissions.\n\nYou can also manually update from utility.cfw.sh/apk", true);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(final boolean z7) {
        try {
            this.f3923d = Integer.parseInt(this.f3922c.k("https://utility.cfw.sh/get-latest.php?dl=build"), 16);
            this.f3924e = Integer.parseInt(this.f3922c.k("https://utility.cfw.sh/get-latest.php?dl=min-build"), 16);
            this.f3925f = this.f3922c.k("https://utility.cfw.sh/get-latest.php?dl=version");
            this.f3926g = this.f3922c.k("https://utility.cfw.sh/get-latest.php?dl=rc");
            SharedPreferences.Editor edit = this.f3920a.getSharedPreferences("lastUpdate", 0).edit();
            edit.putInt("build", this.f3923d);
            edit.putInt("minBuild", this.f3924e);
            edit.putString("version", this.f3925f);
            edit.apply();
        } catch (Exception unused) {
            SharedPreferences sharedPreferences = this.f3920a.getSharedPreferences("lastUpdate", 0);
            this.f3923d = sharedPreferences.getInt("build", 0);
            this.f3925f = sharedPreferences.getString("version", "0.0");
            this.f3924e = sharedPreferences.getInt("minBuild", 0);
        }
        int i8 = this.f3923d;
        if (i8 > 54 && i8 != 0) {
            final int i9 = i8 - 54;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: b7.j
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.m(i9, z7);
                }
            });
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: b7.h
            @Override // java.lang.Runnable
            public final void run() {
                l.this.p();
            }
        });
        try {
            DataInputStream dataInputStream = new DataInputStream(new URL("https://utility.cfw.sh/get-latest.php?dl=apk").openStream());
            byte[] bArr = new byte[1024];
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f3920a.getExternalFilesDir(null), "latest.apk"));
            while (true) {
                int read = dataInputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    Uri e8 = FileProvider.e(this.f3920a, "sh.cfw.utility.provider", new File(this.f3920a.getExternalFilesDir(null), "latest.apk"));
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(e8, "application/vnd.android.package-archive");
                    intent.setFlags(268435456);
                    intent.addFlags(1);
                    this.f3920a.startActivity(intent);
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: b7.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            l.this.q();
                        }
                    });
                    return;
                }
            }
        } catch (Exception unused) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: b7.g
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.r();
                }
            });
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.f3922c.B("App update", "Downloading update..\n\nThis might take up to a minute depending on your internet connection.", false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f3922c.g();
        i(false);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        i(true);
    }

    private boolean s(Context context) {
        ArrayList arrayList = new ArrayList(Arrays.asList("com.android.vending", "com.google.android.feedback"));
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null && arrayList.contains(installerPackageName);
    }
}

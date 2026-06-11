package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a extends androidx.core.content.a {

    /* renamed from: d  reason: collision with root package name */
    private static d f1865d;

    /* renamed from: androidx.core.app.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0023a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f1866a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Activity f1867c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f1868d;

        RunnableC0023a(String[] strArr, Activity activity, int i8) {
            this.f1866a = strArr;
            this.f1867c = activity;
            this.f1868d = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f1866a.length];
            PackageManager packageManager = this.f1867c.getPackageManager();
            String packageName = this.f1867c.getPackageName();
            int length = this.f1866a.length;
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = packageManager.checkPermission(this.f1866a[i8], packageName);
            }
            ((c) this.f1867c).onRequestPermissionsResult(this.f1868d, this.f1866a, iArr);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f1869a;

        b(Activity activity) {
            this.f1869a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f1869a.isFinishing() && !c.i(this.f1869a)) {
                this.f1869a.recreate();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr);
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean a(Activity activity, String[] strArr, int i8);
    }

    /* loaded from: classes.dex */
    public interface e {
        void b(int i8);
    }

    public static void i(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    public static void j(Activity activity) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 28) {
            if (i8 <= 23) {
                new Handler(activity.getMainLooper()).post(new b(activity));
                return;
            } else if (c.i(activity)) {
                return;
            }
        }
        activity.recreate();
    }

    public static void k(Activity activity, String[] strArr, int i8) {
        d dVar = f1865d;
        if (dVar == null || !dVar.a(activity, strArr, i8)) {
            for (String str : strArr) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof e) {
                    ((e) activity).b(i8);
                }
                activity.requestPermissions(strArr, i8);
            } else if (activity instanceof c) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0023a(strArr, activity, i8));
            }
        }
    }

    public static boolean l(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    public static void m(Activity activity, Intent intent, int i8, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i8, bundle);
        } else {
            activity.startActivityForResult(intent, i8);
        }
    }

    public static void n(Activity activity, IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11);
        }
    }
}

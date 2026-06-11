package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements k {

    /* renamed from: b  reason: collision with root package name */
    private static int f222b;

    /* renamed from: c  reason: collision with root package name */
    private static Field f223c;

    /* renamed from: d  reason: collision with root package name */
    private static Field f224d;

    /* renamed from: e  reason: collision with root package name */
    private static Field f225e;

    /* renamed from: a  reason: collision with root package name */
    private Activity f226a;

    /* INFO: Access modifiers changed from: package-private */
    public ImmLeaksCleaner(Activity activity) {
        this.f226a = activity;
    }

    private static void h() {
        try {
            f222b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f224d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f225e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f223c = declaredField3;
            declaredField3.setAccessible(true);
            f222b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.k
    public void d(m mVar, i.b bVar) {
        if (bVar == i.b.ON_DESTROY) {
            if (f222b == 0) {
                h();
            }
            if (f222b == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f226a.getSystemService("input_method");
                try {
                    Object obj = f223c.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    View view = (View) f224d.get(inputMethodManager);
                                    if (view != null) {
                                        if (!view.isAttachedToWindow()) {
                                            try {
                                                f225e.set(inputMethodManager, null);
                                                inputMethodManager.isActive();
                                            } catch (IllegalAccessException unused) {
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } catch (ClassCastException unused2) {
                            } catch (IllegalAccessException unused3) {
                            }
                        }
                    }
                } catch (IllegalAccessException unused4) {
                }
            }
        }
    }
}

package m0;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.m;

/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f8174a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static volatile Editable.Factory f8175b;

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f8176c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f8176c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f8175b == null) {
            synchronized (f8174a) {
                if (f8175b == null) {
                    f8175b = new b();
                }
            }
        }
        return f8175b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f8176c;
        return cls != null ? m.c(cls, charSequence) : super.newEditable(charSequence);
    }
}

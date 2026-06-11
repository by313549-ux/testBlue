package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.a;
import e0.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public abstract class k<E> extends g {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f2454a;

    /* renamed from: c  reason: collision with root package name */
    private final Context f2455c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f2456d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2457e;

    /* renamed from: g  reason: collision with root package name */
    final n f2458g;

    k(Activity activity, Context context, Handler handler, int i8) {
        this.f2458g = new o();
        this.f2454a = activity;
        this.f2455c = (Context) h.h(context, "context == null");
        this.f2456d = (Handler) h.h(handler, "handler == null");
        this.f2457e = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public k(e eVar) {
        this(eVar, eVar, new Handler(), 0);
    }

    @Override // androidx.fragment.app.g
    public View f(int i8) {
        return null;
    }

    @Override // androidx.fragment.app.g
    public boolean g() {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Activity h() {
        return this.f2454a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Context i() {
        return this.f2455c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Handler k() {
        return this.f2456d;
    }

    public void l(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract E m();

    public LayoutInflater n() {
        return LayoutInflater.from(this.f2455c);
    }

    public boolean o(Fragment fragment) {
        return true;
    }

    public void p(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        if (i8 == -1) {
            a.h(this.f2455c, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    public void r() {
    }
}

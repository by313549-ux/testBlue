package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.h;
import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.b;
import androidx.savedstate.c;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a0 implements h, c, b0 {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f2319a;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.lifecycle.a0 f2320c;

    /* renamed from: d  reason: collision with root package name */
    private z.b f2321d;

    /* renamed from: e  reason: collision with root package name */
    private n f2322e = null;

    /* renamed from: g  reason: collision with root package name */
    private b f2323g = null;

    /* INFO: Access modifiers changed from: package-private */
    public a0(Fragment fragment, androidx.lifecycle.a0 a0Var) {
        this.f2319a = fragment;
        this.f2320c = a0Var;
    }

    @Override // androidx.lifecycle.m
    public i a() {
        e();
        return this.f2322e;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(i.b bVar) {
        this.f2322e.h(bVar);
    }

    @Override // androidx.savedstate.c
    public SavedStateRegistry d() {
        e();
        return this.f2323g.b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e() {
        if (this.f2322e == null) {
            this.f2322e = new n(this);
            this.f2323g = b.a(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.f2322e != null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(Bundle bundle) {
        this.f2323g.c(bundle);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(Bundle bundle) {
        this.f2323g.d(bundle);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(i.c cVar) {
        this.f2322e.o(cVar);
    }

    @Override // androidx.lifecycle.b0
    public androidx.lifecycle.a0 q() {
        e();
        return this.f2320c;
    }

    @Override // androidx.lifecycle.h
    public z.b v() {
        z.b v7 = this.f2319a.v();
        if (!v7.equals(this.f2319a.f2270o1)) {
            this.f2321d = v7;
            return v7;
        }
        if (this.f2321d == null) {
            Application application = null;
            Context applicationContext = this.f2319a.q1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    break;
                } else if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                } else {
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                }
            }
            this.f2321d = new x(application, this, this.f2319a.n());
        }
        return this.f2321d;
    }
}

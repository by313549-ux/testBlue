package i;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f6959c;

    /* renamed from: d  reason: collision with root package name */
    g0 f6960d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f6961e;

    /* renamed from: b  reason: collision with root package name */
    private long f6958b = -1;

    /* renamed from: f  reason: collision with root package name */
    private final h0 f6962f = new a();

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<f0> f6957a = new ArrayList<>();

    /* loaded from: classes.dex */
    class a extends h0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f6963a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f6964b = 0;

        a() {
        }

        @Override // androidx.core.view.g0
        public void a(View view) {
            int i8 = this.f6964b + 1;
            this.f6964b = i8;
            if (i8 == h.this.f6957a.size()) {
                g0 g0Var = h.this.f6960d;
                if (g0Var != null) {
                    g0Var.a(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.h0, androidx.core.view.g0
        public void b(View view) {
            if (!this.f6963a) {
                this.f6963a = true;
                g0 g0Var = h.this.f6960d;
                if (g0Var != null) {
                    g0Var.b(null);
                }
            }
        }

        void d() {
            this.f6964b = 0;
            this.f6963a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f6961e) {
            Iterator<f0> it = this.f6957a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f6961e = false;
        }
    }

    void b() {
        this.f6961e = false;
    }

    public h c(f0 f0Var) {
        if (!this.f6961e) {
            this.f6957a.add(f0Var);
        }
        return this;
    }

    public h d(f0 f0Var, f0 f0Var2) {
        this.f6957a.add(f0Var);
        f0Var2.h(f0Var.c());
        this.f6957a.add(f0Var2);
        return this;
    }

    public h e(long j8) {
        if (!this.f6961e) {
            this.f6958b = j8;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f6961e) {
            this.f6959c = interpolator;
        }
        return this;
    }

    public h g(g0 g0Var) {
        if (!this.f6961e) {
            this.f6960d = g0Var;
        }
        return this;
    }

    public void h() {
        if (!this.f6961e) {
            Iterator<f0> it = this.f6957a.iterator();
            while (it.hasNext()) {
                f0 next = it.next();
                long j8 = this.f6958b;
                if (j8 >= 0) {
                    next.d(j8);
                }
                Interpolator interpolator = this.f6959c;
                if (interpolator != null) {
                    next.e(interpolator);
                }
                if (this.f6960d != null) {
                    next.f(this.f6962f);
                }
                next.j();
            }
            this.f6961e = true;
        }
    }
}

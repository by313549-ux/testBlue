package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    final b f3061a;

    /* renamed from: b  reason: collision with root package name */
    final a f3062b = new a();

    /* renamed from: c  reason: collision with root package name */
    final List<View> f3063c = new ArrayList();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f3064a = 0;

        /* renamed from: b  reason: collision with root package name */
        a f3065b;

        a() {
        }

        private void c() {
            if (this.f3065b == null) {
                this.f3065b = new a();
            }
        }

        void a(int i8) {
            if (i8 >= 64) {
                a aVar = this.f3065b;
                if (aVar != null) {
                    aVar.a(i8 - 64);
                    return;
                }
                return;
            }
            this.f3064a &= ~(1 << i8);
        }

        int b(int i8) {
            a aVar = this.f3065b;
            return aVar == null ? i8 >= 64 ? Long.bitCount(this.f3064a) : Long.bitCount(this.f3064a & ((1 << i8) - 1)) : i8 < 64 ? Long.bitCount(this.f3064a & ((1 << i8) - 1)) : aVar.b(i8 - 64) + Long.bitCount(this.f3064a);
        }

        boolean d(int i8) {
            if (i8 < 64) {
                return (this.f3064a & (1 << i8)) != 0;
            }
            c();
            return this.f3065b.d(i8 - 64);
        }

        void e(int i8, boolean z7) {
            if (i8 >= 64) {
                c();
                this.f3065b.e(i8 - 64, z7);
                return;
            }
            long j8 = this.f3064a;
            boolean z8 = (Long.MIN_VALUE & j8) != 0;
            long j9 = (1 << i8) - 1;
            this.f3064a = ((j8 & (~j9)) << 1) | (j8 & j9);
            if (z7) {
                h(i8);
            } else {
                a(i8);
            }
            if (z8 || this.f3065b != null) {
                c();
                this.f3065b.e(0, z8);
            }
        }

        boolean f(int i8) {
            if (i8 >= 64) {
                c();
                return this.f3065b.f(i8 - 64);
            }
            long j8 = 1 << i8;
            long j9 = this.f3064a;
            boolean z7 = (j9 & j8) != 0;
            long j10 = j9 & (~j8);
            this.f3064a = j10;
            long j11 = j8 - 1;
            this.f3064a = (j10 & j11) | Long.rotateRight((~j11) & j10, 1);
            a aVar = this.f3065b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f3065b.f(0);
            }
            return z7;
        }

        void g() {
            this.f3064a = 0L;
            a aVar = this.f3065b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i8) {
            if (i8 >= 64) {
                c();
                this.f3065b.h(i8 - 64);
                return;
            }
            this.f3064a |= 1 << i8;
        }

        public String toString() {
            if (this.f3065b == null) {
                return Long.toBinaryString(this.f3064a);
            }
            return this.f3065b.toString() + "xx" + Long.toBinaryString(this.f3064a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        View a(int i8);

        void b(View view);

        void c(int i8);

        void d();

        RecyclerView.e0 e(View view);

        void f(int i8);

        void g(View view);

        void h(View view, int i8, ViewGroup.LayoutParams layoutParams);

        void i(View view, int i8);

        int j(View view);

        int k();
    }

    /* INFO: Access modifiers changed from: package-private */
    public f(b bVar) {
        this.f3061a = bVar;
    }

    /* WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r4.f3062b.d(r2) == false) goto L_0x0024;
     */
    /* WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        r2 = r2 + 1;
     */
    /* WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int h(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            androidx.recyclerview.widget.f$b r1 = r4.f3061a
            int r1 = r1.k()
            r2 = r5
        L_0x000b:
            if (r2 >= r1) goto L_0x0027
            androidx.recyclerview.widget.f$a r3 = r4.f3062b
            int r3 = r3.b(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L_0x0025
        L_0x0019:
            androidx.recyclerview.widget.f$a r5 = r4.f3062b
            boolean r5 = r5.d(r2)
            if (r5 == 0) goto L_0x0024
            int r2 = r2 + 1
            goto L_0x0019
        L_0x0024:
            return r2
        L_0x0025:
            int r2 = r2 + r3
            goto L_0x000b
        L_0x0027:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.f.h(int):int");
    }

    private void l(View view) {
        this.f3063c.add(view);
        this.f3061a.b(view);
    }

    private boolean t(View view) {
        if (!this.f3063c.remove(view)) {
            return false;
        }
        this.f3061a.g(view);
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a(View view, int i8, boolean z7) {
        int k8 = i8 < 0 ? this.f3061a.k() : h(i8);
        this.f3062b.e(k8, z7);
        if (z7) {
            l(view);
        }
        this.f3061a.i(view, k8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(View view, boolean z7) {
        a(view, -1, z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(View view, int i8, ViewGroup.LayoutParams layoutParams, boolean z7) {
        int k8 = i8 < 0 ? this.f3061a.k() : h(i8);
        this.f3062b.e(k8, z7);
        if (z7) {
            l(view);
        }
        this.f3061a.h(view, k8, layoutParams);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(int i8) {
        int h8 = h(i8);
        this.f3062b.f(h8);
        this.f3061a.f(h8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public View e(int i8) {
        int size = this.f3063c.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = this.f3063c.get(i9);
            RecyclerView.e0 e8 = this.f3061a.e(view);
            if (!(e8.o() != i8 || e8.v() || e8.x())) {
                return view;
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public View f(int i8) {
        return this.f3061a.a(h(i8));
    }

    /* INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f3061a.k() - this.f3063c.size();
    }

    /* INFO: Access modifiers changed from: package-private */
    public View i(int i8) {
        return this.f3061a.a(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f3061a.k();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(View view) {
        int j8 = this.f3061a.j(view);
        if (j8 >= 0) {
            this.f3062b.h(j8);
            l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int m(View view) {
        int j8 = this.f3061a.j(view);
        if (j8 != -1 && !this.f3062b.d(j8)) {
            return j8 - this.f3062b.b(j8);
        }
        return -1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean n(View view) {
        return this.f3063c.contains(view);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o() {
        this.f3062b.g();
        for (int size = this.f3063c.size() - 1; size >= 0; size--) {
            this.f3061a.g(this.f3063c.get(size));
            this.f3063c.remove(size);
        }
        this.f3061a.d();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p(View view) {
        int j8 = this.f3061a.j(view);
        if (j8 >= 0) {
            if (this.f3062b.f(j8)) {
                t(view);
            }
            this.f3061a.c(j8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q(int i8) {
        int h8 = h(i8);
        View a8 = this.f3061a.a(h8);
        if (a8 != null) {
            if (this.f3062b.f(h8)) {
                t(a8);
            }
            this.f3061a.c(h8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean r(View view) {
        int j8 = this.f3061a.j(view);
        if (j8 == -1) {
            t(view);
            return true;
        } else if (!this.f3062b.d(j8)) {
            return false;
        } else {
            this.f3062b.f(j8);
            t(view);
            this.f3061a.c(j8);
            return true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s(View view) {
        int j8 = this.f3061a.j(view);
        if (j8 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f3062b.d(j8)) {
            this.f3062b.a(j8);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f3062b.toString() + ", hidden list:" + this.f3063c.size();
    }
}

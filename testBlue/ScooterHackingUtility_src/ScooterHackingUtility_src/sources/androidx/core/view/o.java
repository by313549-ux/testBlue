package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private ViewParent f2077a;

    /* renamed from: b  reason: collision with root package name */
    private ViewParent f2078b;

    /* renamed from: c  reason: collision with root package name */
    private final View f2079c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2080d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f2081e;

    public o(View view) {
        this.f2079c = view;
    }

    private boolean g(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        ViewParent h8;
        int i13;
        int i14;
        int[] iArr3;
        if (!l() || (h8 = h(i12)) == null) {
            return false;
        }
        if (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f2079c.getLocationInWindow(iArr);
            i14 = iArr[0];
            i13 = iArr[1];
        } else {
            i14 = 0;
            i13 = 0;
        }
        if (iArr2 == null) {
            int[] i15 = i();
            i15[0] = 0;
            i15[1] = 0;
            iArr3 = i15;
        } else {
            iArr3 = iArr2;
        }
        e0.d(h8, this.f2079c, i8, i9, i10, i11, i12, iArr3);
        if (iArr != null) {
            this.f2079c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i14;
            iArr[1] = iArr[1] - i13;
        }
        return true;
    }

    private ViewParent h(int i8) {
        if (i8 == 0) {
            return this.f2077a;
        }
        if (i8 != 1) {
            return null;
        }
        return this.f2078b;
    }

    private int[] i() {
        if (this.f2081e == null) {
            this.f2081e = new int[2];
        }
        return this.f2081e;
    }

    private void n(int i8, ViewParent viewParent) {
        if (i8 == 0) {
            this.f2077a = viewParent;
        } else if (i8 == 1) {
            this.f2078b = viewParent;
        }
    }

    public boolean a(float f8, float f9, boolean z7) {
        ViewParent h8;
        if (!l() || (h8 = h(0)) == null) {
            return false;
        }
        return e0.a(h8, this.f2079c, f8, f9, z7);
    }

    public boolean b(float f8, float f9) {
        ViewParent h8;
        if (!l() || (h8 = h(0)) == null) {
            return false;
        }
        return e0.b(h8, this.f2079c, f8, f9);
    }

    public boolean c(int i8, int i9, int[] iArr, int[] iArr2) {
        return d(i8, i9, iArr, iArr2, 0);
    }

    public boolean d(int i8, int i9, int[] iArr, int[] iArr2, int i10) {
        ViewParent h8;
        int i11;
        int i12;
        if (!l() || (h8 = h(i10)) == null) {
            return false;
        }
        if (i8 != 0 || i9 != 0) {
            if (iArr2 != null) {
                this.f2079c.getLocationInWindow(iArr2);
                i12 = iArr2[0];
                i11 = iArr2[1];
            } else {
                i12 = 0;
                i11 = 0;
            }
            if (iArr == null) {
                iArr = i();
            }
            iArr[0] = 0;
            iArr[1] = 0;
            e0.c(h8, this.f2079c, i8, i9, iArr, i10);
            if (iArr2 != null) {
                this.f2079c.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i12;
                iArr2[1] = iArr2[1] - i11;
            }
            return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
        } else if (iArr2 == null) {
            return false;
        } else {
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
    }

    public void e(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        g(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    public boolean f(int i8, int i9, int i10, int i11, int[] iArr) {
        return g(i8, i9, i10, i11, iArr, 0, null);
    }

    public boolean j() {
        return k(0);
    }

    public boolean k(int i8) {
        return h(i8) != null;
    }

    public boolean l() {
        return this.f2080d;
    }

    public void m(boolean z7) {
        if (this.f2080d) {
            a0.N0(this.f2079c);
        }
        this.f2080d = z7;
    }

    public boolean o(int i8) {
        return p(i8, 0);
    }

    public boolean p(int i8, int i9) {
        if (k(i9)) {
            return true;
        }
        if (!l()) {
            return false;
        }
        View view = this.f2079c;
        for (ViewParent parent = this.f2079c.getParent(); parent != null; parent = parent.getParent()) {
            if (e0.f(parent, view, this.f2079c, i8, i9)) {
                n(i9, parent);
                e0.e(parent, view, this.f2079c, i8, i9);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void q() {
        r(0);
    }

    public void r(int i8) {
        ViewParent h8 = h(i8);
        if (h8 != null) {
            e0.g(h8, this.f2079c, i8);
            n(i8, null);
        }
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import d.j;
import java.lang.ref.WeakReference;
import w.h;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f855a;

    /* renamed from: b  reason: collision with root package name */
    private w0 f856b;

    /* renamed from: c  reason: collision with root package name */
    private w0 f857c;

    /* renamed from: d  reason: collision with root package name */
    private w0 f858d;

    /* renamed from: e  reason: collision with root package name */
    private w0 f859e;

    /* renamed from: f  reason: collision with root package name */
    private w0 f860f;

    /* renamed from: g  reason: collision with root package name */
    private w0 f861g;

    /* renamed from: h  reason: collision with root package name */
    private w0 f862h;

    /* renamed from: i  reason: collision with root package name */
    private final c0 f863i;

    /* renamed from: j  reason: collision with root package name */
    private int f864j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f865k = -1;

    /* renamed from: l  reason: collision with root package name */
    private Typeface f866l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f867m;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends h.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f868a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f869b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference f870c;

        a(int i8, int i9, WeakReference weakReference) {
            this.f868a = i8;
            this.f869b = i9;
            this.f870c = weakReference;
        }

        @Override // w.h.d
        public void d(int i8) {
        }

        @Override // w.h.d
        public void e(Typeface typeface) {
            int i8;
            if (Build.VERSION.SDK_INT >= 28 && (i8 = this.f868a) != -1) {
                typeface = Typeface.create(typeface, i8, (this.f869b & 2) != 0);
            }
            a0.this.n(this.f870c, typeface);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f872a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Typeface f873c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f874d;

        b(TextView textView, Typeface typeface, int i8) {
            this.f872a = textView;
            this.f873c = typeface;
            this.f874d = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f872a.setTypeface(this.f873c, this.f874d);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a0(TextView textView) {
        this.f855a = textView;
        this.f863i = new c0(textView);
    }

    private void B(int i8, float f8) {
        this.f863i.y(i8, f8);
    }

    private void C(Context context, y0 y0Var) {
        String o8;
        Typeface typeface;
        Typeface typeface2;
        this.f864j = y0Var.k(j.H2, this.f864j);
        int i8 = Build.VERSION.SDK_INT;
        boolean z7 = false;
        if (i8 >= 28) {
            int k8 = y0Var.k(j.M2, -1);
            this.f865k = k8;
            if (k8 != -1) {
                this.f864j = (this.f864j & 2) | 0;
            }
        }
        int i9 = j.L2;
        if (y0Var.s(i9) || y0Var.s(j.N2)) {
            this.f866l = null;
            int i10 = j.N2;
            if (y0Var.s(i10)) {
                i9 = i10;
            }
            int i11 = this.f865k;
            int i12 = this.f864j;
            if (!context.isRestricted()) {
                try {
                    Typeface j8 = y0Var.j(i9, this.f864j, new a(i11, i12, new WeakReference(this.f855a)));
                    if (j8 != null) {
                        if (i8 >= 28 && this.f865k != -1) {
                            j8 = Typeface.create(Typeface.create(j8, 0), this.f865k, (this.f864j & 2) != 0);
                        }
                        this.f866l = j8;
                    }
                    this.f867m = this.f866l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f866l == null && (o8 = y0Var.o(i9)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f865k == -1) {
                    typeface = Typeface.create(o8, this.f864j);
                } else {
                    Typeface create = Typeface.create(o8, 0);
                    int i13 = this.f865k;
                    if ((this.f864j & 2) != 0) {
                        z7 = true;
                    }
                    typeface = Typeface.create(create, i13, z7);
                }
                this.f866l = typeface;
                return;
            }
            return;
        }
        int i14 = j.G2;
        if (y0Var.s(i14)) {
            this.f867m = false;
            int k9 = y0Var.k(i14, 1);
            if (k9 == 1) {
                typeface2 = Typeface.SANS_SERIF;
            } else if (k9 == 2) {
                typeface2 = Typeface.SERIF;
            } else if (k9 == 3) {
                typeface2 = Typeface.MONOSPACE;
            } else {
                return;
            }
            this.f866l = typeface2;
        }
    }

    private void a(Drawable drawable, w0 w0Var) {
        if (drawable != null && w0Var != null) {
            j.i(drawable, w0Var, this.f855a.getDrawableState());
        }
    }

    private static w0 d(Context context, j jVar, int i8) {
        ColorStateList f8 = jVar.f(context, i8);
        if (f8 == null) {
            return null;
        }
        w0 w0Var = new w0();
        w0Var.f1167d = true;
        w0Var.f1164a = f8;
        return w0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f855a.getCompoundDrawablesRelative();
            TextView textView = this.f855a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            if (i8 >= 17) {
                Drawable[] compoundDrawablesRelative2 = this.f855a.getCompoundDrawablesRelative();
                if (!(compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null)) {
                    TextView textView2 = this.f855a;
                    Drawable drawable7 = compoundDrawablesRelative2[0];
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative2[1];
                    }
                    Drawable drawable8 = compoundDrawablesRelative2[2];
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative2[3];
                    }
                    textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                    return;
                }
            }
            Drawable[] compoundDrawables = this.f855a.getCompoundDrawables();
            TextView textView3 = this.f855a;
            if (drawable == null) {
                drawable = compoundDrawables[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawables[1];
            }
            if (drawable3 == null) {
                drawable3 = compoundDrawables[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawables[3];
            }
            textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }
    }

    private void z() {
        w0 w0Var = this.f862h;
        this.f856b = w0Var;
        this.f857c = w0Var;
        this.f858d = w0Var;
        this.f859e = w0Var;
        this.f860f = w0Var;
        this.f861g = w0Var;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void A(int i8, float f8) {
        if (!androidx.core.widget.b.f2132b && !l()) {
            B(i8, f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b() {
        if (!(this.f856b == null && this.f857c == null && this.f858d == null && this.f859e == null)) {
            Drawable[] compoundDrawables = this.f855a.getCompoundDrawables();
            a(compoundDrawables[0], this.f856b);
            a(compoundDrawables[1], this.f857c);
            a(compoundDrawables[2], this.f858d);
            a(compoundDrawables[3], this.f859e);
        }
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        if (this.f860f != null || this.f861g != null) {
            Drawable[] compoundDrawablesRelative = this.f855a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f860f);
            a(compoundDrawablesRelative[2], this.f861g);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f863i.b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f863i.j();
    }

    /* INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f863i.k();
    }

    /* INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f863i.l();
    }

    /* INFO: Access modifiers changed from: package-private */
    public int[] h() {
        return this.f863i.m();
    }

    /* INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f863i.n();
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        w0 w0Var = this.f862h;
        if (w0Var != null) {
            return w0Var.f1164a;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode k() {
        w0 w0Var = this.f862h;
        if (w0Var != null) {
            return w0Var.f1165b;
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return this.f863i.s();
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Removed duplicated region for block: B:101:0x01ce  */
    /* WARN: Removed duplicated region for block: B:106:0x01e2  */
    /* WARN: Removed duplicated region for block: B:108:0x01e9  */
    /* WARN: Removed duplicated region for block: B:116:0x021a  */
    /* WARN: Removed duplicated region for block: B:120:0x022b  */
    /* WARN: Removed duplicated region for block: B:126:0x0268  */
    /* WARN: Removed duplicated region for block: B:127:0x026e  */
    /* WARN: Removed duplicated region for block: B:130:0x0277  */
    /* WARN: Removed duplicated region for block: B:131:0x027d  */
    /* WARN: Removed duplicated region for block: B:134:0x0286  */
    /* WARN: Removed duplicated region for block: B:135:0x028c  */
    /* WARN: Removed duplicated region for block: B:138:0x0295  */
    /* WARN: Removed duplicated region for block: B:139:0x029b  */
    /* WARN: Removed duplicated region for block: B:142:0x02a4  */
    /* WARN: Removed duplicated region for block: B:143:0x02aa  */
    /* WARN: Removed duplicated region for block: B:146:0x02b3  */
    /* WARN: Removed duplicated region for block: B:147:0x02b9  */
    /* WARN: Removed duplicated region for block: B:150:0x02cd  */
    /* WARN: Removed duplicated region for block: B:153:0x02de  */
    /* WARN: Removed duplicated region for block: B:154:0x02ee  */
    /* WARN: Removed duplicated region for block: B:157:0x0306  */
    /* WARN: Removed duplicated region for block: B:159:0x030d  */
    /* WARN: Removed duplicated region for block: B:161:0x0314  */
    /* WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* WARN: Removed duplicated region for block: B:43:0x00f9  */
    /* WARN: Removed duplicated region for block: B:47:0x0104  */
    /* WARN: Removed duplicated region for block: B:48:0x0109  */
    /* WARN: Removed duplicated region for block: B:50:0x010c  */
    /* WARN: Removed duplicated region for block: B:63:0x0146  */
    /* WARN: Removed duplicated region for block: B:74:0x0172  */
    /* WARN: Removed duplicated region for block: B:77:0x017a  */
    /* WARN: Removed duplicated region for block: B:83:0x018d  */
    /* WARN: Removed duplicated region for block: B:91:0x01b0  */
    /* WARN: Removed duplicated region for block: B:93:0x01b7  */
    /* WARN: Removed duplicated region for block: B:95:0x01be  */
    /* WARN: Removed duplicated region for block: B:97:0x01c5 A[ADDED_TO_REGION] */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.a0.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f867m) {
            this.f866l = typeface;
            TextView textView = weakReference.get();
            if (textView == null) {
                return;
            }
            if (androidx.core.view.a0.V(textView)) {
                textView.post(new b(textView, typeface, this.f864j));
            } else {
                textView.setTypeface(typeface, this.f864j);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o(boolean z7, int i8, int i9, int i10, int i11) {
        if (!androidx.core.widget.b.f2132b) {
            c();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q(Context context, int i8) {
        String o8;
        ColorStateList c8;
        ColorStateList c9;
        ColorStateList c10;
        y0 t8 = y0.t(context, i8, j.E2);
        int i9 = j.P2;
        if (t8.s(i9)) {
            s(t8.a(i9, false));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            int i11 = j.I2;
            if (t8.s(i11) && (c10 = t8.c(i11)) != null) {
                this.f855a.setTextColor(c10);
            }
            int i12 = j.K2;
            if (t8.s(i12) && (c9 = t8.c(i12)) != null) {
                this.f855a.setLinkTextColor(c9);
            }
            int i13 = j.J2;
            if (t8.s(i13) && (c8 = t8.c(i13)) != null) {
                this.f855a.setHintTextColor(c8);
            }
        }
        int i14 = j.F2;
        if (t8.s(i14) && t8.f(i14, -1) == 0) {
            this.f855a.setTextSize(0, 0.0f);
        }
        C(context, t8);
        if (i10 >= 26) {
            int i15 = j.O2;
            if (t8.s(i15) && (o8 = t8.o(i15)) != null) {
                this.f855a.setFontVariationSettings(o8);
            }
        }
        t8.w();
        Typeface typeface = this.f866l;
        if (typeface != null) {
            this.f855a.setTypeface(typeface, this.f864j);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 30 && inputConnection != null) {
            h0.a.f(editorInfo, textView.getText());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s(boolean z7) {
        this.f855a.setAllCaps(z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t(int i8, int i9, int i10, int i11) {
        this.f863i.u(i8, i9, i10, i11);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void u(int[] iArr, int i8) {
        this.f863i.v(iArr, i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v(int i8) {
        this.f863i.w(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        if (this.f862h == null) {
            this.f862h = new w0();
        }
        w0 w0Var = this.f862h;
        w0Var.f1164a = colorStateList;
        w0Var.f1167d = colorStateList != null;
        z();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        if (this.f862h == null) {
            this.f862h = new w0();
        }
        w0 w0Var = this.f862h;
        w0Var.f1165b = mode;
        w0Var.f1166c = mode != null;
        z();
    }
}

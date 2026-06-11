package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.b0;
import androidx.core.view.a0;
import androidx.core.widget.j;
import e1.d;
import f1.b;
import java.util.ArrayList;
import java.util.List;
import t1.c;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f5146a;

    /* renamed from: b  reason: collision with root package name */
    private final TextInputLayout f5147b;

    /* renamed from: c  reason: collision with root package name */
    private LinearLayout f5148c;

    /* renamed from: d  reason: collision with root package name */
    private int f5149d;

    /* renamed from: e  reason: collision with root package name */
    private FrameLayout f5150e;

    /* renamed from: f  reason: collision with root package name */
    private Animator f5151f;

    /* renamed from: g  reason: collision with root package name */
    private final float f5152g;

    /* renamed from: h  reason: collision with root package name */
    private int f5153h;

    /* renamed from: i  reason: collision with root package name */
    private int f5154i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f5155j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5156k;

    /* renamed from: l  reason: collision with root package name */
    private TextView f5157l;

    /* renamed from: m  reason: collision with root package name */
    private CharSequence f5158m;

    /* renamed from: n  reason: collision with root package name */
    private int f5159n;

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f5160o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f5161p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f5162q;

    /* renamed from: r  reason: collision with root package name */
    private TextView f5163r;

    /* renamed from: s  reason: collision with root package name */
    private int f5164s;

    /* renamed from: t  reason: collision with root package name */
    private ColorStateList f5165t;

    /* renamed from: u  reason: collision with root package name */
    private Typeface f5166u;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f5167a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f5168b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f5169c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextView f5170d;

        a(int i8, TextView textView, int i9, TextView textView2) {
            this.f5167a = i8;
            this.f5168b = textView;
            this.f5169c = i9;
            this.f5170d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f5153h = this.f5167a;
            f.this.f5151f = null;
            TextView textView = this.f5168b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f5169c == 1 && f.this.f5157l != null) {
                    f.this.f5157l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f5170d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f5170d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f5170d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public f(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f5146a = context;
        this.f5147b = textInputLayout;
        this.f5152g = context.getResources().getDimensionPixelSize(d.j_res_0x7f070093);
    }

    private void A(int i8, int i9) {
        TextView l8;
        TextView l9;
        if (i8 != i9) {
            if (!(i9 == 0 || (l9 = l(i9)) == null)) {
                l9.setVisibility(0);
                l9.setAlpha(1.0f);
            }
            if (!(i8 == 0 || (l8 = l(i8)) == null)) {
                l8.setVisibility(4);
                if (i8 == 1) {
                    l8.setText((CharSequence) null);
                }
            }
            this.f5153h = i9;
        }
    }

    private void I(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void K(ViewGroup viewGroup, int i8) {
        if (i8 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean L(TextView textView, CharSequence charSequence) {
        return a0.W(this.f5147b) && this.f5147b.isEnabled() && (this.f5154i != this.f5153h || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    private void O(int i8, int i9, boolean z7) {
        if (i8 != i9) {
            if (z7) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f5151f = animatorSet;
                ArrayList arrayList = new ArrayList();
                h(arrayList, this.f5162q, this.f5163r, 2, i8, i9);
                h(arrayList, this.f5156k, this.f5157l, 1, i8, i9);
                b.a(animatorSet, arrayList);
                animatorSet.addListener(new a(i9, l(i8), i8, l(i9)));
                animatorSet.start();
            } else {
                A(i8, i9);
            }
            this.f5147b.t0();
            this.f5147b.w0(z7);
            this.f5147b.G0();
        }
    }

    private boolean f() {
        return (this.f5148c == null || this.f5147b.getEditText() == null) ? false : true;
    }

    private void h(List<Animator> list, boolean z7, TextView textView, int i8, int i9, int i10) {
        if (textView != null && z7) {
            if (i8 == i10 || i8 == i9) {
                list.add(i(textView, i10 == i8));
                if (i10 == i8) {
                    list.add(j(textView));
                }
            }
        }
    }

    private ObjectAnimator i(TextView textView, boolean z7) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z7 ? 1.0f : 0.0f);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(f1.a.f6489a);
        return ofFloat;
    }

    private ObjectAnimator j(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f5152g, 0.0f);
        ofFloat.setDuration(217L);
        ofFloat.setInterpolator(f1.a.f6492d);
        return ofFloat;
    }

    private TextView l(int i8) {
        if (i8 == 1) {
            return this.f5157l;
        }
        if (i8 != 2) {
            return null;
        }
        return this.f5163r;
    }

    private int s(boolean z7, int i8, int i9) {
        return z7 ? this.f5146a.getResources().getDimensionPixelSize(i8) : i9;
    }

    private boolean v(int i8) {
        return i8 == 1 && this.f5157l != null && !TextUtils.isEmpty(this.f5155j);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void B(CharSequence charSequence) {
        this.f5158m = charSequence;
        TextView textView = this.f5157l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void C(boolean z7) {
        if (this.f5156k != z7) {
            g();
            if (z7) {
                b0 b0Var = new b0(this.f5146a);
                this.f5157l = b0Var;
                b0Var.setId(e1.f.M_res_0x7f0a02e2);
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f5157l.setTextAlignment(5);
                }
                Typeface typeface = this.f5166u;
                if (typeface != null) {
                    this.f5157l.setTypeface(typeface);
                }
                D(this.f5159n);
                E(this.f5160o);
                B(this.f5158m);
                this.f5157l.setVisibility(4);
                a0.v0(this.f5157l, 1);
                d(this.f5157l, 0);
            } else {
                t();
                z(this.f5157l, 0);
                this.f5157l = null;
                this.f5147b.t0();
                this.f5147b.G0();
            }
            this.f5156k = z7;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void D(int i8) {
        this.f5159n = i8;
        TextView textView = this.f5157l;
        if (textView != null) {
            this.f5147b.g0(textView, i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void E(ColorStateList colorStateList) {
        this.f5160o = colorStateList;
        TextView textView = this.f5157l;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void F(int i8) {
        this.f5164s = i8;
        TextView textView = this.f5163r;
        if (textView != null) {
            j.q(textView, i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void G(boolean z7) {
        if (this.f5162q != z7) {
            g();
            if (z7) {
                b0 b0Var = new b0(this.f5146a);
                this.f5163r = b0Var;
                b0Var.setId(e1.f.N_res_0x7f0a02e3);
                if (Build.VERSION.SDK_INT >= 17) {
                    this.f5163r.setTextAlignment(5);
                }
                Typeface typeface = this.f5166u;
                if (typeface != null) {
                    this.f5163r.setTypeface(typeface);
                }
                this.f5163r.setVisibility(4);
                a0.v0(this.f5163r, 1);
                F(this.f5164s);
                H(this.f5165t);
                d(this.f5163r, 1);
            } else {
                u();
                z(this.f5163r, 1);
                this.f5163r = null;
                this.f5147b.t0();
                this.f5147b.G0();
            }
            this.f5162q = z7;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void H(ColorStateList colorStateList) {
        this.f5165t = colorStateList;
        TextView textView = this.f5163r;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void J(Typeface typeface) {
        if (typeface != this.f5166u) {
            this.f5166u = typeface;
            I(this.f5157l, typeface);
            I(this.f5163r, typeface);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void M(CharSequence charSequence) {
        g();
        this.f5155j = charSequence;
        this.f5157l.setText(charSequence);
        int i8 = this.f5153h;
        if (i8 != 1) {
            this.f5154i = 1;
        }
        O(i8, this.f5154i, L(this.f5157l, charSequence));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void N(CharSequence charSequence) {
        g();
        this.f5161p = charSequence;
        this.f5163r.setText(charSequence);
        int i8 = this.f5153h;
        if (i8 != 2) {
            this.f5154i = 2;
        }
        O(i8, this.f5154i, L(this.f5163r, charSequence));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(TextView textView, int i8) {
        if (this.f5148c == null && this.f5150e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f5146a);
            this.f5148c = linearLayout;
            linearLayout.setOrientation(0);
            this.f5147b.addView(this.f5148c, -1, -2);
            this.f5150e = new FrameLayout(this.f5146a);
            this.f5148c.addView(this.f5150e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f5147b.getEditText() != null) {
                e();
            }
        }
        if (w(i8)) {
            this.f5150e.setVisibility(0);
            this.f5150e.addView(textView);
        } else {
            this.f5148c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f5148c.setVisibility(0);
        this.f5149d++;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e() {
        if (f()) {
            EditText editText = this.f5147b.getEditText();
            boolean g8 = c.g(this.f5146a);
            LinearLayout linearLayout = this.f5148c;
            int i8 = d.f6023v;
            a0.G0(linearLayout, s(g8, i8, a0.L(editText)), s(g8, d.f6024w, this.f5146a.getResources().getDimensionPixelSize(d.f6022u)), s(g8, i8, a0.K(editText)), 0);
        }
    }

    void g() {
        Animator animator = this.f5151f;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean k() {
        return v(this.f5154i);
    }

    /* INFO: Access modifiers changed from: package-private */
    public CharSequence m() {
        return this.f5158m;
    }

    /* INFO: Access modifiers changed from: package-private */
    public CharSequence n() {
        return this.f5155j;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int o() {
        TextView textView = this.f5157l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList p() {
        TextView textView = this.f5157l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public CharSequence q() {
        return this.f5161p;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int r() {
        TextView textView = this.f5163r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t() {
        this.f5155j = null;
        g();
        if (this.f5153h == 1) {
            this.f5154i = (!this.f5162q || TextUtils.isEmpty(this.f5161p)) ? 0 : 2;
        }
        O(this.f5153h, this.f5154i, L(this.f5157l, null));
    }

    void u() {
        g();
        int i8 = this.f5153h;
        if (i8 == 2) {
            this.f5154i = 0;
        }
        O(i8, this.f5154i, L(this.f5163r, null));
    }

    boolean w(int i8) {
        return i8 == 0 || i8 == 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean x() {
        return this.f5156k;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean y() {
        return this.f5162q;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void z(TextView textView, int i8) {
        FrameLayout frameLayout;
        if (this.f5148c != null) {
            if (!w(i8) || (frameLayout = this.f5150e) == null) {
                this.f5148c.removeView(textView);
            } else {
                frameLayout.removeView(textView);
            }
            int i9 = this.f5149d - 1;
            this.f5149d = i9;
            K(this.f5148c, i9);
        }
    }
}

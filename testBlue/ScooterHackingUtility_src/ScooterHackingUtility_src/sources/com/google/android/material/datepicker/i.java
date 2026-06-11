package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.a0;
import androidx.fragment.app.w;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import e1.e;
import e1.f;
import e1.j;
import e1.k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import w1.h;

/* loaded from: classes.dex */
public final class i<S> extends androidx.fragment.app.d {

    /* renamed from: b2  reason: collision with root package name */
    static final Object f4645b2 = "CONFIRM_BUTTON_TAG";

    /* renamed from: c2  reason: collision with root package name */
    static final Object f4646c2 = "CANCEL_BUTTON_TAG";

    /* renamed from: d2  reason: collision with root package name */
    static final Object f4647d2 = "TOGGLE_BUTTON_TAG";
    private final LinkedHashSet<j<? super S>> K1 = new LinkedHashSet<>();
    private final LinkedHashSet<View.OnClickListener> L1 = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnCancelListener> M1 = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnDismissListener> N1 = new LinkedHashSet<>();
    private int O1;
    private d<S> P1;
    private p<S> Q1;
    private a R1;
    private h<S> S1;
    private int T1;
    private CharSequence U1;
    private boolean V1;
    private int W1;
    private TextView X1;
    private CheckableImageButton Y1;
    private h Z1;

    /* renamed from: a2  reason: collision with root package name */
    private Button f4648a2;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = i.this.K1.iterator();
            while (it.hasNext()) {
                ((j) it.next()).a(i.this.o2());
            }
            i.this.Q1();
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = i.this.L1.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            i.this.Q1();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends o<S> {
        c() {
        }

        @Override // com.google.android.material.datepicker.o
        public void a(S s8) {
            i.this.v2();
            i.this.f4648a2.setEnabled(i.this.l2().k());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.f4648a2.setEnabled(i.this.l2().k());
            i.this.Y1.toggle();
            i iVar = i.this;
            iVar.w2(iVar.Y1);
            i.this.u2();
        }
    }

    private static Drawable k2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, f.a.b(context, e.b_res_0x7f08008e));
        stateListDrawable.addState(new int[0], f.a.b(context, e.c_res_0x7f080090));
        return stateListDrawable;
    }

    /* INFO: Access modifiers changed from: private */
    public d<S> l2() {
        if (this.P1 == null) {
            this.P1 = (d) n().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.P1;
    }

    private static int n2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(e1.d.L);
        int i8 = l.u().f4660e;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(e1.d.N) * i8) + ((i8 - 1) * resources.getDimensionPixelOffset(e1.d.Q));
    }

    private int p2(Context context) {
        int i8 = this.O1;
        return i8 != 0 ? i8 : l2().f(context);
    }

    private void q2(Context context) {
        this.Y1.setTag(f4647d2);
        this.Y1.setImageDrawable(k2(context));
        this.Y1.setChecked(this.W1 != 0);
        a0.t0(this.Y1, null);
        w2(this.Y1);
        this.Y1.setOnClickListener(new d());
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean r2(Context context) {
        return t2(context, 16843277);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean s2(Context context) {
        return t2(context, e1.b.E_res_0x7f0402f6);
    }

    static boolean t2(Context context, int i8) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(t1.b.d(context, e1.b.y_res_0x7f0402a8, h.class.getCanonicalName()), new int[]{i8});
        boolean z7 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z7;
    }

    /* INFO: Access modifiers changed from: private */
    public void u2() {
        int p22 = p2(q1());
        this.S1 = h.f2(l2(), p22, this.R1);
        this.Q1 = this.Y1.isChecked() ? k.P1(l2(), p22, this.R1) : this.S1;
        v2();
        w m8 = o().m();
        m8.n(f.w_res_0x7f0a01d5, this.Q1);
        m8.h();
        this.Q1.N1(new c());
    }

    /* INFO: Access modifiers changed from: private */
    public void v2() {
        String m22 = m2();
        this.X1.setContentDescription(String.format(R(j.f6034o), m22));
        this.X1.setText(m22);
    }

    /* INFO: Access modifiers changed from: private */
    public void w2(CheckableImageButton checkableImageButton) {
        this.Y1.setContentDescription(checkableImageButton.getContext().getString(this.Y1.isChecked() ? j.f6037r : j.f6039t));
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.O1);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.P1);
        a.b bVar = new a.b(this.R1);
        if (this.S1.a2() != null) {
            bVar.b(this.S1.a2().f4662h);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.T1);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.U1);
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void N0() {
        super.N0();
        Window window = Y1().getWindow();
        if (this.V1) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.Z1);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = L().getDimensionPixelOffset(e1.d.P);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.Z1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new m1.a(Y1(), rect));
        }
        u2();
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void O0() {
        this.Q1.O1();
        super.O0();
    }

    @Override // androidx.fragment.app.d
    public final Dialog U1(Bundle bundle) {
        Dialog dialog = new Dialog(q1(), p2(q1()));
        Context context = dialog.getContext();
        this.V1 = r2(context);
        int d8 = t1.b.d(context, e1.b.o_res_0x7f0400fb, i.class.getCanonicalName());
        h hVar = new h(context, null, e1.b.y_res_0x7f0402a8, k.f6061w);
        this.Z1 = hVar;
        hVar.Q(context);
        this.Z1.b0(ColorStateList.valueOf(d8));
        this.Z1.a0(a0.z(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public String m2() {
        return l2().e(p());
    }

    public final S o2() {
        return l2().a();
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.M1.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.N1.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) T();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public final void q0(Bundle bundle) {
        super.q0(bundle);
        if (bundle == null) {
            bundle = n();
        }
        this.O1 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.P1 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.R1 = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.T1 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.U1 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.W1 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        LinearLayout.LayoutParams layoutParams;
        View inflate = layoutInflater.inflate(this.V1 ? e1.h.s_res_0x7f0d0086 : e1.h.r_res_0x7f0d0085, viewGroup);
        Context context = inflate.getContext();
        if (this.V1) {
            view = inflate.findViewById(f.w_res_0x7f0a01d5);
            layoutParams = new LinearLayout.LayoutParams(n2(context), -2);
        } else {
            view = inflate.findViewById(f.x_res_0x7f0a01d6);
            layoutParams = new LinearLayout.LayoutParams(n2(context), -1);
        }
        view.setLayoutParams(layoutParams);
        TextView textView = (TextView) inflate.findViewById(f.D_res_0x7f0a01e1);
        this.X1 = textView;
        a0.v0(textView, 1);
        this.Y1 = (CheckableImageButton) inflate.findViewById(f.E_res_0x7f0a01e3);
        TextView textView2 = (TextView) inflate.findViewById(f.F_res_0x7f0a01e7);
        CharSequence charSequence = this.U1;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.T1);
        }
        q2(context);
        this.f4648a2 = (Button) inflate.findViewById(f.c_res_0x7f0a00c5);
        if (l2().k()) {
            this.f4648a2.setEnabled(true);
        } else {
            this.f4648a2.setEnabled(false);
        }
        this.f4648a2.setTag(f4645b2);
        this.f4648a2.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(f.a_res_0x7f0a0096);
        button.setTag(f4646c2);
        button.setOnClickListener(new b());
        return inflate;
    }
}

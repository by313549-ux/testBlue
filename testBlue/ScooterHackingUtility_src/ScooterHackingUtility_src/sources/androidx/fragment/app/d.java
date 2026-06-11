package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import androidx.lifecycle.m;
import androidx.lifecycle.s;

/* loaded from: classes.dex */
public class d extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private boolean D1;
    private Dialog F1;
    private boolean G1;
    private boolean H1;
    private boolean I1;

    /* renamed from: u1  reason: collision with root package name */
    private Handler f2411u1;

    /* renamed from: v1  reason: collision with root package name */
    private Runnable f2412v1 = new a();

    /* renamed from: w1  reason: collision with root package name */
    private DialogInterface.OnCancelListener f2413w1 = new b();

    /* renamed from: x1  reason: collision with root package name */
    private DialogInterface.OnDismissListener f2414x1 = new c();

    /* renamed from: y1  reason: collision with root package name */
    private int f2415y1 = 0;

    /* renamed from: z1  reason: collision with root package name */
    private int f2416z1 = 0;
    private boolean A1 = true;
    private boolean B1 = true;
    private int C1 = -1;
    private s<m> E1 = new C0036d();
    private boolean J1 = false;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            d.this.f2414x1.onDismiss(d.this.F1);
        }
    }

    /* loaded from: classes.dex */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (d.this.F1 != null) {
                d dVar = d.this;
                dVar.onCancel(dVar.F1);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (d.this.F1 != null) {
                d dVar = d.this;
                dVar.onDismiss(dVar.F1);
            }
        }
    }

    /* renamed from: androidx.fragment.app.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0036d implements s<m> {
        C0036d() {
        }

        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b */
        public void a(m mVar) {
            if (mVar != null && d.this.B1) {
                View r12 = d.this.r1();
                if (r12.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (d.this.F1 != null) {
                    if (n.G0(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + d.this.F1);
                    }
                    d.this.F1.setContentView(r12);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class e extends g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f2421a;

        e(g gVar) {
            this.f2421a = gVar;
        }

        @Override // androidx.fragment.app.g
        public View f(int i8) {
            return this.f2421a.g() ? this.f2421a.f(i8) : d.this.V1(i8);
        }

        @Override // androidx.fragment.app.g
        public boolean g() {
            return this.f2421a.g() || d.this.W1();
        }
    }

    private void R1(boolean z7, boolean z8) {
        if (!this.H1) {
            this.H1 = true;
            this.I1 = false;
            Dialog dialog = this.F1;
            if (dialog != null) {
                dialog.setOnDismissListener(null);
                this.F1.dismiss();
                if (!z8) {
                    if (Looper.myLooper() == this.f2411u1.getLooper()) {
                        onDismiss(this.F1);
                    } else {
                        this.f2411u1.post(this.f2412v1);
                    }
                }
            }
            this.G1 = true;
            if (this.C1 >= 0) {
                F().V0(this.C1, 1);
                this.C1 = -1;
                return;
            }
            w m8 = F().m();
            m8.m(this);
            if (z7) {
                m8.g();
            } else {
                m8.f();
            }
        }
    }

    private void X1(Bundle bundle) {
        if (this.B1 && !this.J1) {
            try {
                this.D1 = true;
                Dialog U1 = U1(bundle);
                this.F1 = U1;
                if (this.B1) {
                    a2(U1, this.f2415y1);
                    Context p8 = p();
                    if (p8 instanceof Activity) {
                        this.F1.setOwnerActivity((Activity) p8);
                    }
                    this.F1.setCancelable(this.A1);
                    this.F1.setOnCancelListener(this.f2413w1);
                    this.F1.setOnDismissListener(this.f2414x1);
                    this.J1 = true;
                } else {
                    this.F1 = null;
                }
            } finally {
                this.D1 = false;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        Dialog dialog = this.F1;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i8 = this.f2415y1;
        if (i8 != 0) {
            bundle.putInt("android:style", i8);
        }
        int i9 = this.f2416z1;
        if (i9 != 0) {
            bundle.putInt("android:theme", i9);
        }
        boolean z7 = this.A1;
        if (!z7) {
            bundle.putBoolean("android:cancelable", z7);
        }
        boolean z8 = this.B1;
        if (!z8) {
            bundle.putBoolean("android:showsDialog", z8);
        }
        int i10 = this.C1;
        if (i10 != -1) {
            bundle.putInt("android:backStackId", i10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void N0() {
        super.N0();
        Dialog dialog = this.F1;
        if (dialog != null) {
            this.G1 = false;
            dialog.show();
            View decorView = this.F1.getWindow().getDecorView();
            c0.a(decorView, this);
            d0.a(decorView, this);
            androidx.savedstate.d.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        Dialog dialog = this.F1;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Q0(Bundle bundle) {
        Bundle bundle2;
        super.Q0(bundle);
        if (this.F1 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.F1.onRestoreInstanceState(bundle2);
        }
    }

    public void Q1() {
        R1(false, false);
    }

    public Dialog S1() {
        return this.F1;
    }

    public int T1() {
        return this.f2416z1;
    }

    public Dialog U1(Bundle bundle) {
        if (n.G0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(q1(), T1());
    }

    View V1(int i8) {
        Dialog dialog = this.F1;
        if (dialog != null) {
            return dialog.findViewById(i8);
        }
        return null;
    }

    boolean W1() {
        return this.J1;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.Fragment
    public void X0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.X0(layoutInflater, viewGroup, bundle);
        if (this.f2247a1 == null && this.F1 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.F1.onRestoreInstanceState(bundle2);
        }
    }

    public final Dialog Y1() {
        Dialog S1 = S1();
        if (S1 != null) {
            return S1;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void Z1(int i8, int i9) {
        if (n.G0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i8 + ", " + i9);
        }
        this.f2415y1 = i8;
        if (i8 == 2 || i8 == 3) {
            this.f2416z1 = 16973913;
        }
        if (i9 != 0) {
            this.f2416z1 = i9;
        }
    }

    public void a2(Dialog dialog, int i8) {
        if (!(i8 == 1 || i8 == 2)) {
            if (i8 == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void b2(n nVar, String str) {
        this.H1 = false;
        this.I1 = true;
        w m8 = nVar.m();
        m8.d(this, str);
        m8.f();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.Fragment
    public g e() {
        return new e(super.e());
    }

    @Override // androidx.fragment.app.Fragment
    public void n0(Context context) {
        super.n0(context);
        V().g(this.E1);
        if (!this.I1) {
            this.H1 = false;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.G1) {
            if (n.G0(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            R1(true, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        this.f2411u1 = new Handler();
        this.B1 = this.Q0 == 0;
        if (bundle != null) {
            this.f2415y1 = bundle.getInt("android:style", 0);
            this.f2416z1 = bundle.getInt("android:theme", 0);
            this.A1 = bundle.getBoolean("android:cancelable", true);
            this.B1 = bundle.getBoolean("android:showsDialog", this.B1);
            this.C1 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void x0() {
        super.x0();
        Dialog dialog = this.F1;
        if (dialog != null) {
            this.G1 = true;
            dialog.setOnDismissListener(null);
            this.F1.dismiss();
            if (!this.H1) {
                onDismiss(this.F1);
            }
            this.F1 = null;
            this.J1 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y0() {
        super.y0();
        if (!this.I1 && !this.H1) {
            this.H1 = true;
        }
        V().k(this.E1);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater z0(Bundle bundle) {
        String str;
        StringBuilder sb;
        LayoutInflater z02 = super.z0(bundle);
        if (!this.B1 || this.D1) {
            if (n.G0(2)) {
                String str2 = "getting layout inflater for DialogFragment " + this;
                if (!this.B1) {
                    sb = new StringBuilder();
                    str = "mShowsDialog = false: ";
                } else {
                    sb = new StringBuilder();
                    str = "mCreatingDialog = true: ";
                }
                sb.append(str);
                sb.append(str2);
                Log.d("FragmentManager", sb.toString());
            }
            return z02;
        }
        X1(bundle);
        if (n.G0(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.F1;
        return dialog != null ? z02.cloneInContext(dialog.getContext()) : z02;
    }
}

package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.b0;
import e0.h;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final k<?> f2452a;

    private i(k<?> kVar) {
        this.f2452a = kVar;
    }

    public static i b(k<?> kVar) {
        return new i((k) h.h(kVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        k<?> kVar = this.f2452a;
        kVar.f2458g.k(kVar, kVar, fragment);
    }

    public void c() {
        this.f2452a.f2458g.z();
    }

    public void d(Configuration configuration) {
        this.f2452a.f2458g.B(configuration);
    }

    public boolean e(MenuItem menuItem) {
        return this.f2452a.f2458g.C(menuItem);
    }

    public void f() {
        this.f2452a.f2458g.D();
    }

    public boolean g(Menu menu, MenuInflater menuInflater) {
        return this.f2452a.f2458g.E(menu, menuInflater);
    }

    public void h() {
        this.f2452a.f2458g.F();
    }

    public void i() {
        this.f2452a.f2458g.H();
    }

    public void j(boolean z7) {
        this.f2452a.f2458g.I(z7);
    }

    public boolean k(MenuItem menuItem) {
        return this.f2452a.f2458g.K(menuItem);
    }

    public void l(Menu menu) {
        this.f2452a.f2458g.L(menu);
    }

    public void m() {
        this.f2452a.f2458g.N();
    }

    public void n(boolean z7) {
        this.f2452a.f2458g.O(z7);
    }

    public boolean o(Menu menu) {
        return this.f2452a.f2458g.P(menu);
    }

    public void p() {
        this.f2452a.f2458g.R();
    }

    public void q() {
        this.f2452a.f2458g.S();
    }

    public void r() {
        this.f2452a.f2458g.U();
    }

    public boolean s() {
        return this.f2452a.f2458g.b0(true);
    }

    public n t() {
        return this.f2452a.f2458g;
    }

    public void u() {
        this.f2452a.f2458g.S0();
    }

    public View v(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2452a.f2458g.v0().onCreateView(view, str, context, attributeSet);
    }

    public void w(Parcelable parcelable) {
        k<?> kVar = this.f2452a;
        if (kVar instanceof b0) {
            kVar.f2458g.g1(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    public Parcelable x() {
        return this.f2452a.f2458g.i1();
    }
}

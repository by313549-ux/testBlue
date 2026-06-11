package i;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import i.b;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class e extends b implements e.a {

    /* renamed from: d  reason: collision with root package name */
    private Context f6909d;

    /* renamed from: e  reason: collision with root package name */
    private ActionBarContextView f6910e;

    /* renamed from: g  reason: collision with root package name */
    private b.a f6911g;

    /* renamed from: h  reason: collision with root package name */
    private WeakReference<View> f6912h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f6913j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6914l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.appcompat.view.menu.e f6915m;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z7) {
        this.f6909d = context;
        this.f6910e = actionBarContextView;
        this.f6911g = aVar;
        androidx.appcompat.view.menu.e S = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).S(1);
        this.f6915m = S;
        S.R(this);
        this.f6914l = z7;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f6911g.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f6910e.l();
    }

    @Override // i.b
    public void c() {
        if (!this.f6913j) {
            this.f6913j = true;
            this.f6911g.c(this);
        }
    }

    @Override // i.b
    public View d() {
        WeakReference<View> weakReference = this.f6912h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // i.b
    public Menu e() {
        return this.f6915m;
    }

    @Override // i.b
    public MenuInflater f() {
        return new g(this.f6910e.getContext());
    }

    @Override // i.b
    public CharSequence g() {
        return this.f6910e.getSubtitle();
    }

    @Override // i.b
    public CharSequence i() {
        return this.f6910e.getTitle();
    }

    @Override // i.b
    public void k() {
        this.f6911g.b(this, this.f6915m);
    }

    @Override // i.b
    public boolean l() {
        return this.f6910e.j();
    }

    @Override // i.b
    public void m(View view) {
        this.f6910e.setCustomView(view);
        this.f6912h = view != null ? new WeakReference<>(view) : null;
    }

    @Override // i.b
    public void n(int i8) {
        o(this.f6909d.getString(i8));
    }

    @Override // i.b
    public void o(CharSequence charSequence) {
        this.f6910e.setSubtitle(charSequence);
    }

    @Override // i.b
    public void q(int i8) {
        r(this.f6909d.getString(i8));
    }

    @Override // i.b
    public void r(CharSequence charSequence) {
        this.f6910e.setTitle(charSequence);
    }

    @Override // i.b
    public void s(boolean z7) {
        super.s(z7);
        this.f6910e.setTitleOptional(z7);
    }
}

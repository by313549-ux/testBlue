package p1;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final View f9322a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f9323b = false;

    /* renamed from: c  reason: collision with root package name */
    private int f9324c = 0;

    public b(a aVar) {
        this.f9322a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f9322a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).g(this.f9322a);
        }
    }

    public int b() {
        return this.f9324c;
    }

    public boolean c() {
        return this.f9323b;
    }

    public void d(Bundle bundle) {
        this.f9323b = bundle.getBoolean("expanded", false);
        this.f9324c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f9323b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f9323b);
        bundle.putInt("expandedComponentIdHint", this.f9324c);
        return bundle;
    }

    public void f(int i8) {
        this.f9324c = i8;
    }
}

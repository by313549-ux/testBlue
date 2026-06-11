package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2003a;

    /* renamed from: b  reason: collision with root package name */
    private a f2004b;

    /* renamed from: c  reason: collision with root package name */
    private AbstractC0028b f2005c;

    /* loaded from: classes.dex */
    public interface a {
    }

    /* renamed from: androidx.core.view.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0028b {
        void onActionProviderVisibilityChanged(boolean z7);
    }

    public b(Context context) {
        this.f2003a = context;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public void f(SubMenu subMenu) {
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f2005c = null;
        this.f2004b = null;
    }

    public void i(a aVar) {
        this.f2004b = aVar;
    }

    public void j(AbstractC0028b bVar) {
        if (!(this.f2005c == null || bVar == null)) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f2005c = bVar;
    }
}

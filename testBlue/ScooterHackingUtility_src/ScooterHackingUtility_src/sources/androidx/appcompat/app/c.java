package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.e1;
import androidx.core.app.g;
import androidx.core.app.n;
import androidx.fragment.app.e;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.d;
import i.b;

/* loaded from: classes.dex */
public class c extends e implements e.a, n.a {
    private Resources K0;
    private d Q;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements SavedStateRegistry.b {
        a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.N().u(bundle);
            return bundle;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements b.b {
        b() {
        }

        @Override // b.b
        public void a(Context context) {
            d N = c.this.N();
            N.n();
            N.q(c.this.d().a("androidx:appcompat"));
        }
    }

    public c() {
        P();
    }

    private void A() {
        c0.a(getWindow().getDecorView(), this);
        d0.a(getWindow().getDecorView(), this);
        d.a(getWindow().getDecorView(), this);
    }

    private void P() {
        d().d("androidx:appcompat", new a());
        y(new b());
    }

    private boolean V(KeyEvent keyEvent) {
        Window window;
        return Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // androidx.fragment.app.e
    public void M() {
        N().o();
    }

    public d N() {
        if (this.Q == null) {
            this.Q = d.g(this, this);
        }
        return this.Q;
    }

    public a O() {
        return N().m();
    }

    public void Q(n nVar) {
        nVar.b(this);
    }

    /* INFO: Access modifiers changed from: protected */
    public void R(int i8) {
    }

    public void S(n nVar) {
    }

    @Deprecated
    public void T() {
    }

    public boolean U() {
        Intent n8 = n();
        if (n8 == null) {
            return false;
        }
        if (Y(n8)) {
            n d8 = n.d(this);
            Q(d8);
            S(d8);
            d8.e();
            try {
                androidx.core.app.a.i(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        } else {
            X(n8);
            return true;
        }
    }

    public void W(Toolbar toolbar) {
        N().D(toolbar);
    }

    public void X(Intent intent) {
        g.e(this, intent);
    }

    public boolean Y(Intent intent) {
        return g.f(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A();
        N().d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(N().f(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        a O = O();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (O == null || !O.g()) {
            super.closeOptionsMenu();
        }
    }

    @Override // androidx.core.app.f, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a O = O();
        if (keyCode != 82 || O == null || !O.p(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i8) {
        return (T) N().i(i8);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return N().l();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.K0 == null && e1.c()) {
            this.K0 = new e1(this, super.getResources());
        }
        Resources resources = this.K0;
        return resources == null ? super.getResources() : resources;
    }

    @Override // e.a
    public void h(i.b bVar) {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        N().o();
    }

    @Override // androidx.core.app.n.a
    public Intent n() {
        return g.a(this);
    }

    @Override // e.a
    public void o(i.b bVar) {
    }

    @Override // androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.K0 != null) {
            this.K0.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        N().p(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        T();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        N().r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (V(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // androidx.fragment.app.e, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        a O = O();
        if (menuItem.getItemId() != 16908332 || O == null || (O.j() & 4) == 0) {
            return false;
        }
        return U();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i8, Menu menu) {
        return super.onMenuOpened(i8, menu);
    }

    @Override // androidx.fragment.app.e, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i8, Menu menu) {
        super.onPanelClosed(i8, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        N().s(bundle);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        N().t();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, android.app.Activity
    public void onStart() {
        super.onStart();
        N().v();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        super.onStop();
        N().w();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i8) {
        super.onTitleChanged(charSequence, i8);
        N().F(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        a O = O();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (O == null || !O.q()) {
            super.openOptionsMenu();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i8) {
        A();
        N().A(i8);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        A();
        N().B(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A();
        N().C(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i8) {
        super.setTheme(i8);
        N().E(i8);
    }

    @Override // e.a
    public i.b u(b.a aVar) {
        return null;
    }
}

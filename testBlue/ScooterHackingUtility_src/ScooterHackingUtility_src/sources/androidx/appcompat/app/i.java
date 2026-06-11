package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.a;
import androidx.appcompat.app.e;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.f0;
import androidx.core.view.a0;
import e0.h;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends a {

    /* renamed from: a  reason: collision with root package name */
    final f0 f461a;

    /* renamed from: b  reason: collision with root package name */
    final Window.Callback f462b;

    /* renamed from: d  reason: collision with root package name */
    boolean f464d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f465e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f466f;

    /* renamed from: i  reason: collision with root package name */
    private final Toolbar.f f469i;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<a.b> f467g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f468h = new a();

    /* renamed from: c  reason: collision with root package name */
    final e.h f463c = new e();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.z();
        }
    }

    /* loaded from: classes.dex */
    class b implements Toolbar.f {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.f
        public boolean onMenuItemClick(MenuItem menuItem) {
            return i.this.f462b.onMenuItemSelected(0, menuItem);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c implements j.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f472a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z7) {
            if (!this.f472a) {
                this.f472a = true;
                i.this.f461a.i();
                i.this.f462b.onPanelClosed(108, eVar);
                this.f472a = false;
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            i.this.f462b.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (i.this.f461a.c()) {
                i.this.f462b.onPanelClosed(108, eVar);
            } else if (i.this.f462b.onPreparePanel(0, null, eVar)) {
                i.this.f462b.onMenuOpened(108, eVar);
            }
        }
    }

    /* loaded from: classes.dex */
    private class e implements e.h {
        e() {
        }

        @Override // androidx.appcompat.app.e.h
        public boolean a(int i8) {
            if (i8 != 0) {
                return false;
            }
            i iVar = i.this;
            if (iVar.f464d) {
                return false;
            }
            iVar.f461a.g();
            i.this.f464d = true;
            return false;
        }

        @Override // androidx.appcompat.app.e.h
        public View onCreatePanelView(int i8) {
            if (i8 == 0) {
                return new View(i.this.f461a.d());
            }
            return null;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public i(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f469i = bVar;
        h.g(toolbar);
        a1 a1Var = new a1(toolbar, false);
        this.f461a = a1Var;
        this.f462b = (Window.Callback) h.g(callback);
        a1Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        a1Var.setWindowTitle(charSequence);
    }

    private Menu y() {
        if (!this.f465e) {
            this.f461a.j(new c(), new d());
            this.f465e = true;
        }
        return this.f461a.m();
    }

    public void A(int i8, int i9) {
        this.f461a.x((i8 & i9) | ((~i9) & this.f461a.k()));
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        return this.f461a.e();
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        if (!this.f461a.u()) {
            return false;
        }
        this.f461a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z7) {
        if (z7 != this.f466f) {
            this.f466f = z7;
            int size = this.f467g.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f467g.get(i8).a(z7);
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f461a.k();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        return this.f461a.d();
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f461a.p().removeCallbacks(this.f468h);
        a0.k0(this.f461a.p(), this.f468h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.a
    public void n() {
        this.f461a.p().removeCallbacks(this.f468h);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i8, KeyEvent keyEvent) {
        Menu y7 = y();
        if (y7 == null) {
            return false;
        }
        boolean z7 = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z7 = false;
        }
        y7.setQwertyMode(z7);
        return y7.performShortcut(i8, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean q() {
        return this.f461a.f();
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z7) {
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z7) {
        A(z7 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z7) {
        A(z7 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z7) {
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f461a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f461a.setWindowTitle(charSequence);
    }

    void z() {
        Menu y7 = y();
        androidx.appcompat.view.menu.e eVar = y7 instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) y7 : null;
        if (eVar != null) {
            eVar.d0();
        }
        try {
            y7.clear();
            if (!this.f462b.onCreatePanelMenu(0, y7) || !this.f462b.onPreparePanel(0, null, y7)) {
                y7.clear();
            }
        } finally {
            if (eVar != null) {
                eVar.c0();
            }
        }
    }
}

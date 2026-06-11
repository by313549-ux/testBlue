package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.d;
import androidx.core.app.a;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class e extends ComponentActivity implements a.c, a.e {

    /* renamed from: y  reason: collision with root package name */
    boolean f2425y;

    /* renamed from: z  reason: collision with root package name */
    boolean f2426z;

    /* renamed from: q  reason: collision with root package name */
    final i f2423q = i.b(new c());

    /* renamed from: x  reason: collision with root package name */
    final n f2424x = new n(this);
    boolean H = true;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements SavedStateRegistry.b {
        a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            e.this.H();
            e.this.f2424x.h(i.b.ON_STOP);
            Parcelable x7 = e.this.f2423q.x();
            if (x7 != null) {
                bundle.putParcelable("android:support:fragments", x7);
            }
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
            e.this.f2423q.a(null);
            Bundle a8 = e.this.d().a("android:support:fragments");
            if (a8 != null) {
                e.this.f2423q.w(a8.getParcelable("android:support:fragments"));
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends k<e> implements b0, androidx.activity.c, d, r {
        public c() {
            super(e.this);
        }

        @Override // androidx.lifecycle.m
        public i a() {
            return e.this.f2424x;
        }

        @Override // androidx.fragment.app.r
        public void b(n nVar, Fragment fragment) {
            e.this.J(fragment);
        }

        @Override // androidx.activity.c
        public OnBackPressedDispatcher c() {
            return e.this.c();
        }

        @Override // androidx.fragment.app.k, androidx.fragment.app.g
        public View f(int i8) {
            return e.this.findViewById(i8);
        }

        @Override // androidx.fragment.app.k, androidx.fragment.app.g
        public boolean g() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.result.d
        public ActivityResultRegistry j() {
            return e.this.j();
        }

        @Override // androidx.fragment.app.k
        public void l(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            e.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.k
        public LayoutInflater n() {
            return e.this.getLayoutInflater().cloneInContext(e.this);
        }

        @Override // androidx.fragment.app.k
        public boolean o(Fragment fragment) {
            return !e.this.isFinishing();
        }

        @Override // androidx.lifecycle.b0
        public a0 q() {
            return e.this.q();
        }

        @Override // androidx.fragment.app.k
        public void r() {
            e.this.M();
        }

        /* renamed from: s */
        public e m() {
            return e.this;
        }
    }

    public e() {
        G();
    }

    private void G() {
        d().d("android:support:fragments", new a());
        y(new b());
    }

    private static boolean I(n nVar, i.c cVar) {
        boolean z7 = false;
        for (Fragment fragment : nVar.t0()) {
            if (fragment != null) {
                if (fragment.z() != null) {
                    z7 |= I(fragment.o(), cVar);
                }
                a0 a0Var = fragment.f2267m1;
                if (a0Var != null && a0Var.a().b().a(i.c.STARTED)) {
                    fragment.f2267m1.i(cVar);
                    z7 = true;
                }
                if (fragment.f2265l1.b().a(i.c.STARTED)) {
                    fragment.f2265l1.o(cVar);
                    z7 = true;
                }
            }
        }
        return z7;
    }

    final View E(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2423q.v(view, str, context, attributeSet);
    }

    public n F() {
        return this.f2423q.t();
    }

    void H() {
        do {
        } while (I(F(), i.c.CREATED));
    }

    @Deprecated
    public void J(Fragment fragment) {
    }

    @Deprecated
    protected boolean K(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    protected void L() {
        this.f2424x.h(i.b.ON_RESUME);
        this.f2423q.p();
    }

    @Deprecated
    public void M() {
        invalidateOptionsMenu();
    }

    @Override // androidx.core.app.a.e
    @Deprecated
    public final void b(int i8) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f2425y);
        printWriter.print(" mResumed=");
        printWriter.print(this.f2426z);
        printWriter.print(" mStopped=");
        printWriter.print(this.H);
        if (getApplication() != null) {
            androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f2423q.t().X(str, fileDescriptor, printWriter, strArr);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i8, int i9, Intent intent) {
        this.f2423q.u();
        super.onActivityResult(i8, i9, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f2423q.u();
        super.onConfigurationChanged(configuration);
        this.f2423q.d(configuration);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2424x.h(i.b.ON_CREATE);
        this.f2423q.f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i8, Menu menu) {
        return i8 == 0 ? super.onCreatePanelMenu(i8, menu) | this.f2423q.g(menu, getMenuInflater()) : super.onCreatePanelMenu(i8, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View E = E(view, str, context, attributeSet);
        return E == null ? super.onCreateView(view, str, context, attributeSet) : E;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View E = E(null, str, context, attributeSet);
        return E == null ? super.onCreateView(str, context, attributeSet) : E;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f2423q.h();
        this.f2424x.h(i.b.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f2423q.i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        if (i8 == 0) {
            return this.f2423q.k(menuItem);
        }
        if (i8 != 6) {
            return false;
        }
        return this.f2423q.e(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z7) {
        this.f2423q.j(z7);
    }

    @Override // android.app.Activity
    protected void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.f2423q.u();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i8, Menu menu) {
        if (i8 == 0) {
            this.f2423q.l(menu);
        }
        super.onPanelClosed(i8, menu);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f2426z = false;
        this.f2423q.m();
        this.f2424x.h(i.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z7) {
        this.f2423q.n(z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        L();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i8, View view, Menu menu) {
        return i8 == 0 ? K(view, menu) | this.f2423q.o(menu) : super.onPreparePanel(i8, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        this.f2423q.u();
        super.onRequestPermissionsResult(i8, strArr, iArr);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
        this.f2423q.u();
        super.onResume();
        this.f2426z = true;
        this.f2423q.s();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStart() {
        this.f2423q.u();
        super.onStart();
        this.H = false;
        if (!this.f2425y) {
            this.f2425y = true;
            this.f2423q.c();
        }
        this.f2423q.s();
        this.f2424x.h(i.b.ON_START);
        this.f2423q.q();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f2423q.u();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.H = true;
        H();
        this.f2423q.r();
        this.f2424x.h(i.b.ON_STOP);
    }
}

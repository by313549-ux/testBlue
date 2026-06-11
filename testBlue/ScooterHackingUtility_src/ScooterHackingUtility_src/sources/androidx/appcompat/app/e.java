package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.i0;
import androidx.appcompat.widget.y0;
import androidx.core.view.a0;
import androidx.core.view.f;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.j0;
import androidx.lifecycle.i;
import i.b;
import i.f;
import java.lang.Thread;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import w.h;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e extends d implements e.a, LayoutInflater.Factory2 {

    /* renamed from: u1  reason: collision with root package name */
    private static final n.g<String, Integer> f360u1 = new n.g<>();

    /* renamed from: v1  reason: collision with root package name */
    private static final boolean f361v1;

    /* renamed from: w1  reason: collision with root package name */
    private static final int[] f362w1;

    /* renamed from: x1  reason: collision with root package name */
    private static final boolean f363x1;

    /* renamed from: y1  reason: collision with root package name */
    private static final boolean f364y1;

    /* renamed from: z1  reason: collision with root package name */
    private static boolean f365z1;
    ActionBarContextView H;
    Runnable K0;
    f0 L0;
    private boolean M0;
    private boolean N0;
    ViewGroup O0;
    private TextView P0;
    PopupWindow Q;
    private View Q0;
    private boolean R0;
    private boolean S0;
    boolean T0;
    boolean U0;
    boolean V0;
    boolean W0;
    boolean X0;
    private boolean Y0;
    private u[] Z0;

    /* renamed from: a1  reason: collision with root package name */
    private u f366a1;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f367b1;

    /* renamed from: c1  reason: collision with root package name */
    private boolean f368c1;

    /* renamed from: d1  reason: collision with root package name */
    private boolean f369d1;

    /* renamed from: e  reason: collision with root package name */
    final Object f370e;

    /* renamed from: e1  reason: collision with root package name */
    boolean f371e1;

    /* renamed from: f1  reason: collision with root package name */
    private Configuration f372f1;

    /* renamed from: g  reason: collision with root package name */
    final Context f373g;

    /* renamed from: g1  reason: collision with root package name */
    private int f374g1;

    /* renamed from: h  reason: collision with root package name */
    Window f375h;

    /* renamed from: h1  reason: collision with root package name */
    private int f376h1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f377i1;

    /* renamed from: j  reason: collision with root package name */
    private o f378j;

    /* renamed from: j1  reason: collision with root package name */
    private boolean f379j1;

    /* renamed from: k1  reason: collision with root package name */
    private q f380k1;

    /* renamed from: l  reason: collision with root package name */
    final e.a f381l;

    /* renamed from: l1  reason: collision with root package name */
    private q f382l1;

    /* renamed from: m  reason: collision with root package name */
    a f383m;

    /* renamed from: m1  reason: collision with root package name */
    boolean f384m1;

    /* renamed from: n  reason: collision with root package name */
    MenuInflater f385n;

    /* renamed from: n1  reason: collision with root package name */
    int f386n1;

    /* renamed from: o1  reason: collision with root package name */
    private final Runnable f387o1;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f388p;

    /* renamed from: p1  reason: collision with root package name */
    private boolean f389p1;

    /* renamed from: q  reason: collision with root package name */
    private e0 f390q;

    /* renamed from: q1  reason: collision with root package name */
    private Rect f391q1;

    /* renamed from: r1  reason: collision with root package name */
    private Rect f392r1;

    /* renamed from: s1  reason: collision with root package name */
    private f f393s1;

    /* renamed from: t1  reason: collision with root package name */
    private g f394t1;

    /* renamed from: x  reason: collision with root package name */
    private i f395x;

    /* renamed from: y  reason: collision with root package name */
    private v f396y;

    /* renamed from: z  reason: collision with root package name */
    i.b f397z;

    /* loaded from: classes.dex */
    class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f398a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f398a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (a(th)) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                notFoundException.initCause(th.getCause());
                notFoundException.setStackTrace(th.getStackTrace());
                this.f398a.uncaughtException(thread, notFoundException);
                return;
            }
            this.f398a.uncaughtException(thread, th);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            if ((eVar.f386n1 & 1) != 0) {
                eVar.V(0);
            }
            e eVar2 = e.this;
            if ((eVar2.f386n1 & 4096) != 0) {
                eVar2.V(108);
            }
            e eVar3 = e.this;
            eVar3.f384m1 = false;
            eVar3.f386n1 = 0;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements androidx.core.view.t {
        c() {
        }

        @Override // androidx.core.view.t
        public j0 a(View view, j0 j0Var) {
            int l8 = j0Var.l();
            int M0 = e.this.M0(j0Var, null);
            if (l8 != M0) {
                j0Var = j0Var.p(j0Var.j(), M0, j0Var.k(), j0Var.i());
            }
            return a0.e0(view, j0Var);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements i0.a {
        d() {
        }

        @Override // androidx.appcompat.widget.i0.a
        public void a(Rect rect) {
            rect.top = e.this.M0(null, rect);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0015e implements ContentFrameLayout.a {
        C0015e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            e.this.T();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* loaded from: classes.dex */
        class a extends h0 {
            a() {
            }

            @Override // androidx.core.view.g0
            public void a(View view) {
                e.this.H.setAlpha(1.0f);
                e.this.L0.f(null);
                e.this.L0 = null;
            }

            @Override // androidx.core.view.h0, androidx.core.view.g0
            public void b(View view) {
                e.this.H.setVisibility(0);
            }
        }

        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.Q.showAtLocation(eVar.H, 55, 0, 0);
            e.this.W();
            if (e.this.E0()) {
                e.this.H.setAlpha(0.0f);
                e eVar2 = e.this;
                eVar2.L0 = a0.e(eVar2.H).a(1.0f);
                e.this.L0.f(new a());
                return;
            }
            e.this.H.setAlpha(1.0f);
            e.this.H.setVisibility(0);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g extends h0 {
        g() {
        }

        @Override // androidx.core.view.g0
        public void a(View view) {
            e.this.H.setAlpha(1.0f);
            e.this.L0.f(null);
            e.this.L0 = null;
        }

        @Override // androidx.core.view.h0, androidx.core.view.g0
        public void b(View view) {
            e.this.H.setVisibility(0);
            if (e.this.H.getParent() instanceof View) {
                a0.p0((View) e.this.H.getParent());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface h {
        boolean a(int i8);

        View onCreatePanelView(int i8);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class i implements j.a {
        i() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z7) {
            e.this.M(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback g02 = e.this.g0();
            if (g02 == null) {
                return true;
            }
            g02.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private b.a f407a;

        /* loaded from: classes.dex */
        class a extends h0 {
            a() {
            }

            @Override // androidx.core.view.g0
            public void a(View view) {
                e.this.H.setVisibility(8);
                e eVar = e.this;
                PopupWindow popupWindow = eVar.Q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (eVar.H.getParent() instanceof View) {
                    a0.p0((View) e.this.H.getParent());
                }
                e.this.H.k();
                e.this.L0.f(null);
                e eVar2 = e.this;
                eVar2.L0 = null;
                a0.p0(eVar2.O0);
            }
        }

        public j(b.a aVar) {
            this.f407a = aVar;
        }

        @Override // i.b.a
        public boolean a(i.b bVar, MenuItem menuItem) {
            return this.f407a.a(bVar, menuItem);
        }

        @Override // i.b.a
        public boolean b(i.b bVar, Menu menu) {
            a0.p0(e.this.O0);
            return this.f407a.b(bVar, menu);
        }

        @Override // i.b.a
        public void c(i.b bVar) {
            this.f407a.c(bVar);
            e eVar = e.this;
            if (eVar.Q != null) {
                eVar.f375h.getDecorView().removeCallbacks(e.this.K0);
            }
            e eVar2 = e.this;
            if (eVar2.H != null) {
                eVar2.W();
                e eVar3 = e.this;
                eVar3.L0 = a0.e(eVar3.H).a(0.0f);
                e.this.L0.f(new a());
            }
            e eVar4 = e.this;
            e.a aVar = eVar4.f381l;
            if (aVar != null) {
                aVar.h(eVar4.f397z);
            }
            e eVar5 = e.this;
            eVar5.f397z = null;
            a0.p0(eVar5.O0);
        }

        @Override // i.b.a
        public boolean d(i.b bVar, Menu menu) {
            return this.f407a.d(bVar, menu);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i8 = configuration.densityDpi;
            int i9 = configuration2.densityDpi;
            if (i8 != i9) {
                configuration3.densityDpi = i9;
            }
        }
    }

    /* loaded from: classes.dex */
    static class l {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class n {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i8 = configuration.colorMode & 3;
            int i9 = configuration2.colorMode;
            if (i8 != (i9 & 3)) {
                configuration3.colorMode |= i9 & 3;
            }
            int i10 = configuration.colorMode & 12;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 12)) {
                configuration3.colorMode |= i11 & 12;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class o extends i.i {

        /* renamed from: c  reason: collision with root package name */
        private h f410c;

        o(Window.Callback callback) {
            super(callback);
        }

        void b(h hVar) {
            this.f410c = hVar;
        }

        final ActionMode c(ActionMode.Callback callback) {
            f.a aVar = new f.a(e.this.f373g, callback);
            i.b G0 = e.this.G0(aVar);
            if (G0 != null) {
                return aVar.e(G0);
            }
            return null;
        }

        @Override // i.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return e.this.U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // i.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || e.this.s0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // i.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i8, Menu menu) {
            if (i8 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i8, menu);
            }
            return false;
        }

        @Override // i.i, android.view.Window.Callback
        public View onCreatePanelView(int i8) {
            View onCreatePanelView;
            h hVar = this.f410c;
            return (hVar == null || (onCreatePanelView = hVar.onCreatePanelView(i8)) == null) ? super.onCreatePanelView(i8) : onCreatePanelView;
        }

        @Override // i.i, android.view.Window.Callback
        public boolean onMenuOpened(int i8, Menu menu) {
            super.onMenuOpened(i8, menu);
            e.this.v0(i8);
            return true;
        }

        @Override // i.i, android.view.Window.Callback
        public void onPanelClosed(int i8, Menu menu) {
            super.onPanelClosed(i8, menu);
            e.this.w0(i8);
        }

        @Override // i.i, android.view.Window.Callback
        public boolean onPreparePanel(int i8, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i8 == 0 && eVar == null) {
                return false;
            }
            boolean z7 = true;
            if (eVar != null) {
                eVar.a0(true);
            }
            h hVar = this.f410c;
            if (hVar == null || !hVar.a(i8)) {
                z7 = false;
            }
            if (!z7) {
                z7 = super.onPreparePanel(i8, view, menu);
            }
            if (eVar != null) {
                eVar.a0(false);
            }
            return z7;
        }

        @Override // i.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i8) {
            androidx.appcompat.view.menu.e eVar;
            u e02 = e.this.e0(0, true);
            if (e02 == null || (eVar = e02.f429j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i8);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i8);
            }
        }

        @Override // i.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return e.this.n0() ? c(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // i.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i8) {
            return (!e.this.n0() || i8 != 0) ? super.onWindowStartingActionMode(callback, i8) : c(callback);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class p extends q {

        /* renamed from: c  reason: collision with root package name */
        private final PowerManager f412c;

        p(Context context) {
            super();
            this.f412c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.e.q
        IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.e.q
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !l.a(this.f412c)) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.e.q
        public void d() {
            e.this.G();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public abstract class q {

        /* renamed from: a  reason: collision with root package name */
        private BroadcastReceiver f414a;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f414a;
            if (broadcastReceiver != null) {
                try {
                    e.this.f373g.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f414a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b8 = b();
            if (b8 != null && b8.countActions() != 0) {
                if (this.f414a == null) {
                    this.f414a = new a();
                }
                e.this.f373g.registerReceiver(this.f414a, b8);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class r extends q {

        /* renamed from: c  reason: collision with root package name */
        private final k f417c;

        r(k kVar) {
            super();
            this.f417c = kVar;
        }

        @Override // androidx.appcompat.app.e.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.e.q
        public int c() {
            return this.f417c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.e.q
        public void d() {
            e.this.G();
        }
    }

    /* loaded from: classes.dex */
    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean c(int i8, int i9) {
            return i8 < -5 || i9 < -5 || i8 > getWidth() + 5 || i9 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return e.this.U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            e.this.O(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i8) {
            setBackgroundDrawable(f.a.b(getContext(), i8));
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class u {

        /* renamed from: a  reason: collision with root package name */
        int f420a;

        /* renamed from: b  reason: collision with root package name */
        int f421b;

        /* renamed from: c  reason: collision with root package name */
        int f422c;

        /* renamed from: d  reason: collision with root package name */
        int f423d;

        /* renamed from: e  reason: collision with root package name */
        int f424e;

        /* renamed from: f  reason: collision with root package name */
        int f425f;

        /* renamed from: g  reason: collision with root package name */
        ViewGroup f426g;

        /* renamed from: h  reason: collision with root package name */
        View f427h;

        /* renamed from: i  reason: collision with root package name */
        View f428i;

        /* renamed from: j  reason: collision with root package name */
        androidx.appcompat.view.menu.e f429j;

        /* renamed from: k  reason: collision with root package name */
        androidx.appcompat.view.menu.c f430k;

        /* renamed from: l  reason: collision with root package name */
        Context f431l;

        /* renamed from: m  reason: collision with root package name */
        boolean f432m;

        /* renamed from: n  reason: collision with root package name */
        boolean f433n;

        /* renamed from: o  reason: collision with root package name */
        boolean f434o;

        /* renamed from: p  reason: collision with root package name */
        public boolean f435p;

        /* renamed from: q  reason: collision with root package name */
        boolean f436q = false;

        /* renamed from: r  reason: collision with root package name */
        boolean f437r;

        /* renamed from: s  reason: collision with root package name */
        Bundle f438s;

        u(int i8) {
            this.f420a = i8;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f429j == null) {
                return null;
            }
            if (this.f430k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f431l, d.g.j_res_0x7f0d0010);
                this.f430k = cVar;
                cVar.h(aVar);
                this.f429j.b(this.f430k);
            }
            return this.f430k.g(this.f426g);
        }

        public boolean b() {
            if (this.f427h == null) {
                return false;
            }
            return this.f428i != null || this.f430k.b().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f429j;
            if (eVar != eVar2) {
                if (eVar2 != null) {
                    eVar2.O(this.f430k);
                }
                this.f429j = eVar;
                if (eVar != null && (cVar = this.f430k) != null) {
                    eVar.b(cVar);
                }
            }
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(d.a.a_res_0x7f040004, typedValue, true);
            int i8 = typedValue.resourceId;
            if (i8 != 0) {
                newTheme.applyStyle(i8, true);
            }
            newTheme.resolveAttribute(d.a.F, typedValue, true);
            int i9 = typedValue.resourceId;
            if (i9 == 0) {
                i9 = d.i.b_res_0x7f130212;
            }
            newTheme.applyStyle(i9, true);
            i.d dVar = new i.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f431l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(d.j.f5584y0);
            this.f421b = obtainStyledAttributes.getResourceId(d.j.B0, 0);
            this.f425f = obtainStyledAttributes.getResourceId(d.j.A0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class v implements j.a {
        v() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z7) {
            androidx.appcompat.view.menu.e D = eVar.D();
            boolean z8 = D != eVar;
            e eVar2 = e.this;
            if (z8) {
                eVar = D;
            }
            u Z = eVar2.Z(eVar);
            if (Z == null) {
                return;
            }
            if (z8) {
                e.this.L(Z.f420a, Z, D);
                e.this.P(Z, true);
                return;
            }
            e.this.P(Z, z7);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback g02;
            if (eVar != eVar.D()) {
                return true;
            }
            e eVar2 = e.this;
            if (!eVar2.T0 || (g02 = eVar2.g0()) == null || e.this.f371e1) {
                return true;
            }
            g02.onMenuOpened(108, eVar);
            return true;
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        boolean z7 = false;
        boolean z8 = i8 < 21;
        f361v1 = z8;
        f362w1 = new int[]{16842836};
        f363x1 = !"robolectric".equals(Build.FINGERPRINT);
        if (i8 >= 17) {
            z7 = true;
        }
        f364y1 = z7;
        if (z8 && !f365z1) {
            Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
            f365z1 = true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public e(Activity activity, e.a aVar) {
        this(activity, null, aVar, activity);
    }

    /* INFO: Access modifiers changed from: package-private */
    public e(Dialog dialog, e.a aVar) {
        this(dialog.getContext(), dialog.getWindow(), aVar, dialog);
    }

    private e(Context context, Window window, e.a aVar, Object obj) {
        n.g<String, Integer> gVar;
        Integer num;
        c J0;
        this.L0 = null;
        this.M0 = true;
        this.f374g1 = -100;
        this.f387o1 = new b();
        this.f373g = context;
        this.f381l = aVar;
        this.f370e = obj;
        if (this.f374g1 == -100 && (obj instanceof Dialog) && (J0 = J0()) != null) {
            this.f374g1 = J0.N().k();
        }
        if (this.f374g1 == -100 && (num = (gVar = f360u1).get(obj.getClass().getName())) != null) {
            this.f374g1 = num.intValue();
            gVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            J(window);
        }
        androidx.appcompat.widget.j.h();
    }

    private boolean A0(u uVar, int i8, KeyEvent keyEvent, int i9) {
        androidx.appcompat.view.menu.e eVar;
        boolean z7 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.f432m || B0(uVar, keyEvent)) && (eVar = uVar.f429j) != null) {
            z7 = eVar.performShortcut(i8, keyEvent, i9);
        }
        if (z7 && (i9 & 1) == 0 && this.f390q == null) {
            P(uVar, true);
        }
        return z7;
    }

    private boolean B0(u uVar, KeyEvent keyEvent) {
        e0 e0Var;
        e0 e0Var2;
        e0 e0Var3;
        if (this.f371e1) {
            return false;
        }
        if (uVar.f432m) {
            return true;
        }
        u uVar2 = this.f366a1;
        if (!(uVar2 == null || uVar2 == uVar)) {
            P(uVar2, false);
        }
        Window.Callback g02 = g0();
        if (g02 != null) {
            uVar.f428i = g02.onCreatePanelView(uVar.f420a);
        }
        int i8 = uVar.f420a;
        boolean z7 = i8 == 0 || i8 == 108;
        if (z7 && (e0Var3 = this.f390q) != null) {
            e0Var3.g();
        }
        if (uVar.f428i == null && (!z7 || !(z0() instanceof i))) {
            androidx.appcompat.view.menu.e eVar = uVar.f429j;
            if (eVar == null || uVar.f437r) {
                if (eVar == null && (!k0(uVar) || uVar.f429j == null)) {
                    return false;
                }
                if (z7 && this.f390q != null) {
                    if (this.f395x == null) {
                        this.f395x = new i();
                    }
                    this.f390q.a(uVar.f429j, this.f395x);
                }
                uVar.f429j.d0();
                if (!g02.onCreatePanelMenu(uVar.f420a, uVar.f429j)) {
                    uVar.c(null);
                    if (z7 && (e0Var2 = this.f390q) != null) {
                        e0Var2.a(null, this.f395x);
                    }
                    return false;
                }
                uVar.f437r = false;
            }
            uVar.f429j.d0();
            Bundle bundle = uVar.f438s;
            if (bundle != null) {
                uVar.f429j.P(bundle);
                uVar.f438s = null;
            }
            if (!g02.onPreparePanel(0, uVar.f428i, uVar.f429j)) {
                if (z7 && (e0Var = this.f390q) != null) {
                    e0Var.a(null, this.f395x);
                }
                uVar.f429j.c0();
                return false;
            }
            boolean z8 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            uVar.f435p = z8;
            uVar.f429j.setQwertyMode(z8);
            uVar.f429j.c0();
        }
        uVar.f432m = true;
        uVar.f433n = false;
        this.f366a1 = uVar;
        return true;
    }

    private void C0(boolean z7) {
        e0 e0Var = this.f390q;
        if (e0Var == null || !e0Var.h() || (ViewConfiguration.get(this.f373g).hasPermanentMenuKey() && !this.f390q.b())) {
            u e02 = e0(0, true);
            e02.f436q = true;
            P(e02, false);
            y0(e02, null);
            return;
        }
        Window.Callback g02 = g0();
        if (this.f390q.c() && z7) {
            this.f390q.e();
            if (!this.f371e1) {
                g02.onPanelClosed(108, e0(0, true).f429j);
            }
        } else if (g02 != null && !this.f371e1) {
            if (this.f384m1 && (this.f386n1 & 1) != 0) {
                this.f375h.getDecorView().removeCallbacks(this.f387o1);
                this.f387o1.run();
            }
            u e03 = e0(0, true);
            androidx.appcompat.view.menu.e eVar = e03.f429j;
            if (eVar != null && !e03.f437r && g02.onPreparePanel(0, e03.f428i, eVar)) {
                g02.onMenuOpened(108, e03.f429j);
                this.f390q.f();
            }
        }
    }

    private int D0(int i8) {
        if (i8 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i8 != 9) {
            return i8;
        } else {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        }
    }

    private boolean F0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f375h.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || a0.V((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private boolean H(boolean z7) {
        if (this.f371e1) {
            return false;
        }
        int K = K();
        boolean K0 = K0(o0(this.f373g, K), z7);
        if (K == 0) {
            d0(this.f373g).e();
        } else {
            q qVar = this.f380k1;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (K == 3) {
            c0(this.f373g).e();
        } else {
            q qVar2 = this.f382l1;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return K0;
    }

    private void I() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.O0.findViewById(16908290);
        View decorView = this.f375h.getDecorView();
        contentFrameLayout.b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f373g.obtainStyledAttributes(d.j.f5584y0);
        obtainStyledAttributes.getValue(d.j.K0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(d.j.L0, contentFrameLayout.getMinWidthMinor());
        int i8 = d.j.I0;
        if (obtainStyledAttributes.hasValue(i8)) {
            obtainStyledAttributes.getValue(i8, contentFrameLayout.getFixedWidthMajor());
        }
        int i9 = d.j.J0;
        if (obtainStyledAttributes.hasValue(i9)) {
            obtainStyledAttributes.getValue(i9, contentFrameLayout.getFixedWidthMinor());
        }
        int i10 = d.j.G0;
        if (obtainStyledAttributes.hasValue(i10)) {
            obtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedHeightMajor());
        }
        int i11 = d.j.H0;
        if (obtainStyledAttributes.hasValue(i11)) {
            obtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void I0() {
        if (this.N0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void J(Window window) {
        if (this.f375h == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof o)) {
                o oVar = new o(callback);
                this.f378j = oVar;
                window.setCallback(oVar);
                y0 u8 = y0.u(this.f373g, null, f362w1);
                Drawable h8 = u8.h(0);
                if (h8 != null) {
                    window.setBackgroundDrawable(h8);
                }
                u8.w();
                this.f375h = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private c J0() {
        for (Context context = this.f373g; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof c) {
                return (c) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private int K() {
        int i8 = this.f374g1;
        return i8 != -100 ? i8 : d.j();
    }

    /* WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean K0(int r7, boolean r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f373g
            r1 = 0
            android.content.res.Configuration r0 = r6.Q(r0, r7, r1)
            boolean r2 = r6.m0()
            android.content.res.Configuration r3 = r6.f372f1
            if (r3 != 0) goto L_0x0019
            android.content.Context r3 = r6.f373g
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
        L_0x0019:
            int r3 = r3.uiMode
            r3 = r3 & 48
            int r0 = r0.uiMode
            r0 = r0 & 48
            r4 = 1
            if (r3 == r0) goto L_0x004b
            if (r8 == 0) goto L_0x004b
            if (r2 != 0) goto L_0x004b
            boolean r8 = r6.f368c1
            if (r8 == 0) goto L_0x004b
            boolean r8 = androidx.appcompat.app.e.f363x1
            if (r8 != 0) goto L_0x0034
            boolean r8 = r6.f369d1
            if (r8 == 0) goto L_0x004b
        L_0x0034:
            java.lang.Object r8 = r6.f370e
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L_0x004b
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L_0x004b
            java.lang.Object r8 = r6.f370e
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.a.j(r8)
            r8 = 1
            goto L_0x004c
        L_0x004b:
            r8 = 0
        L_0x004c:
            if (r8 != 0) goto L_0x0054
            if (r3 == r0) goto L_0x0054
            r6.L0(r0, r2, r1)
            goto L_0x0055
        L_0x0054:
            r4 = r8
        L_0x0055:
            if (r4 == 0) goto L_0x0062
            java.lang.Object r8 = r6.f370e
            boolean r0 = r8 instanceof androidx.appcompat.app.c
            if (r0 == 0) goto L_0x0062
            androidx.appcompat.app.c r8 = (androidx.appcompat.app.c) r8
            r8.R(r7)
        L_0x0062:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.K0(int, boolean):boolean");
    }

    private void L0(int i8, boolean z7, Configuration configuration) {
        Resources resources = this.f373g.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i8 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 26) {
            h.a(resources);
        }
        int i10 = this.f376h1;
        if (i10 != 0) {
            this.f373g.setTheme(i10);
            if (i9 >= 23) {
                this.f373g.getTheme().applyStyle(this.f376h1, true);
            }
        }
        if (z7) {
            Object obj = this.f370e;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof androidx.lifecycle.m) {
                    if (!((androidx.lifecycle.m) activity).a().b().a(i.c.CREATED)) {
                        return;
                    }
                } else if (!this.f369d1 || this.f371e1) {
                    return;
                }
                activity.onConfigurationChanged(configuration2);
            }
        }
    }

    private void N() {
        q qVar = this.f380k1;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.f382l1;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    private void N0(View view) {
        int i8;
        Context context;
        if ((a0.P(view) & 8192) != 0) {
            context = this.f373g;
            i8 = d.c.b_res_0x7f060006;
        } else {
            context = this.f373g;
            i8 = d.c.a_res_0x7f060005;
        }
        view.setBackgroundColor(androidx.core.content.a.b(context, i8));
    }

    private Configuration Q(Context context, int i8, Configuration configuration) {
        int i9 = i8 != 1 ? i8 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i9 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    private ViewGroup R() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f373g.obtainStyledAttributes(d.j.f5584y0);
        int i8 = d.j.D0;
        if (obtainStyledAttributes.hasValue(i8)) {
            if (obtainStyledAttributes.getBoolean(d.j.M0, false)) {
                z(1);
            } else if (obtainStyledAttributes.getBoolean(i8, false)) {
                z(108);
            }
            if (obtainStyledAttributes.getBoolean(d.j.E0, false)) {
                z(109);
            }
            if (obtainStyledAttributes.getBoolean(d.j.F0, false)) {
                z(10);
            }
            this.W0 = obtainStyledAttributes.getBoolean(d.j.f5589z0, false);
            obtainStyledAttributes.recycle();
            Y();
            this.f375h.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f373g);
            if (this.X0) {
                viewGroup = (ViewGroup) from.inflate(this.V0 ? d.g.o_res_0x7f0d0016 : d.g.n_res_0x7f0d0015, (ViewGroup) null);
            } else if (this.W0) {
                viewGroup = (ViewGroup) from.inflate(d.g.f_res_0x7f0d000c, (ViewGroup) null);
                this.U0 = false;
                this.T0 = false;
            } else if (this.T0) {
                TypedValue typedValue = new TypedValue();
                this.f373g.getTheme().resolveAttribute(d.a.f5433f, typedValue, true);
                viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new i.d(this.f373g, typedValue.resourceId) : this.f373g).inflate(d.g.p_res_0x7f0d0017, (ViewGroup) null);
                e0 e0Var = (e0) viewGroup.findViewById(d.f.p_res_0x7f0a00e0);
                this.f390q = e0Var;
                e0Var.setWindowCallback(g0());
                if (this.U0) {
                    this.f390q.k(109);
                }
                if (this.R0) {
                    this.f390q.k(2);
                }
                if (this.S0) {
                    this.f390q.k(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    a0.F0(viewGroup, new c());
                } else if (viewGroup instanceof i0) {
                    ((i0) viewGroup).setOnFitSystemWindowsListener(new d());
                }
                if (this.f390q == null) {
                    this.P0 = (TextView) viewGroup.findViewById(d.f.M_res_0x7f0a02e8);
                }
                f1.c(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(d.f.b_res_0x7f0a0039);
                ViewGroup viewGroup2 = (ViewGroup) this.f375h.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        contentFrameLayout.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    contentFrameLayout.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground(null);
                    }
                }
                this.f375h.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new C0015e());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.T0 + ", windowActionBarOverlay: " + this.U0 + ", android:windowIsFloating: " + this.W0 + ", windowActionModeOverlay: " + this.V0 + ", windowNoTitle: " + this.X0 + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void X() {
        if (!this.N0) {
            this.O0 = R();
            CharSequence f02 = f0();
            if (!TextUtils.isEmpty(f02)) {
                e0 e0Var = this.f390q;
                if (e0Var != null) {
                    e0Var.setWindowTitle(f02);
                } else if (z0() != null) {
                    z0().w(f02);
                } else {
                    TextView textView = this.P0;
                    if (textView != null) {
                        textView.setText(f02);
                    }
                }
            }
            I();
            x0(this.O0);
            this.N0 = true;
            u e02 = e0(0, false);
            if (this.f371e1) {
                return;
            }
            if (e02 == null || e02.f429j == null) {
                l0(108);
            }
        }
    }

    private void Y() {
        if (this.f375h == null) {
            Object obj = this.f370e;
            if (obj instanceof Activity) {
                J(((Activity) obj).getWindow());
            }
        }
        if (this.f375h == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration a0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (!(configuration2 == null || configuration.diff(configuration2) == 0)) {
            float f8 = configuration.fontScale;
            float f9 = configuration2.fontScale;
            if (f8 != f9) {
                configuration3.fontScale = f9;
            }
            int i8 = configuration.mcc;
            int i9 = configuration2.mcc;
            if (i8 != i9) {
                configuration3.mcc = i9;
            }
            int i10 = configuration.mnc;
            int i11 = configuration2.mnc;
            if (i10 != i11) {
                configuration3.mnc = i11;
            }
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 24) {
                m.a(configuration, configuration2, configuration3);
            } else if (!e0.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i13 = configuration.touchscreen;
            int i14 = configuration2.touchscreen;
            if (i13 != i14) {
                configuration3.touchscreen = i14;
            }
            int i15 = configuration.keyboard;
            int i16 = configuration2.keyboard;
            if (i15 != i16) {
                configuration3.keyboard = i16;
            }
            int i17 = configuration.keyboardHidden;
            int i18 = configuration2.keyboardHidden;
            if (i17 != i18) {
                configuration3.keyboardHidden = i18;
            }
            int i19 = configuration.navigation;
            int i20 = configuration2.navigation;
            if (i19 != i20) {
                configuration3.navigation = i20;
            }
            int i21 = configuration.navigationHidden;
            int i22 = configuration2.navigationHidden;
            if (i21 != i22) {
                configuration3.navigationHidden = i22;
            }
            int i23 = configuration.orientation;
            int i24 = configuration2.orientation;
            if (i23 != i24) {
                configuration3.orientation = i24;
            }
            int i25 = configuration.screenLayout & 15;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 15)) {
                configuration3.screenLayout |= i26 & 15;
            }
            int i27 = configuration.screenLayout & 192;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 192)) {
                configuration3.screenLayout |= i28 & 192;
            }
            int i29 = configuration.screenLayout & 48;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 48)) {
                configuration3.screenLayout |= i30 & 48;
            }
            int i31 = configuration.screenLayout & 768;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 768)) {
                configuration3.screenLayout |= i32 & 768;
            }
            if (i12 >= 26) {
                n.a(configuration, configuration2, configuration3);
            }
            int i33 = configuration.uiMode & 15;
            int i34 = configuration2.uiMode;
            if (i33 != (i34 & 15)) {
                configuration3.uiMode |= i34 & 15;
            }
            int i35 = configuration.uiMode & 48;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 48)) {
                configuration3.uiMode |= i36 & 48;
            }
            int i37 = configuration.screenWidthDp;
            int i38 = configuration2.screenWidthDp;
            if (i37 != i38) {
                configuration3.screenWidthDp = i38;
            }
            int i39 = configuration.screenHeightDp;
            int i40 = configuration2.screenHeightDp;
            if (i39 != i40) {
                configuration3.screenHeightDp = i40;
            }
            int i41 = configuration.smallestScreenWidthDp;
            int i42 = configuration2.smallestScreenWidthDp;
            if (i41 != i42) {
                configuration3.smallestScreenWidthDp = i42;
            }
            if (i12 >= 17) {
                k.b(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    private q c0(Context context) {
        if (this.f382l1 == null) {
            this.f382l1 = new p(context);
        }
        return this.f382l1;
    }

    private q d0(Context context) {
        if (this.f380k1 == null) {
            this.f380k1 = new r(k.a(context));
        }
        return this.f380k1;
    }

    /* WARN: Removed duplicated region for block: B:15:0x0032  */
    /* WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h0() {
        /*
            r3 = this;
            r3.X()
            boolean r0 = r3.T0
            if (r0 == 0) goto L_0x0037
            androidx.appcompat.app.a r0 = r3.f383m
            if (r0 == 0) goto L_0x000c
            goto L_0x0037
        L_0x000c:
            java.lang.Object r0 = r3.f370e
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0020
            androidx.appcompat.app.l r0 = new androidx.appcompat.app.l
            java.lang.Object r1 = r3.f370e
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r3.U0
            r0.<init>(r1, r2)
        L_0x001d:
            r3.f383m = r0
            goto L_0x002e
        L_0x0020:
            boolean r0 = r0 instanceof android.app.Dialog
            if (r0 == 0) goto L_0x002e
            androidx.appcompat.app.l r0 = new androidx.appcompat.app.l
            java.lang.Object r1 = r3.f370e
            android.app.Dialog r1 = (android.app.Dialog) r1
            r0.<init>(r1)
            goto L_0x001d
        L_0x002e:
            androidx.appcompat.app.a r0 = r3.f383m
            if (r0 == 0) goto L_0x0037
            boolean r1 = r3.f389p1
            r0.r(r1)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.h0():void");
    }

    private boolean i0(u uVar) {
        View view = uVar.f428i;
        if (view != null) {
            uVar.f427h = view;
            return true;
        } else if (uVar.f429j == null) {
            return false;
        } else {
            if (this.f396y == null) {
                this.f396y = new v();
            }
            View view2 = (View) uVar.a(this.f396y);
            uVar.f427h = view2;
            return view2 != null;
        }
    }

    private boolean j0(u uVar) {
        uVar.d(b0());
        uVar.f426g = new t(uVar.f431l);
        uVar.f422c = 81;
        return true;
    }

    private boolean k0(u uVar) {
        Context context = this.f373g;
        int i8 = uVar.f420a;
        if ((i8 == 0 || i8 == 108) && this.f390q != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(d.a.f5433f, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(d.a.g_res_0x7f04000c, typedValue, true);
            } else {
                theme.resolveAttribute(d.a.g_res_0x7f04000c, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                i.d dVar = new i.d(context, 0);
                dVar.getTheme().setTo(theme2);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.R(this);
        uVar.c(eVar);
        return true;
    }

    private void l0(int i8) {
        this.f386n1 = (1 << i8) | this.f386n1;
        if (!this.f384m1) {
            a0.k0(this.f375h.getDecorView(), this.f387o1);
            this.f384m1 = true;
        }
    }

    private boolean m0() {
        if (!this.f379j1 && (this.f370e instanceof Activity)) {
            PackageManager packageManager = this.f373g.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i8 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f373g, this.f370e.getClass()), i8 >= 29 ? 269221888 : i8 >= 24 ? 786432 : 0);
                this.f377i1 = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e8) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e8);
                this.f377i1 = false;
            }
        }
        this.f379j1 = true;
        return this.f377i1;
    }

    private boolean r0(int i8, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        u e02 = e0(i8, true);
        if (!e02.f434o) {
            return B0(e02, keyEvent);
        }
        return false;
    }

    /* WARN: Removed duplicated region for block: B:36:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean u0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            i.b r0 = r4.f397z
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            androidx.appcompat.app.e$u r2 = r4.e0(r5, r0)
            if (r5 != 0) goto L_0x0043
            androidx.appcompat.widget.e0 r5 = r4.f390q
            if (r5 == 0) goto L_0x0043
            boolean r5 = r5.h()
            if (r5 == 0) goto L_0x0043
            android.content.Context r5 = r4.f373g
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L_0x0043
            androidx.appcompat.widget.e0 r5 = r4.f390q
            boolean r5 = r5.c()
            if (r5 != 0) goto L_0x003c
            boolean r5 = r4.f371e1
            if (r5 != 0) goto L_0x0062
            boolean r5 = r4.B0(r2, r6)
            if (r5 == 0) goto L_0x0062
            androidx.appcompat.widget.e0 r5 = r4.f390q
            boolean r0 = r5.f()
            goto L_0x0068
        L_0x003c:
            androidx.appcompat.widget.e0 r5 = r4.f390q
            boolean r0 = r5.e()
            goto L_0x0068
        L_0x0043:
            boolean r5 = r2.f434o
            if (r5 != 0) goto L_0x0064
            boolean r3 = r2.f433n
            if (r3 == 0) goto L_0x004c
            goto L_0x0064
        L_0x004c:
            boolean r5 = r2.f432m
            if (r5 == 0) goto L_0x0062
            boolean r5 = r2.f437r
            if (r5 == 0) goto L_0x005b
            r2.f432m = r1
            boolean r5 = r4.B0(r2, r6)
            goto L_0x005c
        L_0x005b:
            r5 = 1
        L_0x005c:
            if (r5 == 0) goto L_0x0062
            r4.y0(r2, r6)
            goto L_0x0068
        L_0x0062:
            r0 = 0
            goto L_0x0068
        L_0x0064:
            r4.P(r2, r0)
            r0 = r5
        L_0x0068:
            if (r0 == 0) goto L_0x0085
            android.content.Context r5 = r4.f373g
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L_0x007e
            r5.playSoundEffect(r1)
            goto L_0x0085
        L_0x007e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.u0(int, android.view.KeyEvent):boolean");
    }

    private void y0(u uVar, KeyEvent keyEvent) {
        int i8;
        ViewGroup.LayoutParams layoutParams;
        if (!uVar.f434o && !this.f371e1) {
            if (uVar.f420a == 0) {
                if ((this.f373g.getResources().getConfiguration().screenLayout & 15) == 4) {
                    return;
                }
            }
            Window.Callback g02 = g0();
            if (g02 == null || g02.onMenuOpened(uVar.f420a, uVar.f429j)) {
                WindowManager windowManager = (WindowManager) this.f373g.getSystemService("window");
                if (windowManager != null && B0(uVar, keyEvent)) {
                    ViewGroup viewGroup = uVar.f426g;
                    if (viewGroup == null || uVar.f436q) {
                        if (viewGroup == null) {
                            if (!j0(uVar) || uVar.f426g == null) {
                                return;
                            }
                        } else if (uVar.f436q && viewGroup.getChildCount() > 0) {
                            uVar.f426g.removeAllViews();
                        }
                        if (!i0(uVar) || !uVar.b()) {
                            uVar.f436q = true;
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams2 = uVar.f427h.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                        }
                        uVar.f426g.setBackgroundResource(uVar.f421b);
                        ViewParent parent = uVar.f427h.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(uVar.f427h);
                        }
                        uVar.f426g.addView(uVar.f427h, layoutParams2);
                        if (!uVar.f427h.hasFocus()) {
                            uVar.f427h.requestFocus();
                        }
                    } else {
                        View view = uVar.f428i;
                        if (!(view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1)) {
                            i8 = -1;
                            uVar.f433n = false;
                            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i8, -2, uVar.f423d, uVar.f424e, 1002, 8519680, -3);
                            layoutParams3.gravity = uVar.f422c;
                            layoutParams3.windowAnimations = uVar.f425f;
                            windowManager.addView(uVar.f426g, layoutParams3);
                            uVar.f434o = true;
                            return;
                        }
                    }
                    i8 = -2;
                    uVar.f433n = false;
                    WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i8, -2, uVar.f423d, uVar.f424e, 1002, 8519680, -3);
                    layoutParams32.gravity = uVar.f422c;
                    layoutParams32.windowAnimations = uVar.f425f;
                    windowManager.addView(uVar.f426g, layoutParams32);
                    uVar.f434o = true;
                    return;
                }
                return;
            }
            P(uVar, true);
        }
    }

    @Override // androidx.appcompat.app.d
    public void A(int i8) {
        X();
        ViewGroup viewGroup = (ViewGroup) this.O0.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f373g).inflate(i8, viewGroup);
        this.f378j.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void B(View view) {
        X();
        ViewGroup viewGroup = (ViewGroup) this.O0.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f378j.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void C(View view, ViewGroup.LayoutParams layoutParams) {
        X();
        ViewGroup viewGroup = (ViewGroup) this.O0.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f378j.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void D(Toolbar toolbar) {
        if (this.f370e instanceof Activity) {
            a m8 = m();
            if (!(m8 instanceof l)) {
                this.f385n = null;
                if (m8 != null) {
                    m8.n();
                }
                this.f383m = null;
                if (toolbar != null) {
                    i iVar = new i(toolbar, f0(), this.f378j);
                    this.f383m = iVar;
                    this.f378j.b(iVar.f463c);
                } else {
                    this.f378j.b(null);
                }
                o();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    @Override // androidx.appcompat.app.d
    public void E(int i8) {
        this.f376h1 = i8;
    }

    final boolean E0() {
        ViewGroup viewGroup;
        return this.N0 && (viewGroup = this.O0) != null && a0.W(viewGroup);
    }

    @Override // androidx.appcompat.app.d
    public final void F(CharSequence charSequence) {
        this.f388p = charSequence;
        e0 e0Var = this.f390q;
        if (e0Var != null) {
            e0Var.setWindowTitle(charSequence);
        } else if (z0() != null) {
            z0().w(charSequence);
        } else {
            TextView textView = this.P0;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    public boolean G() {
        return H(true);
    }

    public i.b G0(b.a aVar) {
        e.a aVar2;
        if (aVar != null) {
            i.b bVar = this.f397z;
            if (bVar != null) {
                bVar.c();
            }
            j jVar = new j(aVar);
            a m8 = m();
            if (m8 != null) {
                i.b x7 = m8.x(jVar);
                this.f397z = x7;
                if (!(x7 == null || (aVar2 = this.f381l) == null)) {
                    aVar2.o(x7);
                }
            }
            if (this.f397z == null) {
                this.f397z = H0(jVar);
            }
            return this.f397z;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    /* WARN: Removed duplicated region for block: B:15:0x0025  */
    /* WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    i.b H0(i.b.a r8) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.H0(i.b$a):i.b");
    }

    void L(int i8, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i8 >= 0) {
                u[] uVarArr = this.Z0;
                if (i8 < uVarArr.length) {
                    uVar = uVarArr[i8];
                }
            }
            if (uVar != null) {
                menu = uVar.f429j;
            }
        }
        if ((uVar == null || uVar.f434o) && !this.f371e1) {
            this.f378j.a().onPanelClosed(i8, menu);
        }
    }

    void M(androidx.appcompat.view.menu.e eVar) {
        if (!this.Y0) {
            this.Y0 = true;
            this.f390q.l();
            Window.Callback g02 = g0();
            if (g02 != null && !this.f371e1) {
                g02.onPanelClosed(108, eVar);
            }
            this.Y0 = false;
        }
    }

    final int M0(j0 j0Var, Rect rect) {
        boolean z7;
        int i8 = 0;
        int l8 = j0Var != null ? j0Var.l() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z7 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.H.getLayoutParams();
            boolean z8 = true;
            if (this.H.isShown()) {
                if (this.f391q1 == null) {
                    this.f391q1 = new Rect();
                    this.f392r1 = new Rect();
                }
                Rect rect2 = this.f391q1;
                Rect rect3 = this.f392r1;
                if (j0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(j0Var.j(), j0Var.l(), j0Var.k(), j0Var.i());
                }
                f1.a(this.O0, rect2, rect3);
                int i9 = rect2.top;
                int i10 = rect2.left;
                int i11 = rect2.right;
                j0 M = a0.M(this.O0);
                int j8 = M == null ? 0 : M.j();
                int k8 = M == null ? 0 : M.k();
                if (marginLayoutParams.topMargin == i9 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11) {
                    z8 = false;
                } else {
                    marginLayoutParams.topMargin = i9;
                    marginLayoutParams.leftMargin = i10;
                    marginLayoutParams.rightMargin = i11;
                    z8 = true;
                }
                if (i9 <= 0 || this.Q0 != null) {
                    View view = this.Q0;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i12 = marginLayoutParams2.height;
                        int i13 = marginLayoutParams.topMargin;
                        if (!(i12 == i13 && marginLayoutParams2.leftMargin == j8 && marginLayoutParams2.rightMargin == k8)) {
                            marginLayoutParams2.height = i13;
                            marginLayoutParams2.leftMargin = j8;
                            marginLayoutParams2.rightMargin = k8;
                            this.Q0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f373g);
                    this.Q0 = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = j8;
                    layoutParams.rightMargin = k8;
                    this.O0.addView(this.Q0, -1, layoutParams);
                }
                View view3 = this.Q0;
                if (view3 == null) {
                    z8 = false;
                }
                if (z8 && view3.getVisibility() != 0) {
                    N0(this.Q0);
                }
                if (!this.V0 && z8) {
                    l8 = 0;
                }
                z7 = z8;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z7 = false;
            } else {
                z7 = false;
                z8 = false;
            }
            if (z8) {
                this.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.Q0;
        if (view4 != null) {
            if (!z7) {
                i8 = 8;
            }
            view4.setVisibility(i8);
        }
        return l8;
    }

    void O(int i8) {
        P(e0(i8, true), true);
    }

    void P(u uVar, boolean z7) {
        ViewGroup viewGroup;
        e0 e0Var;
        if (!z7 || uVar.f420a != 0 || (e0Var = this.f390q) == null || !e0Var.c()) {
            WindowManager windowManager = (WindowManager) this.f373g.getSystemService("window");
            if (!(windowManager == null || !uVar.f434o || (viewGroup = uVar.f426g) == null)) {
                windowManager.removeView(viewGroup);
                if (z7) {
                    L(uVar.f420a, uVar, null);
                }
            }
            uVar.f432m = false;
            uVar.f433n = false;
            uVar.f434o = false;
            uVar.f427h = null;
            uVar.f436q = true;
            if (this.f366a1 == uVar) {
                this.f366a1 = null;
                return;
            }
            return;
        }
        M(uVar.f429j);
    }

    public View S(View view, String str, Context context, AttributeSet attributeSet) {
        f fVar;
        boolean z7 = false;
        if (this.f393s1 == null) {
            String string = this.f373g.obtainStyledAttributes(d.j.f5584y0).getString(d.j.C0);
            if (string == null) {
                fVar = new f();
            } else {
                try {
                    this.f393s1 = (f) this.f373g.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    fVar = new f();
                }
            }
            this.f393s1 = fVar;
        }
        boolean z8 = f361v1;
        if (z8) {
            if (this.f394t1 == null) {
                this.f394t1 = new g();
            }
            if (this.f394t1.a(attributeSet)) {
                z7 = true;
            } else if (!(attributeSet instanceof XmlPullParser)) {
                z7 = F0((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                z7 = true;
            }
        } else {
            z7 = false;
        }
        return this.f393s1.r(view, str, context, attributeSet, z7, z8, true, e1.c());
    }

    void T() {
        androidx.appcompat.view.menu.e eVar;
        e0 e0Var = this.f390q;
        if (e0Var != null) {
            e0Var.l();
        }
        if (this.Q != null) {
            this.f375h.getDecorView().removeCallbacks(this.K0);
            if (this.Q.isShowing()) {
                try {
                    this.Q.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.Q = null;
        }
        W();
        u e02 = e0(0, false);
        if (e02 != null && (eVar = e02.f429j) != null) {
            eVar.close();
        }
    }

    boolean U(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f370e;
        boolean z7 = true;
        if (((obj instanceof f.a) || (obj instanceof e.b)) && (decorView = this.f375h.getDecorView()) != null && androidx.core.view.f.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f378j.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z7 = false;
        }
        return z7 ? q0(keyCode, keyEvent) : t0(keyCode, keyEvent);
    }

    void V(int i8) {
        u e02;
        u e03 = e0(i8, true);
        if (e03.f429j != null) {
            Bundle bundle = new Bundle();
            e03.f429j.Q(bundle);
            if (bundle.size() > 0) {
                e03.f438s = bundle;
            }
            e03.f429j.d0();
            e03.f429j.clear();
        }
        e03.f437r = true;
        e03.f436q = true;
        if ((i8 == 108 || i8 == 0) && this.f390q != null && (e02 = e0(0, false)) != null) {
            e02.f432m = false;
            B0(e02, null);
        }
    }

    void W() {
        f0 f0Var = this.L0;
        if (f0Var != null) {
            f0Var.b();
        }
    }

    u Z(Menu menu) {
        u[] uVarArr = this.Z0;
        int length = uVarArr != null ? uVarArr.length : 0;
        for (int i8 = 0; i8 < length; i8++) {
            u uVar = uVarArr[i8];
            if (uVar != null && uVar.f429j == menu) {
                return uVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        u Z;
        Window.Callback g02 = g0();
        if (g02 == null || this.f371e1 || (Z = Z(eVar.D())) == null) {
            return false;
        }
        return g02.onMenuItemSelected(Z.f420a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        C0(true);
    }

    final Context b0() {
        a m8 = m();
        Context k8 = m8 != null ? m8.k() : null;
        return k8 == null ? this.f373g : k8;
    }

    @Override // androidx.appcompat.app.d
    public void d(View view, ViewGroup.LayoutParams layoutParams) {
        X();
        ((ViewGroup) this.O0.findViewById(16908290)).addView(view, layoutParams);
        this.f378j.a().onContentChanged();
    }

    protected u e0(int i8, boolean z7) {
        u[] uVarArr = this.Z0;
        if (uVarArr == null || uVarArr.length <= i8) {
            u[] uVarArr2 = new u[i8 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.Z0 = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i8];
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(i8);
        uVarArr[i8] = uVar2;
        return uVar2;
    }

    @Override // androidx.appcompat.app.d
    public Context f(Context context) {
        boolean z7 = true;
        this.f368c1 = true;
        int o02 = o0(context, K());
        Configuration configuration = null;
        if (f364y1 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, Q(context, o02, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof i.d) {
            try {
                ((i.d) context).a(Q(context, o02, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f363x1) {
            return super.f(context);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = k.a(context, configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = a0(configuration3, configuration4);
            }
        }
        Configuration Q = Q(context, o02, configuration);
        i.d dVar = new i.d(context, d.i.c_res_0x7f13021e);
        dVar.a(Q);
        z7 = false;
        try {
            if (context.getTheme() == null) {
                z7 = false;
            }
        } catch (NullPointerException unused3) {
        }
        if (z7) {
            h.e.a(dVar.getTheme());
        }
        return super.f(dVar);
    }

    final CharSequence f0() {
        Object obj = this.f370e;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f388p;
    }

    final Window.Callback g0() {
        return this.f375h.getCallback();
    }

    @Override // androidx.appcompat.app.d
    public <T extends View> T i(int i8) {
        X();
        return (T) this.f375h.findViewById(i8);
    }

    @Override // androidx.appcompat.app.d
    public int k() {
        return this.f374g1;
    }

    @Override // androidx.appcompat.app.d
    public MenuInflater l() {
        if (this.f385n == null) {
            h0();
            a aVar = this.f383m;
            this.f385n = new i.g(aVar != null ? aVar.k() : this.f373g);
        }
        return this.f385n;
    }

    @Override // androidx.appcompat.app.d
    public a m() {
        h0();
        return this.f383m;
    }

    @Override // androidx.appcompat.app.d
    public void n() {
        LayoutInflater from = LayoutInflater.from(this.f373g);
        if (from.getFactory() == null) {
            androidx.core.view.g.b(from, this);
        } else if (!(from.getFactory2() instanceof e)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public boolean n0() {
        return this.M0;
    }

    @Override // androidx.appcompat.app.d
    public void o() {
        a m8 = m();
        if (m8 == null || !m8.l()) {
            l0(0);
        }
    }

    int o0(Context context, int i8) {
        q d02;
        if (i8 == -100) {
            return -1;
        }
        if (i8 != -1) {
            if (i8 != 0) {
                if (!(i8 == 1 || i8 == 2)) {
                    if (i8 == 3) {
                        d02 = c0(context);
                    } else {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                d02 = d0(context);
            }
            return d02.c();
        }
        return i8;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return S(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.d
    public void p(Configuration configuration) {
        a m8;
        if (this.T0 && this.N0 && (m8 = m()) != null) {
            m8.m(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f373g);
        this.f372f1 = new Configuration(this.f373g.getResources().getConfiguration());
        H(false);
    }

    boolean p0() {
        i.b bVar = this.f397z;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        a m8 = m();
        return m8 != null && m8.h();
    }

    @Override // androidx.appcompat.app.d
    public void q(Bundle bundle) {
        this.f368c1 = true;
        H(false);
        Y();
        Object obj = this.f370e;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = androidx.core.app.g.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                a z02 = z0();
                if (z02 == null) {
                    this.f389p1 = true;
                } else {
                    z02.r(true);
                }
            }
            d.c(this);
        }
        this.f372f1 = new Configuration(this.f373g.getResources().getConfiguration());
        this.f369d1 = true;
    }

    boolean q0(int i8, KeyEvent keyEvent) {
        boolean z7 = true;
        if (i8 == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z7 = false;
            }
            this.f367b1 = z7;
        } else if (i8 == 82) {
            r0(0, keyEvent);
            return true;
        }
        return false;
    }

    /* WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // androidx.appcompat.app.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f370e
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0009
            androidx.appcompat.app.d.x(r3)
        L_0x0009:
            boolean r0 = r3.f384m1
            if (r0 == 0) goto L_0x0018
            android.view.Window r0 = r3.f375h
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f387o1
            r0.removeCallbacks(r1)
        L_0x0018:
            r0 = 1
            r3.f371e1 = r0
            int r0 = r3.f374g1
            r1 = -100
            if (r0 == r1) goto L_0x0045
            java.lang.Object r0 = r3.f370e
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0045
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x0045
            n.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.e.f360u1
            java.lang.Object r1 = r3.f370e
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f374g1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x0054
        L_0x0045:
            n.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.e.f360u1
            java.lang.Object r1 = r3.f370e
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x0054:
            androidx.appcompat.app.a r0 = r3.f383m
            if (r0 == 0) goto L_0x005b
            r0.n()
        L_0x005b:
            r3.N()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.r():void");
    }

    @Override // androidx.appcompat.app.d
    public void s(Bundle bundle) {
        X();
    }

    boolean s0(int i8, KeyEvent keyEvent) {
        a m8 = m();
        if (m8 != null && m8.o(i8, keyEvent)) {
            return true;
        }
        u uVar = this.f366a1;
        if (uVar == null || !A0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.f366a1 == null) {
                u e02 = e0(0, true);
                B0(e02, keyEvent);
                boolean A0 = A0(e02, keyEvent.getKeyCode(), keyEvent, 1);
                e02.f432m = false;
                if (A0) {
                    return true;
                }
            }
            return false;
        }
        u uVar2 = this.f366a1;
        if (uVar2 != null) {
            uVar2.f433n = true;
        }
        return true;
    }

    @Override // androidx.appcompat.app.d
    public void t() {
        a m8 = m();
        if (m8 != null) {
            m8.u(true);
        }
    }

    boolean t0(int i8, KeyEvent keyEvent) {
        if (i8 == 4) {
            boolean z7 = this.f367b1;
            this.f367b1 = false;
            u e02 = e0(0, false);
            if (e02 != null && e02.f434o) {
                if (!z7) {
                    P(e02, true);
                }
                return true;
            } else if (p0()) {
                return true;
            }
        } else if (i8 == 82) {
            u0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void u(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.d
    public void v() {
        G();
    }

    void v0(int i8) {
        a m8;
        if (i8 == 108 && (m8 = m()) != null) {
            m8.i(true);
        }
    }

    @Override // androidx.appcompat.app.d
    public void w() {
        a m8 = m();
        if (m8 != null) {
            m8.u(false);
        }
    }

    void w0(int i8) {
        if (i8 == 108) {
            a m8 = m();
            if (m8 != null) {
                m8.i(false);
            }
        } else if (i8 == 0) {
            u e02 = e0(i8, true);
            if (e02.f434o) {
                P(e02, false);
            }
        }
    }

    void x0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.d
    public boolean z(int i8) {
        int D0 = D0(i8);
        if (this.X0 && D0 == 108) {
            return false;
        }
        if (this.T0 && D0 == 1) {
            this.T0 = false;
        }
        if (D0 == 1) {
            I0();
            this.X0 = true;
            return true;
        } else if (D0 == 2) {
            I0();
            this.R0 = true;
            return true;
        } else if (D0 == 5) {
            I0();
            this.S0 = true;
            return true;
        } else if (D0 == 10) {
            I0();
            this.V0 = true;
            return true;
        } else if (D0 == 108) {
            I0();
            this.T0 = true;
            return true;
        } else if (D0 != 109) {
            return this.f375h.requestFeature(D0);
        } else {
            I0();
            this.U0 = true;
            return true;
        }
    }

    final a z0() {
        return this.f383m;
    }
}

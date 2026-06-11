package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.ActivityResultRegistry;
import androidx.core.app.f;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import androidx.lifecycle.h;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import androidx.savedstate.SavedStateRegistry;
import c.a;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ComponentActivity extends f implements b0, h, androidx.savedstate.c, c, androidx.activity.result.d {

    /* renamed from: h  reason: collision with root package name */
    private a0 f201h;

    /* renamed from: j  reason: collision with root package name */
    private z.b f202j;

    /* renamed from: m  reason: collision with root package name */
    private int f204m;

    /* renamed from: d  reason: collision with root package name */
    final b.a f198d = new b.a();

    /* renamed from: e  reason: collision with root package name */
    private final n f199e = new n(this);

    /* renamed from: g  reason: collision with root package name */
    final androidx.savedstate.b f200g = androidx.savedstate.b.a(this);

    /* renamed from: l  reason: collision with root package name */
    private final OnBackPressedDispatcher f203l = new OnBackPressedDispatcher(new a());

    /* renamed from: n  reason: collision with root package name */
    private final AtomicInteger f205n = new AtomicInteger();

    /* renamed from: p  reason: collision with root package name */
    private final ActivityResultRegistry f206p = new b();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e8) {
                if (!TextUtils.equals(e8.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e8;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends ActivityResultRegistry {

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f212a;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ a.C0057a f213c;

            a(int i8, a.C0057a aVar) {
                this.f212a = i8;
                this.f213c = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.c(this.f212a, this.f213c.a());
            }
        }

        /* renamed from: androidx.activity.ComponentActivity$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0012b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f215a;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ IntentSender.SendIntentException f216c;

            RunnableC0012b(int i8, IntentSender.SendIntentException sendIntentException) {
                this.f215a = i8;
                this.f216c = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b(this.f215a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f216c));
            }
        }

        b() {
        }

        @Override // androidx.activity.result.ActivityResultRegistry
        public <I, O> void f(int i8, c.a<I, O> aVar, I i9, androidx.core.app.b bVar) {
            ComponentActivity componentActivity = ComponentActivity.this;
            a.C0057a<O> b8 = aVar.b(componentActivity, i9);
            if (b8 != null) {
                new Handler(Looper.getMainLooper()).post(new a(i8, b8));
                return;
            }
            Intent a8 = aVar.a(componentActivity, i9);
            Bundle bundle = null;
            if (a8.getExtras() != null && a8.getExtras().getClassLoader() == null) {
                a8.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (a8.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundle = a8.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                a8.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            }
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a8.getAction())) {
                String[] stringArrayExtra = a8.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                androidx.core.app.a.k(componentActivity, stringArrayExtra, i8);
            } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a8.getAction())) {
                androidx.activity.result.e eVar = (androidx.activity.result.e) a8.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                try {
                    androidx.core.app.a.n(componentActivity, eVar.u(), i8, eVar.r(), eVar.s(), eVar.t(), 0, bundle);
                } catch (IntentSender.SendIntentException e8) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0012b(i8, e8));
                }
            } else {
                androidx.core.app.a.m(componentActivity, a8, i8, bundle);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements SavedStateRegistry.b {
        c() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        @SuppressLint({"SyntheticAccessor"})
        public Bundle a() {
            Bundle bundle = new Bundle();
            ComponentActivity.this.f206p.h(bundle);
            return bundle;
        }
    }

    /* loaded from: classes.dex */
    class d implements b.b {
        d() {
        }

        @Override // b.b
        @SuppressLint({"SyntheticAccessor"})
        public void a(Context context) {
            Bundle a8 = ComponentActivity.this.d().a("android:support:activity-result");
            if (a8 != null) {
                ComponentActivity.this.f206p.g(a8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        Object f220a;

        /* renamed from: b  reason: collision with root package name */
        a0 f221b;

        e() {
        }
    }

    public ComponentActivity() {
        if (a() != null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 19) {
                a().a(new k() { // from class: androidx.activity.ComponentActivity.3
                    @Override // androidx.lifecycle.k
                    public void d(m mVar, i.b bVar) {
                        if (bVar == i.b.ON_STOP) {
                            Window window = ComponentActivity.this.getWindow();
                            View peekDecorView = window != null ? window.peekDecorView() : null;
                            if (peekDecorView != null) {
                                peekDecorView.cancelPendingInputEvents();
                            }
                        }
                    }
                });
            }
            a().a(new k() { // from class: androidx.activity.ComponentActivity.4
                @Override // androidx.lifecycle.k
                public void d(m mVar, i.b bVar) {
                    if (bVar == i.b.ON_DESTROY) {
                        ComponentActivity.this.f198d.b();
                        if (!ComponentActivity.this.isChangingConfigurations()) {
                            ComponentActivity.this.q().a();
                        }
                    }
                }
            });
            a().a(new k() { // from class: androidx.activity.ComponentActivity.5
                @Override // androidx.lifecycle.k
                public void d(m mVar, i.b bVar) {
                    ComponentActivity.this.z();
                    ComponentActivity.this.a().c(this);
                }
            });
            if (19 <= i8 && i8 <= 23) {
                a().a(new ImmLeaksCleaner(this));
            }
            d().d("android:support:activity-result", new c());
            y(new d());
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    private void A() {
        c0.a(getWindow().getDecorView(), this);
        d0.a(getWindow().getDecorView(), this);
        androidx.savedstate.d.a(getWindow().getDecorView(), this);
    }

    @Deprecated
    public Object B() {
        return null;
    }

    public final <I, O> androidx.activity.result.c<I> C(c.a<I, O> aVar, androidx.activity.result.b<O> bVar) {
        return D(aVar, this.f206p, bVar);
    }

    public final <I, O> androidx.activity.result.c<I> D(c.a<I, O> aVar, ActivityResultRegistry activityResultRegistry, androidx.activity.result.b<O> bVar) {
        return activityResultRegistry.i("activity_rq#" + this.f205n.getAndIncrement(), this, aVar, bVar);
    }

    @Override // androidx.core.app.f, androidx.lifecycle.m
    public i a() {
        return this.f199e;
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        A();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.c
    public final OnBackPressedDispatcher c() {
        return this.f203l;
    }

    @Override // androidx.savedstate.c
    public final SavedStateRegistry d() {
        return this.f200g.b();
    }

    @Override // androidx.activity.result.d
    public final ActivityResultRegistry j() {
        return this.f206p;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    @Deprecated
    public void onActivityResult(int i8, int i9, Intent intent) {
        if (!this.f206p.b(i8, i9, intent)) {
            super.onActivityResult(i8, i9, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f203l.c();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f200g.c(bundle);
        this.f198d.c(this);
        super.onCreate(bundle);
        v.g(this);
        int i8 = this.f204m;
        if (i8 != 0) {
            setContentView(i8);
        }
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        if (!this.f206p.b(i8, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) && Build.VERSION.SDK_INT >= 23) {
            super.onRequestPermissionsResult(i8, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        Object B = B();
        a0 a0Var = this.f201h;
        if (a0Var == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            a0Var = eVar.f221b;
        }
        if (a0Var == null && B == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.f220a = B;
        eVar2.f221b = a0Var;
        return eVar2;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.core.app.f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        i a8 = a();
        if (a8 instanceof n) {
            ((n) a8).o(i.c.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f200g.d(bundle);
    }

    @Override // androidx.lifecycle.b0
    public a0 q() {
        if (getApplication() != null) {
            z();
            return this.f201h;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (u0.a.d()) {
                u0.a.a("reportFullyDrawn() for " + getComponentName());
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 > 19 || (i8 == 19 && androidx.core.content.a.a(this, "android.permission.UPDATE_DEVICE_STATS") == 0)) {
                super.reportFullyDrawn();
            }
        } finally {
            u0.a.b();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i8) {
        A();
        super.setContentView(i8);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        A();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        A();
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i8) {
        super.startActivityForResult(intent, i8);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        super.startActivityForResult(intent, i8, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11) {
        super.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11, Bundle bundle) {
        super.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11, bundle);
    }

    @Override // androidx.lifecycle.h
    public z.b v() {
        if (getApplication() != null) {
            if (this.f202j == null) {
                this.f202j = new x(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            }
            return this.f202j;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void y(b.b bVar) {
        this.f198d.a(bVar);
    }

    void z() {
        if (this.f201h == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.f201h = eVar.f221b;
            }
            if (this.f201h == null) {
                this.f201h = new a0();
            }
        }
    }
}

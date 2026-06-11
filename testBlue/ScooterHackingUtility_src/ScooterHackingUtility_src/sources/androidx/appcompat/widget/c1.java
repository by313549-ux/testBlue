package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.a0;
import androidx.core.view.c0;

/* loaded from: classes.dex */
class c1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: n  reason: collision with root package name */
    private static c1 f933n;

    /* renamed from: p  reason: collision with root package name */
    private static c1 f934p;

    /* renamed from: a  reason: collision with root package name */
    private final View f935a;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence f936c;

    /* renamed from: d  reason: collision with root package name */
    private final int f937d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f938e = new a();

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f939g = new b();

    /* renamed from: h  reason: collision with root package name */
    private int f940h;

    /* renamed from: j  reason: collision with root package name */
    private int f941j;

    /* renamed from: l  reason: collision with root package name */
    private d1 f942l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f943m;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.this.g(false);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.this.c();
        }
    }

    private c1(View view, CharSequence charSequence) {
        this.f935a = view;
        this.f936c = charSequence;
        this.f937d = c0.c(ViewConfiguration.get(view.getContext()));
        b();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void a() {
        this.f935a.removeCallbacks(this.f938e);
    }

    private void b() {
        this.f940h = Integer.MAX_VALUE;
        this.f941j = Integer.MAX_VALUE;
    }

    private void d() {
        this.f935a.postDelayed(this.f938e, ViewConfiguration.getLongPressTimeout());
    }

    private static void e(c1 c1Var) {
        c1 c1Var2 = f933n;
        if (c1Var2 != null) {
            c1Var2.a();
        }
        f933n = c1Var;
        if (c1Var != null) {
            c1Var.d();
        }
    }

    public static void f(View view, CharSequence charSequence) {
        c1 c1Var = f933n;
        if (c1Var != null && c1Var.f935a == view) {
            e(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            c1 c1Var2 = f934p;
            if (c1Var2 != null && c1Var2.f935a == view) {
                c1Var2.c();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new c1(view, charSequence);
    }

    private boolean h(MotionEvent motionEvent) {
        int x7 = (int) motionEvent.getX();
        int y7 = (int) motionEvent.getY();
        if (Math.abs(x7 - this.f940h) <= this.f937d && Math.abs(y7 - this.f941j) <= this.f937d) {
            return false;
        }
        this.f940h = x7;
        this.f941j = y7;
        return true;
    }

    void c() {
        if (f934p == this) {
            f934p = null;
            d1 d1Var = this.f942l;
            if (d1Var != null) {
                d1Var.c();
                this.f942l = null;
                b();
                this.f935a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f933n == this) {
            e(null);
        }
        this.f935a.removeCallbacks(this.f939g);
    }

    void g(boolean z7) {
        long j8;
        if (a0.V(this.f935a)) {
            e(null);
            c1 c1Var = f934p;
            if (c1Var != null) {
                c1Var.c();
            }
            f934p = this;
            this.f943m = z7;
            d1 d1Var = new d1(this.f935a.getContext());
            this.f942l = d1Var;
            d1Var.e(this.f935a, this.f940h, this.f941j, this.f943m, this.f936c);
            this.f935a.addOnAttachStateChangeListener(this);
            if (this.f943m) {
                j8 = 2500;
            } else {
                j8 = ((a0.P(this.f935a) & 1) == 1 ? 3000L : 15000L) - ViewConfiguration.getLongPressTimeout();
            }
            this.f935a.removeCallbacks(this.f939g);
            this.f935a.postDelayed(this.f939g, j8);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f942l != null && this.f943m) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f935a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                b();
                c();
            }
        } else if (this.f935a.isEnabled() && this.f942l == null && h(motionEvent)) {
            e(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f940h = view.getWidth() / 2;
        this.f941j = view.getHeight() / 2;
        g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        c();
    }
}

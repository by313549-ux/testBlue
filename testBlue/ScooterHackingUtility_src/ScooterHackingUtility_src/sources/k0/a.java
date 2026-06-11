package k0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.a0;
import f0.d;
import f0.e;
import java.util.ArrayList;
import java.util.List;
import k0.b;
import n.h;

/* loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {

    /* renamed from: n  reason: collision with root package name */
    private static final Rect f7268n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o  reason: collision with root package name */
    private static final b.a<f0.c> f7269o = new C0114a();

    /* renamed from: p  reason: collision with root package name */
    private static final b.AbstractC0115b<h<f0.c>, f0.c> f7270p = new b();

    /* renamed from: h  reason: collision with root package name */
    private final AccessibilityManager f7275h;

    /* renamed from: i  reason: collision with root package name */
    private final View f7276i;

    /* renamed from: j  reason: collision with root package name */
    private c f7277j;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f7271d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final Rect f7272e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    private final Rect f7273f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private final int[] f7274g = new int[2];

    /* renamed from: k  reason: collision with root package name */
    int f7278k = Integer.MIN_VALUE;

    /* renamed from: l  reason: collision with root package name */
    int f7279l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private int f7280m = Integer.MIN_VALUE;

    /* renamed from: k0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0114a implements b.a<f0.c> {
        C0114a() {
        }

        /* renamed from: b */
        public void a(f0.c cVar, Rect rect) {
            cVar.l(rect);
        }
    }

    /* loaded from: classes.dex */
    class b implements b.AbstractC0115b<h<f0.c>, f0.c> {
        b() {
        }

        /* renamed from: c */
        public f0.c b(h<f0.c> hVar, int i8) {
            return hVar.l(i8);
        }

        /* renamed from: d */
        public int a(h<f0.c> hVar) {
            return hVar.k();
        }
    }

    /* loaded from: classes.dex */
    private class c extends d {
        c() {
        }

        @Override // f0.d
        public f0.c b(int i8) {
            return f0.c.M(a.this.J(i8));
        }

        @Override // f0.d
        public f0.c d(int i8) {
            int i9 = i8 == 2 ? a.this.f7278k : a.this.f7279l;
            if (i9 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i9);
        }

        @Override // f0.d
        public boolean f(int i8, int i9, Bundle bundle) {
            return a.this.R(i8, i9, bundle);
        }
    }

    public a(View view) {
        if (view != null) {
            this.f7276i = view;
            this.f7275h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (a0.D(view) == 0) {
                a0.D0(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    private static Rect D(View view, int i8, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i8 == 17) {
            rect.set(width, 0, width, height);
        } else if (i8 == 33) {
            rect.set(0, height, width, height);
        } else if (i8 == 66) {
            rect.set(-1, 0, -1, height);
        } else if (i8 == 130) {
            rect.set(0, -1, width, -1);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return rect;
    }

    private boolean G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f7276i.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f7276i;
        do {
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
                if (view.getAlpha() <= 0.0f) {
                    break;
                }
            } else {
                return parent != null;
            }
        } while (view.getVisibility() == 0);
        return false;
    }

    private static int H(int i8) {
        if (i8 == 19) {
            return 33;
        }
        if (i8 != 21) {
            return i8 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean I(int i8, Rect rect) {
        Object obj;
        h<f0.c> y7 = y();
        int i9 = this.f7279l;
        int i10 = Integer.MIN_VALUE;
        f0.c e8 = i9 == Integer.MIN_VALUE ? null : y7.e(i9);
        if (i8 == 1 || i8 == 2) {
            obj = b.d(y7, f7270p, f7269o, e8, i8, a0.F(this.f7276i) == 1, false);
        } else if (i8 == 17 || i8 == 33 || i8 == 66 || i8 == 130) {
            Rect rect2 = new Rect();
            int i11 = this.f7279l;
            if (i11 != Integer.MIN_VALUE) {
                z(i11, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f7276i, i8, rect2);
            }
            obj = b.c(y7, f7270p, f7269o, e8, rect2, i8);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        f0.c cVar = (f0.c) obj;
        if (cVar != null) {
            i10 = y7.i(y7.h(cVar));
        }
        return V(i10);
    }

    private boolean S(int i8, int i9, Bundle bundle) {
        return i9 != 1 ? i9 != 2 ? i9 != 64 ? i9 != 128 ? L(i8, i9, bundle) : n(i8) : U(i8) : o(i8) : V(i8);
    }

    private boolean T(int i8, Bundle bundle) {
        return a0.h0(this.f7276i, i8, bundle);
    }

    private boolean U(int i8) {
        int i9;
        if (!this.f7275h.isEnabled() || !this.f7275h.isTouchExplorationEnabled() || (i9 = this.f7278k) == i8) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            n(i9);
        }
        this.f7278k = i8;
        this.f7276i.invalidate();
        W(i8, 32768);
        return true;
    }

    private void X(int i8) {
        int i9 = this.f7280m;
        if (i9 != i8) {
            this.f7280m = i8;
            W(i8, 128);
            W(i9, 256);
        }
    }

    private boolean n(int i8) {
        if (this.f7278k != i8) {
            return false;
        }
        this.f7278k = Integer.MIN_VALUE;
        this.f7276i.invalidate();
        W(i8, 65536);
        return true;
    }

    private boolean p() {
        int i8 = this.f7279l;
        return i8 != Integer.MIN_VALUE && L(i8, 16, null);
    }

    private AccessibilityEvent q(int i8, int i9) {
        return i8 != -1 ? r(i8, i9) : s(i9);
    }

    private AccessibilityEvent r(int i8, int i9) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i9);
        f0.c J = J(i8);
        obtain.getText().add(J.v());
        obtain.setContentDescription(J.q());
        obtain.setScrollable(J.H());
        obtain.setPassword(J.G());
        obtain.setEnabled(J.C());
        obtain.setChecked(J.A());
        N(i8, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(J.o());
            e.c(obtain, this.f7276i, i8);
            obtain.setPackageName(this.f7276i.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    private AccessibilityEvent s(int i8) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i8);
        this.f7276i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private f0.c t(int i8) {
        f0.c K = f0.c.K();
        K.c0(true);
        K.e0(true);
        K.X("android.view.View");
        Rect rect = f7268n;
        K.T(rect);
        K.U(rect);
        K.l0(this.f7276i);
        P(i8, K);
        if (K.v() == null && K.q() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        K.l(this.f7272e);
        if (!this.f7272e.equals(rect)) {
            int j8 = K.j();
            if ((j8 & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((j8 & 128) == 0) {
                K.j0(this.f7276i.getContext().getPackageName());
                K.s0(this.f7276i, i8);
                if (this.f7278k == i8) {
                    K.R(true);
                    K.a(128);
                } else {
                    K.R(false);
                    K.a(64);
                }
                boolean z7 = this.f7279l == i8;
                if (z7) {
                    K.a(2);
                } else if (K.D()) {
                    K.a(1);
                }
                K.f0(z7);
                this.f7276i.getLocationOnScreen(this.f7274g);
                K.m(this.f7271d);
                if (this.f7271d.equals(rect)) {
                    K.l(this.f7271d);
                    if (K.f6455b != -1) {
                        f0.c K2 = f0.c.K();
                        for (int i9 = K.f6455b; i9 != -1; i9 = K2.f6455b) {
                            K2.m0(this.f7276i, -1);
                            K2.T(f7268n);
                            P(i9, K2);
                            K2.l(this.f7272e);
                            Rect rect2 = this.f7271d;
                            Rect rect3 = this.f7272e;
                            rect2.offset(rect3.left, rect3.top);
                        }
                        K2.O();
                    }
                    this.f7271d.offset(this.f7274g[0] - this.f7276i.getScrollX(), this.f7274g[1] - this.f7276i.getScrollY());
                }
                if (this.f7276i.getLocalVisibleRect(this.f7273f)) {
                    this.f7273f.offset(this.f7274g[0] - this.f7276i.getScrollX(), this.f7274g[1] - this.f7276i.getScrollY());
                    if (this.f7271d.intersect(this.f7273f)) {
                        K.U(this.f7271d);
                        if (G(this.f7271d)) {
                            K.w0(true);
                        }
                    }
                }
                return K;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    private f0.c u() {
        f0.c L = f0.c.L(this.f7276i);
        a0.f0(this.f7276i, L);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (L.n() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                L.c(this.f7276i, ((Integer) arrayList.get(i8)).intValue());
            }
            return L;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    private h<f0.c> y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        h<f0.c> hVar = new h<>();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            hVar.j(arrayList.get(i8).intValue(), t(arrayList.get(i8).intValue()));
        }
        return hVar;
    }

    private void z(int i8, Rect rect) {
        J(i8).l(rect);
    }

    public final int A() {
        return this.f7279l;
    }

    protected abstract int B(float f8, float f9);

    protected abstract void C(List<Integer> list);

    public final void E(int i8) {
        F(i8, 0);
    }

    public final void F(int i8, int i9) {
        ViewParent parent;
        if (i8 != Integer.MIN_VALUE && this.f7275h.isEnabled() && (parent = this.f7276i.getParent()) != null) {
            AccessibilityEvent q8 = q(i8, 2048);
            f0.b.b(q8, i9);
            parent.requestSendAccessibilityEvent(this.f7276i, q8);
        }
    }

    f0.c J(int i8) {
        return i8 == -1 ? u() : t(i8);
    }

    public final void K(boolean z7, int i8, Rect rect) {
        int i9 = this.f7279l;
        if (i9 != Integer.MIN_VALUE) {
            o(i9);
        }
        if (z7) {
            I(i8, rect);
        }
    }

    protected abstract boolean L(int i8, int i9, Bundle bundle);

    protected void M(AccessibilityEvent accessibilityEvent) {
    }

    protected void N(int i8, AccessibilityEvent accessibilityEvent) {
    }

    protected void O(f0.c cVar) {
    }

    protected abstract void P(int i8, f0.c cVar);

    protected void Q(int i8, boolean z7) {
    }

    boolean R(int i8, int i9, Bundle bundle) {
        return i8 != -1 ? S(i8, i9, bundle) : T(i9, bundle);
    }

    public final boolean V(int i8) {
        int i9;
        if ((!this.f7276i.isFocused() && !this.f7276i.requestFocus()) || (i9 = this.f7279l) == i8) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            o(i9);
        }
        if (i8 == Integer.MIN_VALUE) {
            return false;
        }
        this.f7279l = i8;
        Q(i8, true);
        W(i8, 8);
        return true;
    }

    public final boolean W(int i8, int i9) {
        ViewParent parent;
        if (i8 == Integer.MIN_VALUE || !this.f7275h.isEnabled() || (parent = this.f7276i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f7276i, q(i8, i9));
    }

    @Override // androidx.core.view.a
    public d b(View view) {
        if (this.f7277j == null) {
            this.f7277j = new c();
        }
        return this.f7277j;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        M(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void g(View view, f0.c cVar) {
        super.g(view, cVar);
        O(cVar);
    }

    public final boolean o(int i8) {
        if (this.f7279l != i8) {
            return false;
        }
        this.f7279l = Integer.MIN_VALUE;
        Q(i8, false);
        W(i8, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (!this.f7275h.isEnabled() || !this.f7275h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int B = B(motionEvent.getX(), motionEvent.getY());
            X(B);
            return B != Integer.MIN_VALUE;
        } else if (action != 10 || this.f7280m == Integer.MIN_VALUE) {
            return false;
        } else {
            X(Integer.MIN_VALUE);
            return true;
        }
    }

    public final boolean w(KeyEvent keyEvent) {
        int i8 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int H = H(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z7 = false;
                        while (i8 < repeatCount && I(H, null)) {
                            i8++;
                            z7 = true;
                        }
                        return z7;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            p();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return I(2, null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return I(1, null);
            }
            return false;
        }
    }

    public final int x() {
        return this.f7278k;
    }
}

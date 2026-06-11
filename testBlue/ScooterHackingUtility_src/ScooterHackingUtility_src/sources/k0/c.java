package k0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.a0;
import java.util.Arrays;

/* loaded from: classes.dex */
public class c {

    /* renamed from: x  reason: collision with root package name */
    private static final Interpolator f7286x = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f7287a;

    /* renamed from: b  reason: collision with root package name */
    private int f7288b;

    /* renamed from: d  reason: collision with root package name */
    private float[] f7290d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f7291e;

    /* renamed from: f  reason: collision with root package name */
    private float[] f7292f;

    /* renamed from: g  reason: collision with root package name */
    private float[] f7293g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f7294h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f7295i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f7296j;

    /* renamed from: k  reason: collision with root package name */
    private int f7297k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f7298l;

    /* renamed from: m  reason: collision with root package name */
    private float f7299m;

    /* renamed from: n  reason: collision with root package name */
    private float f7300n;

    /* renamed from: o  reason: collision with root package name */
    private int f7301o;

    /* renamed from: p  reason: collision with root package name */
    private final int f7302p;

    /* renamed from: q  reason: collision with root package name */
    private int f7303q;

    /* renamed from: r  reason: collision with root package name */
    private OverScroller f7304r;

    /* renamed from: s  reason: collision with root package name */
    private final AbstractC0116c f7305s;

    /* renamed from: t  reason: collision with root package name */
    private View f7306t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f7307u;

    /* renamed from: v  reason: collision with root package name */
    private final ViewGroup f7308v;

    /* renamed from: c  reason: collision with root package name */
    private int f7289c = -1;

    /* renamed from: w  reason: collision with root package name */
    private final Runnable f7309w = new b();

    /* loaded from: classes.dex */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f8) {
            float f9 = f8 - 1.0f;
            return (f9 * f9 * f9 * f9 * f9) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.E(0);
        }
    }

    /* renamed from: k0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0116c {
        public abstract int a(View view, int i8, int i9);

        public abstract int b(View view, int i8, int i9);

        public int c(int i8) {
            return i8;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i8, int i9) {
        }

        public boolean g(int i8) {
            return false;
        }

        public void h(int i8, int i9) {
        }

        public void i(View view, int i8) {
        }

        public abstract void j(int i8);

        public abstract void k(View view, int i8, int i9, int i10, int i11);

        public abstract void l(View view, float f8, float f9);

        public abstract boolean m(View view, int i8);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0116c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (cVar != null) {
            this.f7308v = viewGroup;
            this.f7305s = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int i8 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f7302p = i8;
            this.f7301o = i8;
            this.f7288b = viewConfiguration.getScaledTouchSlop();
            this.f7299m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f7300n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f7304r = new OverScroller(context, f7286x);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    private void A() {
        this.f7298l.computeCurrentVelocity(1000, this.f7299m);
        n(e(this.f7298l.getXVelocity(this.f7289c), this.f7300n, this.f7299m), e(this.f7298l.getYVelocity(this.f7289c), this.f7300n, this.f7299m));
    }

    private void B(float f8, float f9, int i8) {
        boolean c8 = c(f8, f9, i8, 1);
        if (c(f9, f8, i8, 4)) {
            c8 |= true;
        }
        if (c(f8, f9, i8, 2)) {
            boolean z7 = c8 ? 1 : 0;
            char c9 = c8 ? 1 : 0;
            c8 = z7 | true;
        }
        if (c(f9, f8, i8, 8)) {
            boolean z8 = c8 ? 1 : 0;
            char c10 = c8 ? 1 : 0;
            c8 = z8 | true;
        }
        if (c8) {
            int[] iArr = this.f7295i;
            int i9 = iArr[i8];
            int i10 = c8 ? 1 : 0;
            char c11 = c8 ? 1 : 0;
            iArr[i8] = i9 | i10;
            AbstractC0116c cVar = this.f7305s;
            int i11 = c8 ? 1 : 0;
            int i12 = c8 ? 1 : 0;
            int i13 = c8 ? 1 : 0;
            int i14 = c8 ? 1 : 0;
            cVar.f(i11, i8);
        }
    }

    private void C(float f8, float f9, int i8) {
        q(i8);
        float[] fArr = this.f7290d;
        this.f7292f[i8] = f8;
        fArr[i8] = f8;
        float[] fArr2 = this.f7291e;
        this.f7293g[i8] = f9;
        fArr2[i8] = f9;
        this.f7294h[i8] = t((int) f8, (int) f9);
        this.f7297k |= 1 << i8;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i8 = 0; i8 < pointerCount; i8++) {
            int pointerId = motionEvent.getPointerId(i8);
            if (x(pointerId)) {
                float x7 = motionEvent.getX(i8);
                float y7 = motionEvent.getY(i8);
                this.f7292f[pointerId] = x7;
                this.f7293g[pointerId] = y7;
            }
        }
    }

    private boolean c(float f8, float f9, int i8, int i9) {
        float abs = Math.abs(f8);
        float abs2 = Math.abs(f9);
        if ((this.f7294h[i8] & i9) != i9 || (this.f7303q & i9) == 0 || (this.f7296j[i8] & i9) == i9 || (this.f7295i[i8] & i9) == i9) {
            return false;
        }
        int i10 = this.f7288b;
        if (abs <= i10 && abs2 <= i10) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f7305s.g(i9)) {
            return (this.f7295i[i8] & i9) == 0 && abs > ((float) this.f7288b);
        }
        int[] iArr = this.f7296j;
        iArr[i8] = iArr[i8] | i9;
        return false;
    }

    private boolean d(View view, float f8, float f9) {
        if (view == null) {
            return false;
        }
        boolean z7 = this.f7305s.d(view) > 0;
        boolean z8 = this.f7305s.e(view) > 0;
        if (!z7 || !z8) {
            return z7 ? Math.abs(f8) > ((float) this.f7288b) : z8 && Math.abs(f9) > ((float) this.f7288b);
        }
        int i8 = this.f7288b;
        return (f8 * f8) + (f9 * f9) > ((float) (i8 * i8));
    }

    private float e(float f8, float f9, float f10) {
        float abs = Math.abs(f8);
        if (abs < f9) {
            return 0.0f;
        }
        return abs > f10 ? f8 > 0.0f ? f10 : -f10 : f8;
    }

    private int f(int i8, int i9, int i10) {
        int abs = Math.abs(i8);
        if (abs < i9) {
            return 0;
        }
        return abs > i10 ? i8 > 0 ? i10 : -i10 : i8;
    }

    private void g() {
        float[] fArr = this.f7290d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f7291e, 0.0f);
            Arrays.fill(this.f7292f, 0.0f);
            Arrays.fill(this.f7293g, 0.0f);
            Arrays.fill(this.f7294h, 0);
            Arrays.fill(this.f7295i, 0);
            Arrays.fill(this.f7296j, 0);
            this.f7297k = 0;
        }
    }

    private void h(int i8) {
        if (this.f7290d != null && w(i8)) {
            this.f7290d[i8] = 0.0f;
            this.f7291e[i8] = 0.0f;
            this.f7292f[i8] = 0.0f;
            this.f7293g[i8] = 0.0f;
            this.f7294h[i8] = 0;
            this.f7295i[i8] = 0;
            this.f7296j[i8] = 0;
            this.f7297k = (~(1 << i8)) & this.f7297k;
        }
    }

    private int i(int i8, int i9, int i10) {
        if (i8 == 0) {
            return 0;
        }
        int width = this.f7308v.getWidth();
        float f8 = width / 2;
        float o8 = f8 + (o(Math.min(1.0f, Math.abs(i8) / width)) * f8);
        int abs = Math.abs(i9);
        return Math.min(abs > 0 ? Math.round(Math.abs(o8 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i8) / i10) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i8, int i9, int i10, int i11) {
        float f8;
        float f9;
        float f10;
        float f11;
        int f12 = f(i10, (int) this.f7300n, (int) this.f7299m);
        int f13 = f(i11, (int) this.f7300n, (int) this.f7299m);
        int abs = Math.abs(i8);
        int abs2 = Math.abs(i9);
        int abs3 = Math.abs(f12);
        int abs4 = Math.abs(f13);
        int i12 = abs3 + abs4;
        int i13 = abs + abs2;
        if (f12 != 0) {
            f9 = abs3;
            f8 = i12;
        } else {
            f9 = abs;
            f8 = i13;
        }
        float f14 = f9 / f8;
        if (f13 != 0) {
            f11 = abs4;
            f10 = i12;
        } else {
            f11 = abs2;
            f10 = i13;
        }
        return (int) ((i(i8, f12, this.f7305s.d(view)) * f14) + (i(i9, f13, this.f7305s.e(view)) * (f11 / f10)));
    }

    public static c l(ViewGroup viewGroup, float f8, AbstractC0116c cVar) {
        c m8 = m(viewGroup, cVar);
        m8.f7288b = (int) (m8.f7288b * (1.0f / f8));
        return m8;
    }

    public static c m(ViewGroup viewGroup, AbstractC0116c cVar) {
        return new c(viewGroup.getContext(), viewGroup, cVar);
    }

    private void n(float f8, float f9) {
        this.f7307u = true;
        this.f7305s.l(this.f7306t, f8, f9);
        this.f7307u = false;
        if (this.f7287a == 1) {
            E(0);
        }
    }

    private float o(float f8) {
        return (float) Math.sin((f8 - 0.5f) * 0.47123894f);
    }

    private void p(int i8, int i9, int i10, int i11) {
        int left = this.f7306t.getLeft();
        int top = this.f7306t.getTop();
        if (i10 != 0) {
            i8 = this.f7305s.a(this.f7306t, i8, i10);
            a0.c0(this.f7306t, i8 - left);
        }
        if (i11 != 0) {
            i9 = this.f7305s.b(this.f7306t, i9, i11);
            a0.d0(this.f7306t, i9 - top);
        }
        if (i10 != 0 || i11 != 0) {
            this.f7305s.k(this.f7306t, i8, i9, i8 - left, i9 - top);
        }
    }

    private void q(int i8) {
        float[] fArr = this.f7290d;
        if (fArr == null || fArr.length <= i8) {
            int i9 = i8 + 1;
            float[] fArr2 = new float[i9];
            float[] fArr3 = new float[i9];
            float[] fArr4 = new float[i9];
            float[] fArr5 = new float[i9];
            int[] iArr = new int[i9];
            int[] iArr2 = new int[i9];
            int[] iArr3 = new int[i9];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f7291e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f7292f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f7293g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f7294h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f7295i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f7296j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f7290d = fArr2;
            this.f7291e = fArr3;
            this.f7292f = fArr4;
            this.f7293g = fArr5;
            this.f7294h = iArr;
            this.f7295i = iArr2;
            this.f7296j = iArr3;
        }
    }

    private boolean s(int i8, int i9, int i10, int i11) {
        int left = this.f7306t.getLeft();
        int top = this.f7306t.getTop();
        int i12 = i8 - left;
        int i13 = i9 - top;
        if (i12 == 0 && i13 == 0) {
            this.f7304r.abortAnimation();
            E(0);
            return false;
        }
        this.f7304r.startScroll(left, top, i12, i13, j(this.f7306t, i12, i13, i10, i11));
        E(2);
        return true;
    }

    private int t(int i8, int i9) {
        int i10 = i8 < this.f7308v.getLeft() + this.f7301o ? 1 : 0;
        if (i9 < this.f7308v.getTop() + this.f7301o) {
            i10 |= 4;
        }
        if (i8 > this.f7308v.getRight() - this.f7301o) {
            i10 |= 2;
        }
        return i9 > this.f7308v.getBottom() - this.f7301o ? i10 | 8 : i10;
    }

    private boolean x(int i8) {
        if (w(i8)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i8 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void E(int i8) {
        this.f7308v.removeCallbacks(this.f7309w);
        if (this.f7287a != i8) {
            this.f7287a = i8;
            this.f7305s.j(i8);
            if (this.f7287a == 0) {
                this.f7306t = null;
            }
        }
    }

    public boolean F(int i8, int i9) {
        if (this.f7307u) {
            return s(i8, i9, (int) this.f7298l.getXVelocity(this.f7289c), (int) this.f7298l.getYVelocity(this.f7289c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* WARN: Code restructure failed: missing block: B:47:0x00dd, code lost:
        if (r12 != r11) goto L_0x00e6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.c.G(android.view.MotionEvent):boolean");
    }

    public boolean H(View view, int i8, int i9) {
        this.f7306t = view;
        this.f7289c = -1;
        boolean s8 = s(i8, i9, 0, 0);
        if (!s8 && this.f7287a == 0 && this.f7306t != null) {
            this.f7306t = null;
        }
        return s8;
    }

    boolean I(View view, int i8) {
        if (view == this.f7306t && this.f7289c == i8) {
            return true;
        }
        if (view == null || !this.f7305s.m(view, i8)) {
            return false;
        }
        this.f7289c = i8;
        b(view, i8);
        return true;
    }

    public void a() {
        this.f7289c = -1;
        g();
        VelocityTracker velocityTracker = this.f7298l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7298l = null;
        }
    }

    public void b(View view, int i8) {
        if (view.getParent() == this.f7308v) {
            this.f7306t = view;
            this.f7289c = i8;
            this.f7305s.i(view, i8);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f7308v + ")");
    }

    public boolean k(boolean z7) {
        if (this.f7287a == 2) {
            boolean computeScrollOffset = this.f7304r.computeScrollOffset();
            int currX = this.f7304r.getCurrX();
            int currY = this.f7304r.getCurrY();
            int left = currX - this.f7306t.getLeft();
            int top = currY - this.f7306t.getTop();
            if (left != 0) {
                a0.c0(this.f7306t, left);
            }
            if (top != 0) {
                a0.d0(this.f7306t, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f7305s.k(this.f7306t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f7304r.getFinalX() && currY == this.f7304r.getFinalY()) {
                this.f7304r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z7) {
                    this.f7308v.post(this.f7309w);
                } else {
                    E(0);
                }
            }
        }
        return this.f7287a == 2;
    }

    public View r(int i8, int i9) {
        for (int childCount = this.f7308v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f7308v.getChildAt(this.f7305s.c(childCount));
            if (i8 >= childAt.getLeft() && i8 < childAt.getRight() && i9 >= childAt.getTop() && i9 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f7288b;
    }

    public boolean v(int i8, int i9) {
        return y(this.f7306t, i8, i9);
    }

    public boolean w(int i8) {
        return ((1 << i8) & this.f7297k) != 0;
    }

    public boolean y(View view, int i8, int i9) {
        return view != null && i8 >= view.getLeft() && i8 < view.getRight() && i9 >= view.getTop() && i9 < view.getBottom();
    }

    public void z(MotionEvent motionEvent) {
        int i8;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f7298l == null) {
            this.f7298l = VelocityTracker.obtain();
        }
        this.f7298l.addMovement(motionEvent);
        int i9 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f7287a != 1) {
                        int pointerCount = motionEvent.getPointerCount();
                        while (i9 < pointerCount) {
                            int pointerId = motionEvent.getPointerId(i9);
                            if (x(pointerId)) {
                                float x7 = motionEvent.getX(i9);
                                float y7 = motionEvent.getY(i9);
                                float f8 = x7 - this.f7290d[pointerId];
                                float f9 = y7 - this.f7291e[pointerId];
                                B(f8, f9, pointerId);
                                if (this.f7287a != 1) {
                                    View r8 = r((int) x7, (int) y7);
                                    if (d(r8, f8, f9) && I(r8, pointerId)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i9++;
                        }
                    } else if (x(this.f7289c)) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f7289c);
                        float x8 = motionEvent.getX(findPointerIndex);
                        float y8 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f7292f;
                        int i10 = this.f7289c;
                        int i11 = (int) (x8 - fArr[i10]);
                        int i12 = (int) (y8 - this.f7293g[i10]);
                        p(this.f7306t.getLeft() + i11, this.f7306t.getTop() + i12, i11, i12);
                    } else {
                        return;
                    }
                    D(motionEvent);
                    return;
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x9 = motionEvent.getX(actionIndex);
                        float y9 = motionEvent.getY(actionIndex);
                        C(x9, y9, pointerId2);
                        if (this.f7287a == 0) {
                            I(r((int) x9, (int) y9), pointerId2);
                            int i13 = this.f7294h[pointerId2];
                            int i14 = this.f7303q;
                            if ((i13 & i14) != 0) {
                                this.f7305s.h(i13 & i14, pointerId2);
                                return;
                            }
                            return;
                        } else if (v((int) x9, (int) y9)) {
                            I(this.f7306t, pointerId2);
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 6) {
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        if (this.f7287a == 1 && pointerId3 == this.f7289c) {
                            int pointerCount2 = motionEvent.getPointerCount();
                            while (true) {
                                if (i9 >= pointerCount2) {
                                    i8 = -1;
                                    break;
                                }
                                int pointerId4 = motionEvent.getPointerId(i9);
                                if (pointerId4 != this.f7289c) {
                                    View r9 = r((int) motionEvent.getX(i9), (int) motionEvent.getY(i9));
                                    View view = this.f7306t;
                                    if (r9 == view && I(view, pointerId4)) {
                                        i8 = this.f7289c;
                                        break;
                                    }
                                }
                                i9++;
                            }
                            if (i8 == -1) {
                                A();
                            }
                        }
                        h(pointerId3);
                        return;
                    } else {
                        return;
                    }
                } else if (this.f7287a == 1) {
                    n(0.0f, 0.0f);
                }
            } else if (this.f7287a == 1) {
                A();
            }
            a();
            return;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View r10 = r((int) x10, (int) y10);
        C(x10, y10, pointerId5);
        I(r10, pointerId5);
        int i15 = this.f7294h[pointerId5];
        int i16 = this.f7303q;
        if ((i15 & i16) != 0) {
            this.f7305s.h(i15 & i16, pointerId5);
        }
    }
}

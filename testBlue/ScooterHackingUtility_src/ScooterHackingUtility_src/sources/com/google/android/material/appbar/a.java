package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class a<V extends View> extends c<V> {

    /* renamed from: d  reason: collision with root package name */
    private Runnable f4311d;

    /* renamed from: e  reason: collision with root package name */
    OverScroller f4312e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f4313f;

    /* renamed from: h  reason: collision with root package name */
    private int f4315h;

    /* renamed from: j  reason: collision with root package name */
    private VelocityTracker f4317j;

    /* renamed from: g  reason: collision with root package name */
    private int f4314g = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f4316i = -1;

    /* INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0064a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final CoordinatorLayout f4318a;

        /* renamed from: c  reason: collision with root package name */
        private final V f4319c;

        RunnableC0064a(CoordinatorLayout coordinatorLayout, V v7) {
            this.f4318a = coordinatorLayout;
            this.f4319c = v7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f4319c != null && (overScroller = a.this.f4312e) != null) {
                if (overScroller.computeScrollOffset()) {
                    a aVar = a.this;
                    aVar.P(this.f4318a, this.f4319c, aVar.f4312e.getCurrY());
                    a0.k0(this.f4319c, this);
                    return;
                }
                a.this.N(this.f4318a, this.f4319c);
            }
        }
    }

    public a() {
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void I() {
        if (this.f4317j == null) {
            this.f4317j = VelocityTracker.obtain();
        }
    }

    /* WARN: Removed duplicated region for block: B:26:0x007b  */
    /* WARN: Removed duplicated region for block: B:29:0x0085  */
    /* WARN: Removed duplicated region for block: B:32:0x008c A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:34:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean D(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L_0x004e
            r4 = 2
            if (r0 == r4) goto L_0x002d
            r12 = 3
            if (r0 == r12) goto L_0x0072
            r12 = 6
            if (r0 == r12) goto L_0x0013
            goto L_0x004c
        L_0x0013:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L_0x001b
            r12 = 1
            goto L_0x001c
        L_0x001b:
            r12 = 0
        L_0x001c:
            int r13 = r14.getPointerId(r12)
            r11.f4314g = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f4315h = r12
            goto L_0x004c
        L_0x002d:
            int r0 = r11.f4314g
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L_0x0036
            return r3
        L_0x0036:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f4315h
            int r7 = r1 - r0
            r11.f4315h = r0
            int r8 = r11.K(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.O(r5, r6, r7, r8, r9)
        L_0x004c:
            r12 = 0
            goto L_0x0081
        L_0x004e:
            android.view.VelocityTracker r0 = r11.f4317j
            if (r0 == 0) goto L_0x0072
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f4317j
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f4317j
            int r4 = r11.f4314g
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.L(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.J(r6, r7, r8, r9, r10)
            r12 = 1
            goto L_0x0073
        L_0x0072:
            r12 = 0
        L_0x0073:
            r11.f4313f = r3
            r11.f4314g = r1
            android.view.VelocityTracker r13 = r11.f4317j
            if (r13 == 0) goto L_0x0081
            r13.recycle()
            r13 = 0
            r11.f4317j = r13
        L_0x0081:
            android.view.VelocityTracker r13 = r11.f4317j
            if (r13 == 0) goto L_0x0088
            r13.addMovement(r14)
        L_0x0088:
            boolean r13 = r11.f4313f
            if (r13 != 0) goto L_0x0090
            if (r12 == 0) goto L_0x008f
            goto L_0x0090
        L_0x008f:
            r2 = 0
        L_0x0090:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.a.D(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    boolean H(V v7) {
        return false;
    }

    final boolean J(CoordinatorLayout coordinatorLayout, V v7, int i8, int i9, float f8) {
        Runnable runnable = this.f4311d;
        if (runnable != null) {
            v7.removeCallbacks(runnable);
            this.f4311d = null;
        }
        if (this.f4312e == null) {
            this.f4312e = new OverScroller(v7.getContext());
        }
        this.f4312e.fling(0, E(), 0, Math.round(f8), 0, 0, i8, i9);
        if (this.f4312e.computeScrollOffset()) {
            RunnableC0064a aVar = new RunnableC0064a(coordinatorLayout, v7);
            this.f4311d = aVar;
            a0.k0(v7, aVar);
            return true;
        }
        N(coordinatorLayout, v7);
        return false;
    }

    int K(V v7) {
        return -v7.getHeight();
    }

    int L(V v7) {
        return v7.getHeight();
    }

    int M() {
        return E();
    }

    void N(CoordinatorLayout coordinatorLayout, V v7) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public final int O(CoordinatorLayout coordinatorLayout, V v7, int i8, int i9, int i10) {
        return Q(coordinatorLayout, v7, M() - i8, i9, i10);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int P(CoordinatorLayout coordinatorLayout, V v7, int i8) {
        return Q(coordinatorLayout, v7, i8, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int Q(CoordinatorLayout coordinatorLayout, V v7, int i8, int i9, int i10) {
        int b8;
        int E = E();
        if (i9 == 0 || E < i9 || E > i10 || E == (b8 = a0.a.b(i8, i9, i10))) {
            return 0;
        }
        G(b8);
        return E - b8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f4316i < 0) {
            this.f4316i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f4313f) {
            int i8 = this.f4314g;
            if (i8 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i8)) == -1) {
                return false;
            }
            int y7 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y7 - this.f4315h) > this.f4316i) {
                this.f4315h = y7;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f4314g = -1;
            int x7 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            boolean z7 = H(v7) && coordinatorLayout.B(v7, x7, y8);
            this.f4313f = z7;
            if (z7) {
                this.f4315h = y8;
                this.f4314g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f4312e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f4312e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f4317j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}

package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import j.e;

/* loaded from: classes.dex */
public abstract class j0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final float f1017a;

    /* renamed from: c  reason: collision with root package name */
    private final int f1018c;

    /* renamed from: d  reason: collision with root package name */
    private final int f1019d;

    /* renamed from: e  reason: collision with root package name */
    final View f1020e;

    /* renamed from: g  reason: collision with root package name */
    private Runnable f1021g;

    /* renamed from: h  reason: collision with root package name */
    private Runnable f1022h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1023j;

    /* renamed from: l  reason: collision with root package name */
    private int f1024l;

    /* renamed from: m  reason: collision with root package name */
    private final int[] f1025m = new int[2];

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = j0.this.f1020e.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.this.e();
        }
    }

    public j0(View view) {
        this.f1020e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1017a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1018c = tapTimeout;
        this.f1019d = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1022h;
        if (runnable != null) {
            this.f1020e.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1021g;
        if (runnable2 != null) {
            this.f1020e.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        h0 h0Var;
        View view = this.f1020e;
        e b8 = b();
        if (b8 == null || !b8.b() || (h0Var = (h0) b8.l()) == null || !h0Var.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, obtainNoHistory);
        j(h0Var, obtainNoHistory);
        boolean e8 = h0Var.e(obtainNoHistory, this.f1024l);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return e8 && (actionMasked != 1 && actionMasked != 3);
    }

    /* WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        if (r1 != 3) goto L_0x006d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean g(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f1020e
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L_0x0041
            r3 = 1
            if (r1 == r3) goto L_0x003d
            r4 = 2
            if (r1 == r4) goto L_0x001a
            r6 = 3
            if (r1 == r6) goto L_0x003d
            goto L_0x006d
        L_0x001a:
            int r1 = r5.f1024l
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L_0x006d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f1017a
            boolean r6 = h(r0, r4, r6, r1)
            if (r6 != 0) goto L_0x006d
            r5.a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L_0x003d:
            r5.a()
            goto L_0x006d
        L_0x0041:
            int r6 = r6.getPointerId(r2)
            r5.f1024l = r6
            java.lang.Runnable r6 = r5.f1021g
            if (r6 != 0) goto L_0x0052
            androidx.appcompat.widget.j0$a r6 = new androidx.appcompat.widget.j0$a
            r6.<init>()
            r5.f1021g = r6
        L_0x0052:
            java.lang.Runnable r6 = r5.f1021g
            int r1 = r5.f1018c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f1022h
            if (r6 != 0) goto L_0x0065
            androidx.appcompat.widget.j0$b r6 = new androidx.appcompat.widget.j0$b
            r6.<init>()
            r5.f1022h = r6
        L_0x0065:
            java.lang.Runnable r6 = r5.f1022h
            int r1 = r5.f1019d
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L_0x006d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.j0.g(android.view.MotionEvent):boolean");
    }

    private static boolean h(View view, float f8, float f9, float f10) {
        float f11 = -f10;
        return f8 >= f11 && f9 >= f11 && f8 < ((float) (view.getRight() - view.getLeft())) + f10 && f9 < ((float) (view.getBottom() - view.getTop())) + f10;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1025m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1025m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract e b();

    protected abstract boolean c();

    protected boolean d() {
        e b8 = b();
        if (b8 == null || !b8.b()) {
            return true;
        }
        b8.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f1020e;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1023j = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z7;
        boolean z8 = this.f1023j;
        if (z8) {
            z7 = f(motionEvent) || !d();
        } else {
            z7 = g(motionEvent) && c();
            if (z7) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1020e.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1023j = z7;
        return z7 || z8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1023j = false;
        this.f1024l = -1;
        Runnable runnable = this.f1021g;
        if (runnable != null) {
            this.f1020e.removeCallbacks(runnable);
        }
    }
}

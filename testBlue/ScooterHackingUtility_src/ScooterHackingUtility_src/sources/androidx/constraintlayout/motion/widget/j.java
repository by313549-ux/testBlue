package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class j extends ConstraintLayout implements q {
    public static boolean N1;
    protected boolean A1;
    float B1;
    private p.c C1;
    private boolean D1;
    private c E1;
    private Runnable F1;
    private int[] G1;
    int H1;
    private int I1;
    private boolean J1;
    e K1;
    private boolean L1;
    ArrayList<Integer> M1;
    l R0;
    Interpolator S0;
    Interpolator T0;
    float U0;
    private int V0;
    int W0;
    private int X0;
    private boolean Y0;
    HashMap<View, g> Z0;

    /* renamed from: a1  reason: collision with root package name */
    private long f1292a1;

    /* renamed from: b1  reason: collision with root package name */
    private float f1293b1;

    /* renamed from: c1  reason: collision with root package name */
    float f1294c1;

    /* renamed from: d1  reason: collision with root package name */
    float f1295d1;

    /* renamed from: e1  reason: collision with root package name */
    private long f1296e1;

    /* renamed from: f1  reason: collision with root package name */
    float f1297f1;

    /* renamed from: g1  reason: collision with root package name */
    private boolean f1298g1;

    /* renamed from: h1  reason: collision with root package name */
    boolean f1299h1;

    /* renamed from: i1  reason: collision with root package name */
    private d f1300i1;

    /* renamed from: j1  reason: collision with root package name */
    int f1301j1;

    /* renamed from: k1  reason: collision with root package name */
    private boolean f1302k1;

    /* renamed from: l1  reason: collision with root package name */
    private t.b f1303l1;

    /* renamed from: m1  reason: collision with root package name */
    private b f1304m1;

    /* renamed from: n1  reason: collision with root package name */
    boolean f1305n1;

    /* renamed from: o1  reason: collision with root package name */
    float f1306o1;

    /* renamed from: p1  reason: collision with root package name */
    float f1307p1;

    /* renamed from: q1  reason: collision with root package name */
    long f1308q1;

    /* renamed from: r1  reason: collision with root package name */
    float f1309r1;

    /* renamed from: s1  reason: collision with root package name */
    private boolean f1310s1;

    /* renamed from: t1  reason: collision with root package name */
    private ArrayList<h> f1311t1;

    /* renamed from: u1  reason: collision with root package name */
    private ArrayList<h> f1312u1;

    /* renamed from: v1  reason: collision with root package name */
    private ArrayList<h> f1313v1;

    /* renamed from: w1  reason: collision with root package name */
    private CopyOnWriteArrayList<d> f1314w1;

    /* renamed from: x1  reason: collision with root package name */
    private int f1315x1;

    /* renamed from: y1  reason: collision with root package name */
    private float f1316y1;

    /* renamed from: z1  reason: collision with root package name */
    boolean f1317z1;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.E1.a();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1319a;

        static {
            int[] iArr = new int[e.values().length];
            f1319a = iArr;
            try {
                iArr[e.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1319a[e.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1319a[e.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1319a[e.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        float f1320a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f1321b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        int f1322c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f1323d = -1;

        /* renamed from: e  reason: collision with root package name */
        final String f1324e = "motion.progress";

        /* renamed from: f  reason: collision with root package name */
        final String f1325f = "motion.velocity";

        /* renamed from: g  reason: collision with root package name */
        final String f1326g = "motion.StartState";

        /* renamed from: h  reason: collision with root package name */
        final String f1327h = "motion.EndState";

        c() {
        }

        void a() {
            int i8 = this.f1322c;
            if (!(i8 == -1 && this.f1323d == -1)) {
                if (i8 == -1) {
                    j.this.O(this.f1323d);
                } else {
                    int i9 = this.f1323d;
                    if (i9 == -1) {
                        j.this.L(i8, -1, -1);
                    } else {
                        j.this.M(i8, i9);
                    }
                }
                j.this.setState(e.SETUP);
            }
            if (!Float.isNaN(this.f1321b)) {
                j.this.K(this.f1320a, this.f1321b);
                this.f1320a = Float.NaN;
                this.f1321b = Float.NaN;
                this.f1322c = -1;
                this.f1323d = -1;
            } else if (!Float.isNaN(this.f1320a)) {
                j.this.setProgress(this.f1320a);
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f1320a);
            bundle.putFloat("motion.velocity", this.f1321b);
            bundle.putInt("motion.StartState", this.f1322c);
            bundle.putInt("motion.EndState", this.f1323d);
            return bundle;
        }

        public void c() {
            this.f1323d = j.this.X0;
            this.f1322c = j.this.V0;
            this.f1321b = j.this.getVelocity();
            this.f1320a = j.this.getProgress();
        }

        public void d(int i8) {
            this.f1323d = i8;
        }

        public void e(float f8) {
            this.f1320a = f8;
        }

        public void f(int i8) {
            this.f1322c = i8;
        }

        public void g(Bundle bundle) {
            this.f1320a = bundle.getFloat("motion.progress");
            this.f1321b = bundle.getFloat("motion.velocity");
            this.f1322c = bundle.getInt("motion.StartState");
            this.f1323d = bundle.getInt("motion.EndState");
        }

        public void h(float f8) {
            this.f1321b = f8;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(j jVar, int i8, int i9);

        void b(j jVar, int i8, int i9, float f8);

        void c(j jVar, int i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum e {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    private void G() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.f1300i1 != null || ((copyOnWriteArrayList = this.f1314w1) != null && !copyOnWriteArrayList.isEmpty())) && this.f1316y1 != this.f1294c1) {
            if (this.f1315x1 != -1) {
                d dVar = this.f1300i1;
                if (dVar != null) {
                    dVar.a(this, this.V0, this.X0);
                }
                CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f1314w1;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<d> it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().a(this, this.V0, this.X0);
                    }
                }
                this.f1317z1 = true;
            }
            this.f1315x1 = -1;
            float f8 = this.f1294c1;
            this.f1316y1 = f8;
            d dVar2 = this.f1300i1;
            if (dVar2 != null) {
                dVar2.b(this, this.V0, this.X0, f8);
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList3 = this.f1314w1;
            if (copyOnWriteArrayList3 != null) {
                Iterator<d> it2 = copyOnWriteArrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().b(this, this.V0, this.X0, this.f1294c1);
                }
            }
            this.f1317z1 = true;
        }
    }

    private void J() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if (this.f1300i1 != null || ((copyOnWriteArrayList = this.f1314w1) != null && !copyOnWriteArrayList.isEmpty())) {
            this.f1317z1 = false;
            Iterator<Integer> it = this.M1.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                d dVar = this.f1300i1;
                if (dVar != null) {
                    dVar.c(this, next.intValue());
                }
                CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f1314w1;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<d> it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().c(this, next.intValue());
                    }
                }
            }
            this.M1.clear();
        }
    }

    void E(float f8) {
    }

    /* WARN: Code restructure failed: missing block: B:152:0x021e, code lost:
        if (r1 != r2) goto L_0x0222;
     */
    /* WARN: Code restructure failed: missing block: B:153:0x0221, code lost:
        r6 = false;
     */
    /* WARN: Code restructure failed: missing block: B:154:0x0222, code lost:
        r23.W0 = r2;
     */
    /* WARN: Code restructure failed: missing block: B:158:0x022e, code lost:
        if (r1 != r2) goto L_0x0222;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void F(boolean r24) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.j.F(boolean):void");
    }

    protected void H() {
        int i8;
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.f1300i1 != null || ((copyOnWriteArrayList = this.f1314w1) != null && !copyOnWriteArrayList.isEmpty())) && this.f1315x1 == -1) {
            this.f1315x1 = this.W0;
            if (!this.M1.isEmpty()) {
                ArrayList<Integer> arrayList = this.M1;
                i8 = arrayList.get(arrayList.size() - 1).intValue();
            } else {
                i8 = -1;
            }
            int i9 = this.W0;
            if (!(i8 == i9 || i9 == -1)) {
                this.M1.add(Integer.valueOf(i9));
            }
        }
        J();
        Runnable runnable = this.F1;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.G1;
        if (iArr != null && this.H1 > 0) {
            O(iArr[0]);
            int[] iArr2 = this.G1;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.H1--;
        }
    }

    void I() {
    }

    /* WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
        if (r4 > 0) goto L_0x0031;
     */
    /* WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
        r0 = 0.0f;
     */
    /* WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
        E(r0);
     */
    /* WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r3 > 0.5f) goto L_0x0031;
     */
    /* WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K(float r3, float r4) {
        /*
            r2 = this;
            boolean r0 = r2.isAttachedToWindow()
            if (r0 != 0) goto L_0x001c
            androidx.constraintlayout.motion.widget.j$c r0 = r2.E1
            if (r0 != 0) goto L_0x0011
            androidx.constraintlayout.motion.widget.j$c r0 = new androidx.constraintlayout.motion.widget.j$c
            r0.<init>()
            r2.E1 = r0
        L_0x0011:
            androidx.constraintlayout.motion.widget.j$c r0 = r2.E1
            r0.e(r3)
            androidx.constraintlayout.motion.widget.j$c r3 = r2.E1
            r3.h(r4)
            return
        L_0x001c:
            r2.setProgress(r3)
            androidx.constraintlayout.motion.widget.j$e r0 = androidx.constraintlayout.motion.widget.j.e.MOVING
            r2.setState(r0)
            r2.U0 = r4
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0035
            if (r4 <= 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r0 = 0
        L_0x0031:
            r2.E(r0)
            goto L_0x0044
        L_0x0035:
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0044
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 == 0) goto L_0x0044
            r4 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0030
            goto L_0x0031
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.j.K(float, float):void");
    }

    public void L(int i8, int i9, int i10) {
        setState(e.SETUP);
        this.W0 = i8;
        this.V0 = -1;
        this.X0 = -1;
        androidx.constraintlayout.widget.c cVar = this.f1362p;
        if (cVar != null) {
            cVar.d(i8, i9, i10);
        }
    }

    public void M(int i8, int i9) {
        if (!isAttachedToWindow()) {
            if (this.E1 == null) {
                this.E1 = new c();
            }
            this.E1.f(i8);
            this.E1.d(i9);
        }
    }

    public void N() {
        E(1.0f);
        this.F1 = null;
    }

    public void O(int i8) {
        if (!isAttachedToWindow()) {
            if (this.E1 == null) {
                this.E1 = new c();
            }
            this.E1.d(i8);
            return;
        }
        P(i8, -1, -1);
    }

    public void P(int i8, int i9, int i10) {
        Q(i8, i9, i10, -1);
    }

    public void Q(int i8, int i9, int i10, int i11) {
        int i12 = this.W0;
        if (i12 != i8) {
            if (this.V0 == i8) {
                E(0.0f);
                if (i11 > 0) {
                    this.f1293b1 = i11 / 1000.0f;
                }
            } else if (this.X0 == i8) {
                E(1.0f);
                if (i11 > 0) {
                    this.f1293b1 = i11 / 1000.0f;
                }
            } else {
                this.X0 = i8;
                if (i12 != -1) {
                    M(i12, i8);
                    E(1.0f);
                    this.f1295d1 = 0.0f;
                    N();
                    if (i11 > 0) {
                        this.f1293b1 = i11 / 1000.0f;
                        return;
                    }
                    return;
                }
                this.f1302k1 = false;
                this.f1297f1 = 1.0f;
                this.f1294c1 = 0.0f;
                this.f1295d1 = 0.0f;
                this.f1296e1 = getNanoTime();
                this.f1292a1 = getNanoTime();
                this.f1298g1 = false;
                this.S0 = null;
                if (i11 == -1) {
                    throw null;
                }
                this.V0 = -1;
                throw null;
            }
        }
    }

    @Override // androidx.core.view.p
    public void d(View view, View view2, int i8, int i9) {
        this.f1308q1 = getNanoTime();
        this.f1309r1 = 0.0f;
        this.f1306o1 = 0.0f;
        this.f1307p1 = 0.0f;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ArrayList<h> arrayList = this.f1313v1;
        if (arrayList != null) {
            Iterator<h> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().w(canvas);
            }
        }
        F(false);
        super.dispatchDraw(canvas);
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.W0;
    }

    public ArrayList<l.a> getDefinedTransitions() {
        return null;
    }

    public b getDesignTool() {
        if (this.f1304m1 == null) {
            this.f1304m1 = new b(this);
        }
        return this.f1304m1;
    }

    public int getEndState() {
        return this.X0;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f1295d1;
    }

    public l getScene() {
        return this.R0;
    }

    public int getStartState() {
        return this.V0;
    }

    public float getTargetPosition() {
        return this.f1297f1;
    }

    public Bundle getTransitionState() {
        if (this.E1 == null) {
            this.E1 = new c();
        }
        this.E1.c();
        return this.E1.b();
    }

    public long getTransitionTimeMs() {
        return this.f1293b1 * 1000.0f;
    }

    public float getVelocity() {
        return this.U0;
    }

    @Override // androidx.core.view.p
    public void i(View view, int i8) {
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return Build.VERSION.SDK_INT >= 19 ? super.isAttachedToWindow() : getWindowToken() != null;
    }

    @Override // androidx.core.view.p
    public void j(View view, int i8, int i9, int[] iArr, int i10) {
    }

    @Override // androidx.core.view.q
    public void m(View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (!(!this.f1305n1 && i8 == 0 && i9 == 0)) {
            iArr[0] = iArr[0] + i10;
            iArr[1] = iArr[1] + i11;
        }
        this.f1305n1 = false;
    }

    @Override // androidx.core.view.p
    public void n(View view, int i8, int i9, int i10, int i11, int i12) {
    }

    @Override // androidx.core.view.p
    public boolean o(View view, View view2, int i8, int i9) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Display display;
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 17 && (display = getDisplay()) != null) {
            this.I1 = display.getRotation();
        }
        I();
        c cVar = this.E1;
        if (cVar == null) {
            return;
        }
        if (this.J1) {
            post(new a());
        } else {
            cVar.a();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        this.D1 = true;
        try {
            super.onLayout(z7, i8, i9, i10, i11);
        } finally {
            this.D1 = false;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedFling(View view, float f8, float f9, boolean z7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedPreFling(View view, float f8, float f9) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof h) {
            h hVar = (h) view;
            if (this.f1314w1 == null) {
                this.f1314w1 = new CopyOnWriteArrayList<>();
            }
            this.f1314w1.add(hVar);
            if (hVar.v()) {
                if (this.f1311t1 == null) {
                    this.f1311t1 = new ArrayList<>();
                }
                this.f1311t1.add(hVar);
            }
            if (hVar.u()) {
                if (this.f1312u1 == null) {
                    this.f1312u1 = new ArrayList<>();
                }
                this.f1312u1.add(hVar);
            }
            if (hVar.t()) {
                if (this.f1313v1 == null) {
                    this.f1313v1 = new ArrayList<>();
                }
                this.f1313v1.add(hVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<h> arrayList = this.f1311t1;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<h> arrayList2 = this.f1312u1;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.A1) {
            int i8 = this.W0;
        }
        super.requestLayout();
    }

    public void setDebugMode(int i8) {
        this.f1301j1 = i8;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z7) {
        this.J1 = z7;
    }

    public void setInteractionEnabled(boolean z7) {
        this.Y0 = z7;
    }

    public void setInterpolatedProgress(float f8) {
        setProgress(f8);
    }

    public void setOnHide(float f8) {
        ArrayList<h> arrayList = this.f1312u1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f1312u1.get(i8).setProgress(f8);
            }
        }
    }

    public void setOnShow(float f8) {
        ArrayList<h> arrayList = this.f1311t1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f1311t1.get(i8).setProgress(f8);
            }
        }
    }

    public void setProgress(float f8) {
        e eVar;
        int i8 = (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1));
        if (i8 < 0 || f8 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.E1 == null) {
                this.E1 = new c();
            }
            this.E1.e(f8);
            return;
        }
        if (i8 <= 0) {
            if (this.f1295d1 == 1.0f && this.W0 == this.X0) {
                setState(e.MOVING);
            }
            this.W0 = this.V0;
            if (this.f1295d1 != 0.0f) {
                return;
            }
        } else if (f8 >= 1.0f) {
            if (this.f1295d1 == 0.0f && this.W0 == this.V0) {
                setState(e.MOVING);
            }
            this.W0 = this.X0;
            if (this.f1295d1 != 1.0f) {
                return;
            }
        } else {
            this.W0 = -1;
            eVar = e.MOVING;
            setState(eVar);
        }
        eVar = e.FINISHED;
        setState(eVar);
    }

    public void setScene(l lVar) {
        r();
        throw null;
    }

    void setStartState(int i8) {
        if (!isAttachedToWindow()) {
            if (this.E1 == null) {
                this.E1 = new c();
            }
            this.E1.f(i8);
            this.E1.d(i8);
            return;
        }
        this.W0 = i8;
    }

    void setState(e eVar) {
        e eVar2 = e.FINISHED;
        if (eVar != eVar2 || this.W0 != -1) {
            e eVar3 = this.K1;
            this.K1 = eVar;
            e eVar4 = e.MOVING;
            if (eVar3 == eVar4 && eVar == eVar4) {
                G();
            }
            int i8 = b.f1319a[eVar3.ordinal()];
            if (i8 == 1 || i8 == 2) {
                if (eVar == eVar4) {
                    G();
                }
                if (eVar != eVar2) {
                    return;
                }
            } else if (!(i8 == 3 && eVar == eVar2)) {
                return;
            }
            H();
        }
    }

    public void setTransition(int i8) {
    }

    protected void setTransition(l.a aVar) {
        throw null;
    }

    public void setTransitionDuration(int i8) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(d dVar) {
        this.f1300i1 = dVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.E1 == null) {
            this.E1 = new c();
        }
        this.E1.g(bundle);
        if (isAttachedToWindow()) {
            this.E1.a();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void t(int i8) {
        this.f1362p = null;
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return a.a(context, this.V0) + "->" + a.a(context, this.X0) + " (pos:" + this.f1295d1 + " Dpos/Dt:" + this.U0;
    }
}

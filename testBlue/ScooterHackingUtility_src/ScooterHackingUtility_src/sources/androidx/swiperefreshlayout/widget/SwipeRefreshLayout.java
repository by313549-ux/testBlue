package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.core.view.a0;
import androidx.core.view.n;
import androidx.core.view.o;
import androidx.core.view.r;
import androidx.core.view.s;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements r, n {

    /* renamed from: h1  reason: collision with root package name */
    private static final String f3253h1 = SwipeRefreshLayout.class.getSimpleName();

    /* renamed from: i1  reason: collision with root package name */
    private static final int[] f3254i1 = {16842766};
    private boolean H;
    boolean K0;
    private boolean L0;
    a N0;
    protected int P0;
    float Q0;
    protected int R0;
    int S0;
    int T0;
    b U0;
    private Animation V0;
    private Animation W0;
    private Animation X0;
    private Animation Y0;
    private Animation Z0;

    /* renamed from: a  reason: collision with root package name */
    private View f3255a;

    /* renamed from: a1  reason: collision with root package name */
    boolean f3256a1;

    /* renamed from: b1  reason: collision with root package name */
    private int f3257b1;

    /* renamed from: c  reason: collision with root package name */
    j f3258c;

    /* renamed from: c1  reason: collision with root package name */
    boolean f3259c1;

    /* renamed from: d1  reason: collision with root package name */
    private i f3261d1;

    /* renamed from: e  reason: collision with root package name */
    private int f3262e;

    /* renamed from: g  reason: collision with root package name */
    private float f3265g;

    /* renamed from: h  reason: collision with root package name */
    private float f3267h;

    /* renamed from: p  reason: collision with root package name */
    private boolean f3272p;

    /* renamed from: x  reason: collision with root package name */
    int f3274x;

    /* renamed from: y  reason: collision with root package name */
    private float f3275y;

    /* renamed from: z  reason: collision with root package name */
    private float f3276z;

    /* renamed from: d  reason: collision with root package name */
    boolean f3260d = false;

    /* renamed from: m  reason: collision with root package name */
    private final int[] f3270m = new int[2];

    /* renamed from: n  reason: collision with root package name */
    private final int[] f3271n = new int[2];
    private int Q = -1;
    private int O0 = -1;

    /* renamed from: e1  reason: collision with root package name */
    private Animation.AnimationListener f3263e1 = new a();

    /* renamed from: f1  reason: collision with root package name */
    private final Animation f3264f1 = new f();

    /* renamed from: g1  reason: collision with root package name */
    private final Animation f3266g1 = new g();

    /* renamed from: q  reason: collision with root package name */
    private int f3273q = getResources().getInteger(17694721);
    private final DecelerateInterpolator M0 = new DecelerateInterpolator(2.0f);

    /* renamed from: j  reason: collision with root package name */
    private final s f3268j = new s(this);

    /* renamed from: l  reason: collision with root package name */
    private final o f3269l = new o(this);

    /* loaded from: classes.dex */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f3260d) {
                swipeRefreshLayout.U0.setAlpha(255);
                SwipeRefreshLayout.this.U0.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.f3256a1 && (jVar = swipeRefreshLayout2.f3258c) != null) {
                    jVar.a();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.f3274x = swipeRefreshLayout3.N0.getTop();
                return;
            }
            swipeRefreshLayout.q();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f8, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f8, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends Animation {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f3280a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f3281c;

        d(int i8, int i9) {
            this.f3280a = i8;
            this.f3281c = i9;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f8, Transformation transformation) {
            b bVar = SwipeRefreshLayout.this.U0;
            int i8 = this.f3280a;
            bVar.setAlpha((int) (i8 + ((this.f3281c - i8) * f8)));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.K0) {
                swipeRefreshLayout.w(null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes.dex */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f8, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.f3259c1 ? swipeRefreshLayout.S0 - Math.abs(swipeRefreshLayout.R0) : swipeRefreshLayout.S0;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i8 = swipeRefreshLayout2.P0;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i8 + ((int) ((abs - i8) * f8))) - swipeRefreshLayout2.N0.getTop());
            SwipeRefreshLayout.this.U0.e(1.0f - f8);
        }
    }

    /* loaded from: classes.dex */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f8, Transformation transformation) {
            SwipeRefreshLayout.this.l(f8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f8, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f9 = swipeRefreshLayout.Q0;
            swipeRefreshLayout.setAnimationProgress(f9 + ((-f9) * f8));
            SwipeRefreshLayout.this.l(f8);
        }
    }

    /* loaded from: classes.dex */
    public interface i {
        boolean a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* loaded from: classes.dex */
    public interface j {
        void a();
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3265g = -1.0f;
        this.f3262e = ViewConfiguration.get(context).getScaledTouchSlop();
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f3257b1 = (int) (displayMetrics.density * 40.0f);
        e();
        setChildrenDrawingOrderEnabled(true);
        int i8 = (int) (displayMetrics.density * 64.0f);
        this.S0 = i8;
        this.f3265g = i8;
        setNestedScrollingEnabled(true);
        int i9 = -this.f3257b1;
        this.f3274x = i9;
        this.R0 = i9;
        l(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3254i1);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void a(int i8, Animation.AnimationListener animationListener) {
        this.P0 = i8;
        this.f3264f1.reset();
        this.f3264f1.setDuration(200L);
        this.f3264f1.setInterpolator(this.M0);
        if (animationListener != null) {
            this.N0.b(animationListener);
        }
        this.N0.clearAnimation();
        this.N0.startAnimation(this.f3264f1);
    }

    private void b(int i8, Animation.AnimationListener animationListener) {
        if (this.K0) {
            x(i8, animationListener);
            return;
        }
        this.P0 = i8;
        this.f3266g1.reset();
        this.f3266g1.setDuration(200L);
        this.f3266g1.setInterpolator(this.M0);
        if (animationListener != null) {
            this.N0.b(animationListener);
        }
        this.N0.clearAnimation();
        this.N0.startAnimation(this.f3266g1);
    }

    private void e() {
        this.N0 = new a(getContext(), -328966);
        b bVar = new b(getContext());
        this.U0 = bVar;
        bVar.l(1);
        this.N0.setImageDrawable(this.U0);
        this.N0.setVisibility(8);
        addView(this.N0);
    }

    private void f() {
        if (this.f3255a == null) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                View childAt = getChildAt(i8);
                if (!childAt.equals(this.N0)) {
                    this.f3255a = childAt;
                    return;
                }
            }
        }
    }

    private void g(float f8) {
        if (f8 > this.f3265g) {
            r(true, true);
            return;
        }
        this.f3260d = false;
        this.U0.j(0.0f, 0.0f);
        e eVar = null;
        if (!this.K0) {
            eVar = new e();
        }
        b(this.f3274x, eVar);
        this.U0.d(false);
    }

    private boolean h(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    private void k(float f8) {
        this.U0.d(true);
        float min = Math.min(1.0f, Math.abs(f8 / this.f3265g));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f8) - this.f3265g;
        int i8 = this.T0;
        if (i8 <= 0) {
            i8 = this.f3259c1 ? this.S0 - this.R0 : this.S0;
        }
        float f9 = i8;
        double max2 = Math.max(0.0f, Math.min(abs, f9 * 2.0f) / f9) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i9 = this.R0 + ((int) ((f9 * min) + (f9 * pow * 2.0f)));
        if (this.N0.getVisibility() != 0) {
            this.N0.setVisibility(0);
        }
        if (!this.K0) {
            this.N0.setScaleX(1.0f);
            this.N0.setScaleY(1.0f);
        }
        if (this.K0) {
            setAnimationProgress(Math.min(1.0f, f8 / this.f3265g));
        }
        if (f8 < this.f3265g) {
            if (this.U0.getAlpha() > 76 && !h(this.X0)) {
                v();
            }
        } else if (this.U0.getAlpha() < 255 && !h(this.Y0)) {
            u();
        }
        this.U0.j(0.0f, Math.min(0.8f, max * 0.8f));
        this.U0.e(Math.min(1.0f, max));
        this.U0.g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i9 - this.f3274x);
    }

    private void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Q) {
            this.Q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void r(boolean z7, boolean z8) {
        if (this.f3260d != z7) {
            this.f3256a1 = z8;
            f();
            this.f3260d = z7;
            if (z7) {
                a(this.f3274x, this.f3263e1);
            } else {
                w(this.f3263e1);
            }
        }
    }

    private Animation s(int i8, int i9) {
        d dVar = new d(i8, i9);
        dVar.setDuration(300L);
        this.N0.b(null);
        this.N0.clearAnimation();
        this.N0.startAnimation(dVar);
        return dVar;
    }

    private void setColorViewAlpha(int i8) {
        this.N0.getBackground().setAlpha(i8);
        this.U0.setAlpha(i8);
    }

    private void t(float f8) {
        float f9 = this.f3276z;
        int i8 = this.f3262e;
        if (f8 - f9 > i8 && !this.H) {
            this.f3275y = f9 + i8;
            this.H = true;
            this.U0.setAlpha(76);
        }
    }

    private void u() {
        this.Y0 = s(this.U0.getAlpha(), 255);
    }

    private void v() {
        this.X0 = s(this.U0.getAlpha(), 76);
    }

    private void x(int i8, Animation.AnimationListener animationListener) {
        this.P0 = i8;
        this.Q0 = this.N0.getScaleX();
        h hVar = new h();
        this.Z0 = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.N0.b(animationListener);
        }
        this.N0.clearAnimation();
        this.N0.startAnimation(this.Z0);
    }

    private void y(Animation.AnimationListener animationListener) {
        this.N0.setVisibility(0);
        this.U0.setAlpha(255);
        b bVar = new b();
        this.V0 = bVar;
        bVar.setDuration(this.f3273q);
        if (animationListener != null) {
            this.N0.b(animationListener);
        }
        this.N0.clearAnimation();
        this.N0.startAnimation(this.V0);
    }

    public boolean c() {
        i iVar = this.f3261d1;
        if (iVar != null) {
            return iVar.a(this, this.f3255a);
        }
        View view = this.f3255a;
        return view instanceof ListView ? androidx.core.widget.h.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f8, float f9, boolean z7) {
        return this.f3269l.a(f8, f9, z7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f8, float f9) {
        return this.f3269l.b(f8, f9);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i8, int i9, int[] iArr, int[] iArr2) {
        return this.f3269l.c(i8, i9, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i8, int i9, int i10, int i11, int[] iArr) {
        return this.f3269l.f(i8, i9, i10, i11, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i8, int i9) {
        int i10 = this.O0;
        return i10 < 0 ? i9 : i9 == i8 + (-1) ? i10 : i9 >= i10 ? i9 + 1 : i9;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3268j.a();
    }

    public int getProgressCircleDiameter() {
        return this.f3257b1;
    }

    public int getProgressViewEndOffset() {
        return this.S0;
    }

    public int getProgressViewStartOffset() {
        return this.R0;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f3269l.j();
    }

    @Override // android.view.View, androidx.core.view.n
    public boolean isNestedScrollingEnabled() {
        return this.f3269l.l();
    }

    void l(float f8) {
        int i8 = this.P0;
        setTargetOffsetTopAndBottom((i8 + ((int) ((this.R0 - i8) * f8))) - this.N0.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.L0 && actionMasked == 0) {
            this.L0 = false;
        }
        if (!isEnabled() || this.L0 || c() || this.f3260d || this.f3272p) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i8 = this.Q;
                    if (i8 == -1) {
                        Log.e(f3253h1, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i8);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    t(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        p(motionEvent);
                    }
                }
            }
            this.H = false;
            this.Q = -1;
        } else {
            setTargetOffsetTopAndBottom(this.R0 - this.N0.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.Q = pointerId;
            this.H = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f3276z = motionEvent.getY(findPointerIndex2);
        }
        return this.H;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f3255a == null) {
                f();
            }
            View view = this.f3255a;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.N0.getMeasuredWidth();
                int measuredHeight2 = this.N0.getMeasuredHeight();
                int i12 = measuredWidth / 2;
                int i13 = measuredWidth2 / 2;
                int i14 = this.f3274x;
                this.N0.layout(i12 - i13, i14, i12 + i13, measuredHeight2 + i14);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f3255a == null) {
            f();
        }
        View view = this.f3255a;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.N0.measure(View.MeasureSpec.makeMeasureSpec(this.f3257b1, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3257b1, 1073741824));
            this.O0 = -1;
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                if (getChildAt(i10) == this.N0) {
                    this.O0 = i10;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedFling(View view, float f8, float f9, boolean z7) {
        return dispatchNestedFling(f8, f9, z7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedPreFling(View view, float f8, float f9) {
        return dispatchNestedPreFling(f8, f9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
        if (i9 > 0) {
            float f8 = this.f3267h;
            if (f8 > 0.0f) {
                float f9 = i9;
                if (f9 > f8) {
                    iArr[1] = i9 - ((int) f8);
                    this.f3267h = 0.0f;
                } else {
                    this.f3267h = f8 - f9;
                    iArr[1] = i9;
                }
                k(this.f3267h);
            }
        }
        if (this.f3259c1 && i9 > 0 && this.f3267h == 0.0f && Math.abs(i9 - iArr[1]) > 0) {
            this.N0.setVisibility(8);
        }
        int[] iArr2 = this.f3270m;
        if (dispatchNestedPreScroll(i8 - iArr[0], i9 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        dispatchNestedScroll(i8, i9, i10, i11, this.f3271n);
        int i12 = i11 + this.f3271n[1];
        if (i12 < 0 && !c()) {
            float abs = this.f3267h + Math.abs(i12);
            this.f3267h = abs;
            k(abs);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedScrollAccepted(View view, View view2, int i8) {
        this.f3268j.b(view, view2, i8);
        startNestedScroll(i8 & 2);
        this.f3267h = 0.0f;
        this.f3272p = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onStartNestedScroll(View view, View view2, int i8) {
        return isEnabled() && !this.L0 && !this.f3260d && (i8 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onStopNestedScroll(View view) {
        this.f3268j.d(view);
        this.f3272p = false;
        float f8 = this.f3267h;
        if (f8 > 0.0f) {
            g(f8);
            this.f3267h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.L0 && actionMasked == 0) {
            this.L0 = false;
        }
        if (!isEnabled() || this.L0 || c() || this.f3260d || this.f3272p) {
            return false;
        }
        if (actionMasked == 0) {
            this.Q = motionEvent.getPointerId(0);
            this.H = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.Q);
            if (findPointerIndex < 0) {
                Log.e(f3253h1, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.H) {
                this.H = false;
                g((motionEvent.getY(findPointerIndex) - this.f3275y) * 0.5f);
            }
            this.Q = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.Q);
            if (findPointerIndex2 < 0) {
                Log.e(f3253h1, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y7 = motionEvent.getY(findPointerIndex2);
            t(y7);
            if (this.H) {
                float f8 = (y7 - this.f3275y) * 0.5f;
                if (f8 <= 0.0f) {
                    return false;
                }
                k(f8);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f3253h1, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.Q = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                p(motionEvent);
            }
        }
        return true;
    }

    void q() {
        this.N0.clearAnimation();
        this.U0.stop();
        this.N0.setVisibility(8);
        setColorViewAlpha(255);
        if (this.K0) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.R0 - this.f3274x);
        }
        this.f3274x = this.N0.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z7) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f3255a instanceof AbsListView)) {
            View view = this.f3255a;
            if (view == null || a0.X(view)) {
                super.requestDisallowInterceptTouchEvent(z7);
            }
        }
    }

    void setAnimationProgress(float f8) {
        this.N0.setScaleX(f8);
        this.N0.setScaleY(f8);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        f();
        this.U0.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i8 = 0; i8 < iArr.length; i8++) {
            iArr2[i8] = androidx.core.content.a.b(context, iArr[i8]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i8) {
        this.f3265g = i8;
    }

    @Override // android.view.View
    public void setEnabled(boolean z7) {
        super.setEnabled(z7);
        if (!z7) {
            q();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z7) {
        this.f3269l.m(z7);
    }

    public void setOnChildScrollUpCallback(i iVar) {
        this.f3261d1 = iVar;
    }

    public void setOnRefreshListener(j jVar) {
        this.f3258c = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i8) {
        setProgressBackgroundColorSchemeResource(i8);
    }

    public void setProgressBackgroundColorSchemeColor(int i8) {
        this.N0.setBackgroundColor(i8);
    }

    public void setProgressBackgroundColorSchemeResource(int i8) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.b(getContext(), i8));
    }

    public void setRefreshing(boolean z7) {
        if (!z7 || this.f3260d == z7) {
            r(z7, false);
            return;
        }
        this.f3260d = z7;
        setTargetOffsetTopAndBottom((!this.f3259c1 ? this.S0 + this.R0 : this.S0) - this.f3274x);
        this.f3256a1 = false;
        y(this.f3263e1);
    }

    public void setSize(int i8) {
        if (i8 == 0 || i8 == 1) {
            this.f3257b1 = (int) (getResources().getDisplayMetrics().density * (i8 == 0 ? 56.0f : 40.0f));
            this.N0.setImageDrawable(null);
            this.U0.l(i8);
            this.N0.setImageDrawable(this.U0);
        }
    }

    public void setSlingshotDistance(int i8) {
        this.T0 = i8;
    }

    void setTargetOffsetTopAndBottom(int i8) {
        this.N0.bringToFront();
        a0.d0(this.N0, i8);
        this.f3274x = this.N0.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i8) {
        return this.f3269l.o(i8);
    }

    @Override // android.view.View, androidx.core.view.n
    public void stopNestedScroll() {
        this.f3269l.q();
    }

    void w(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.W0 = cVar;
        cVar.setDuration(150L);
        this.N0.b(animationListener);
        this.N0.clearAnimation();
        this.N0.startAnimation(this.W0);
    }
}

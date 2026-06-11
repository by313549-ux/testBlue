package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.a0;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class b extends ViewGroup {

    /* renamed from: s1  reason: collision with root package name */
    static final int[] f3437s1 = {16842931};

    /* renamed from: t1  reason: collision with root package name */
    private static final Comparator<d> f3438t1 = new a();

    /* renamed from: u1  reason: collision with root package name */
    private static final Interpolator f3439u1 = new animation.InterpolatorC0050b();

    /* renamed from: v1  reason: collision with root package name */
    private static final j f3440v1 = new j();
    private float H;
    private int K0;
    private int L0;
    private boolean M0;
    private boolean N0;
    private boolean O0;
    private int P0;
    private float Q;
    private boolean Q0;
    private boolean R0;
    private int S0;
    private int T0;
    private int U0;
    private float V0;
    private float W0;
    private float X0;
    private float Y0;
    private int Z0;

    /* renamed from: a  reason: collision with root package name */
    private int f3441a;

    /* renamed from: a1  reason: collision with root package name */
    private VelocityTracker f3442a1;

    /* renamed from: b1  reason: collision with root package name */
    private int f3443b1;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<d> f3444c;

    /* renamed from: c1  reason: collision with root package name */
    private boolean f3445c1;

    /* renamed from: d  reason: collision with root package name */
    private final d f3446d;

    /* renamed from: d1  reason: collision with root package name */
    private EdgeEffect f3447d1;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f3448e;

    /* renamed from: e1  reason: collision with root package name */
    private EdgeEffect f3449e1;

    /* renamed from: f1  reason: collision with root package name */
    private boolean f3450f1;

    /* renamed from: g  reason: collision with root package name */
    a f3451g;

    /* renamed from: g1  reason: collision with root package name */
    private boolean f3452g1;

    /* renamed from: h  reason: collision with root package name */
    int f3453h;

    /* renamed from: h1  reason: collision with root package name */
    private int f3454h1;

    /* renamed from: i1  reason: collision with root package name */
    private List<g> f3455i1;

    /* renamed from: j  reason: collision with root package name */
    private int f3456j;

    /* renamed from: j1  reason: collision with root package name */
    private g f3457j1;

    /* renamed from: k1  reason: collision with root package name */
    private g f3458k1;

    /* renamed from: l  reason: collision with root package name */
    private Parcelable f3459l;

    /* renamed from: l1  reason: collision with root package name */
    private List<f> f3460l1;

    /* renamed from: m  reason: collision with root package name */
    private ClassLoader f3461m;

    /* renamed from: m1  reason: collision with root package name */
    private h f3462m1;

    /* renamed from: n  reason: collision with root package name */
    private Scroller f3463n;

    /* renamed from: n1  reason: collision with root package name */
    private int f3464n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f3465o1;

    /* renamed from: p  reason: collision with root package name */
    private boolean f3466p;

    /* renamed from: p1  reason: collision with root package name */
    private ArrayList<View> f3467p1;

    /* renamed from: q  reason: collision with root package name */
    private int f3468q;

    /* renamed from: q1  reason: collision with root package name */
    private final Runnable f3469q1;

    /* renamed from: r1  reason: collision with root package name */
    private int f3470r1;

    /* renamed from: x  reason: collision with root package name */
    private Drawable f3471x;

    /* renamed from: y  reason: collision with root package name */
    private int f3472y;

    /* renamed from: z  reason: collision with root package name */
    private int f3473z;

    /* loaded from: classes.dex */
    static class a implements Comparator<d> {
        a() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f3475b - dVar2.f3475b;
        }
    }

    /* renamed from: androidx.viewpager.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class animation.InterpolatorC0050b implements Interpolator {
        animation.InterpolatorC0050b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f8) {
            float f9 = f8 - 1.0f;
            return (f9 * f9 * f9 * f9 * f9) + 1.0f;
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface c {
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        Object f3474a;

        /* renamed from: b  reason: collision with root package name */
        int f3475b;

        /* renamed from: c  reason: collision with root package name */
        boolean f3476c;

        /* renamed from: d  reason: collision with root package name */
        float f3477d;

        /* renamed from: e  reason: collision with root package name */
        float f3478e;

        d() {
        }
    }

    /* loaded from: classes.dex */
    public static class e extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3479a;

        /* renamed from: b  reason: collision with root package name */
        public int f3480b;

        /* renamed from: c  reason: collision with root package name */
        float f3481c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        boolean f3482d;

        /* renamed from: e  reason: collision with root package name */
        int f3483e;

        /* renamed from: f  reason: collision with root package name */
        int f3484f;

        public e() {
            super(-1, -1);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f3437s1);
            this.f3480b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(b bVar, a aVar, a aVar2);
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(int i8, float f8, int i9);

        void b(int i8);

        void c(int i8);
    }

    /* loaded from: classes.dex */
    public interface h {
        void a(View view, float f8);
    }

    /* loaded from: classes.dex */
    public static class i extends j0.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        int f3485d;

        /* renamed from: e  reason: collision with root package name */
        Parcelable f3486e;

        /* renamed from: g  reason: collision with root package name */
        ClassLoader f3487g;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            /* renamed from: a */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            /* renamed from: b */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            /* renamed from: c */
            public i[] newArray(int i8) {
                return new i[i8];
            }
        }

        i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f3485d = parcel.readInt();
            this.f3486e = parcel.readParcelable(classLoader);
            this.f3487g = classLoader;
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f3485d + "}";
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f3485d);
            parcel.writeParcelable(this.f3486e, i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class j implements Comparator<View> {
        j() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            e eVar = (e) view.getLayoutParams();
            e eVar2 = (e) view2.getLayoutParams();
            boolean z7 = eVar.f3479a;
            return z7 != eVar2.f3479a ? z7 ? 1 : -1 : eVar.f3483e - eVar2.f3483e;
        }
    }

    private void A(int i8, int i9, int i10, int i11) {
        int min;
        if (i9 <= 0 || this.f3444c.isEmpty()) {
            d p8 = p(this.f3453h);
            min = (int) ((p8 != null ? Math.min(p8.f3478e, this.Q) : 0.0f) * ((i8 - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                e(false);
            } else {
                return;
            }
        } else if (!this.f3463n.isFinished()) {
            this.f3463n.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i9 - getPaddingLeft()) - getPaddingRight()) + i11)) * (((i8 - getPaddingLeft()) - getPaddingRight()) + i10));
        }
        scrollTo(min, getScrollY());
    }

    private void D(boolean z7) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z7);
        }
    }

    private boolean E() {
        this.Z0 = -1;
        k();
        this.f3447d1.onRelease();
        this.f3449e1.onRelease();
        return this.f3447d1.isFinished() || this.f3449e1.isFinished();
    }

    private void F(int i8, boolean z7, int i9, boolean z8) {
        d p8 = p(i8);
        int clientWidth = p8 != null ? (int) (getClientWidth() * Math.max(this.H, Math.min(p8.f3478e, this.Q))) : 0;
        if (z7) {
            J(clientWidth, 0, i9);
            if (z8) {
                g(i8);
                return;
            }
            return;
        }
        if (z8) {
            g(i8);
        }
        e(false);
        scrollTo(clientWidth, 0);
        w(clientWidth);
    }

    private void K() {
        if (this.f3465o1 != 0) {
            ArrayList<View> arrayList = this.f3467p1;
            if (arrayList == null) {
                this.f3467p1 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                this.f3467p1.add(getChildAt(i8));
            }
            Collections.sort(this.f3467p1, f3440v1);
        }
    }

    private void e(boolean z7) {
        boolean z8 = this.f3470r1 == 2;
        if (z8) {
            setScrollingCacheEnabled(false);
            if (!this.f3463n.isFinished()) {
                this.f3463n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f3463n.getCurrX();
                int currY = this.f3463n.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        w(currX);
                    }
                }
            }
        }
        this.O0 = false;
        for (int i8 = 0; i8 < this.f3444c.size(); i8++) {
            d dVar = this.f3444c.get(i8);
            if (dVar.f3476c) {
                dVar.f3476c = false;
                z8 = true;
            }
        }
        if (!z8) {
            return;
        }
        if (z7) {
            a0.k0(this, this.f3469q1);
        } else {
            this.f3469q1.run();
        }
    }

    private void f(int i8, float f8, int i9) {
        g gVar = this.f3457j1;
        if (gVar != null) {
            gVar.a(i8, f8, i9);
        }
        List<g> list = this.f3455i1;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                g gVar2 = this.f3455i1.get(i10);
                if (gVar2 != null) {
                    gVar2.a(i8, f8, i9);
                }
            }
        }
        g gVar3 = this.f3458k1;
        if (gVar3 != null) {
            gVar3.a(i8, f8, i9);
        }
    }

    private void g(int i8) {
        g gVar = this.f3457j1;
        if (gVar != null) {
            gVar.c(i8);
        }
        List<g> list = this.f3455i1;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                g gVar2 = this.f3455i1.get(i9);
                if (gVar2 != null) {
                    gVar2.c(i8);
                }
            }
        }
        g gVar3 = this.f3458k1;
        if (gVar3 != null) {
            gVar3.c(i8);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void h(int i8) {
        g gVar = this.f3457j1;
        if (gVar != null) {
            gVar.b(i8);
        }
        List<g> list = this.f3455i1;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                g gVar2 = this.f3455i1.get(i9);
                if (gVar2 != null) {
                    gVar2.b(i8);
                }
            }
        }
        g gVar3 = this.f3458k1;
        if (gVar3 != null) {
            gVar3.b(i8);
        }
    }

    private void j(boolean z7) {
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            getChildAt(i8).setLayerType(z7 ? this.f3464n1 : 0, null);
        }
    }

    private void k() {
        this.Q0 = false;
        this.R0 = false;
        VelocityTracker velocityTracker = this.f3442a1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3442a1 = null;
        }
    }

    private Rect m(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private d o() {
        int i8;
        int clientWidth = getClientWidth();
        float f8 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f9 = clientWidth > 0 ? this.f3468q / clientWidth : 0.0f;
        int i9 = -1;
        d dVar = null;
        float f10 = 0.0f;
        int i10 = 0;
        boolean z7 = true;
        while (i10 < this.f3444c.size()) {
            d dVar2 = this.f3444c.get(i10);
            if (z7 || dVar2.f3475b == (i8 = i9 + 1)) {
                f8 = dVar2.f3478e;
                float f11 = dVar2.f3477d + f8 + f9;
                if (!z7 && scrollX < f8) {
                    return dVar;
                }
                if (scrollX < f11 || i10 == this.f3444c.size() - 1) {
                    return dVar2;
                }
                i9 = dVar2.f3475b;
                f10 = dVar2.f3477d;
                i10++;
                dVar = dVar2;
                z7 = false;
            } else {
                d dVar3 = this.f3446d;
                dVar3.f3478e = f8 + f10 + f9;
                dVar3.f3475b = i8;
                throw null;
            }
        }
        return dVar;
    }

    private static boolean q(View view) {
        return view.getClass().getAnnotation(c.class) != null;
    }

    private boolean r(float f8, float f9) {
        return (f8 < ((float) this.T0) && f9 > 0.0f) || (f8 > ((float) (getWidth() - this.T0)) && f9 < 0.0f);
    }

    private void setScrollingCacheEnabled(boolean z7) {
        if (this.N0 != z7) {
            this.N0 = z7;
        }
    }

    private void t(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Z0) {
            int i8 = actionIndex == 0 ? 1 : 0;
            this.V0 = motionEvent.getX(i8);
            this.Z0 = motionEvent.getPointerId(i8);
            VelocityTracker velocityTracker = this.f3442a1;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean w(int i8) {
        if (this.f3444c.size() != 0) {
            d o8 = o();
            int clientWidth = getClientWidth();
            int i9 = this.f3468q;
            int i10 = clientWidth + i9;
            float f8 = clientWidth;
            int i11 = o8.f3475b;
            float f9 = ((i8 / f8) - o8.f3478e) / (o8.f3477d + (i9 / f8));
            this.f3452g1 = false;
            s(i11, f9, (int) (i10 * f9));
            if (this.f3452g1) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f3450f1) {
            return false;
        } else {
            this.f3452g1 = false;
            s(0, 0.0f, 0);
            if (this.f3452g1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    private boolean x(float f8) {
        this.V0 = f8;
        getScrollX();
        getClientWidth();
        ArrayList<d> arrayList = this.f3444c;
        int i8 = this.f3444c.get(0).f3475b;
        int i9 = arrayList.get(arrayList.size() - 1).f3475b;
        throw null;
    }

    public void B(f fVar) {
        List<f> list = this.f3460l1;
        if (list != null) {
            list.remove(fVar);
        }
    }

    public void C(g gVar) {
        List<g> list = this.f3455i1;
        if (list != null) {
            list.remove(gVar);
        }
    }

    public void G(int i8, boolean z7) {
        this.O0 = false;
        H(i8, z7, false);
    }

    void H(int i8, boolean z7, boolean z8) {
        I(i8, z7, z8, 0);
    }

    void I(int i8, boolean z7, boolean z8, int i9) {
        setScrollingCacheEnabled(false);
    }

    void J(int i8, int i9, int i10) {
        int i11;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f3463n;
        if (scroller != null && !scroller.isFinished()) {
            i11 = this.f3466p ? this.f3463n.getCurrX() : this.f3463n.getStartX();
            this.f3463n.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i11 = getScrollX();
        }
        int scrollY = getScrollY();
        int i12 = i8 - i11;
        int i13 = i9 - scrollY;
        if (i12 == 0 && i13 == 0) {
            e(false);
            y();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        float f8 = clientWidth / 2;
        float i14 = f8 + (i(Math.min(1.0f, (Math.abs(i12) * 1.0f) / clientWidth)) * f8);
        int abs = Math.abs(i10);
        if (abs > 0) {
            int min = Math.min(Math.round(Math.abs(i14 / abs) * 1000.0f) * 4, 600);
            this.f3466p = false;
            this.f3463n.startScroll(i11, scrollY, i12, i13, min);
            a0.j0(this);
            return;
        }
        throw null;
    }

    public void a(f fVar) {
        if (this.f3460l1 == null) {
            this.f3460l1 = new ArrayList();
        }
        this.f3460l1.add(fVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i8, int i9) {
        d n8;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() == 0 && (n8 = n(childAt)) != null && n8.f3475b == this.f3453h) {
                    childAt.addFocusables(arrayList, i8, i9);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i9 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        d n8;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 0 && (n8 = n(childAt)) != null && n8.f3475b == this.f3453h) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        e eVar = (e) layoutParams;
        boolean q8 = eVar.f3479a | q(view);
        eVar.f3479a = q8;
        if (!this.M0) {
            super.addView(view, i8, layoutParams);
        } else if (!q8) {
            eVar.f3482d = true;
            addViewInLayout(view, i8, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public void b(g gVar) {
        if (this.f3455i1 == null) {
            this.f3455i1 = new ArrayList();
        }
        this.f3455i1.add(gVar);
    }

    /* WARN: Removed duplicated region for block: B:42:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto L_0x000b
        L_0x0009:
            r0 = r3
            goto L_0x0069
        L_0x000b:
            if (r0 == 0) goto L_0x0069
            android.view.ViewParent r4 = r0.getParent()
        L_0x0011:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x001e
            if (r4 != r6) goto L_0x0019
            r4 = 1
            goto L_0x001f
        L_0x0019:
            android.view.ViewParent r4 = r4.getParent()
            goto L_0x0011
        L_0x001e:
            r4 = 0
        L_0x001f:
            if (r4 != 0) goto L_0x0069
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L_0x0035:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x004e
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x0035
        L_0x004e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
            goto L_0x0009
        L_0x0069:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto L_0x00b5
            if (r3 == r0) goto L_0x00b5
            if (r7 != r5) goto L_0x009a
            android.graphics.Rect r1 = r6.f3448e
            android.graphics.Rect r1 = r6.m(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f3448e
            android.graphics.Rect r2 = r6.m(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x0094
            if (r1 < r2) goto L_0x0094
            boolean r0 = r6.u()
            goto L_0x0098
        L_0x0094:
            boolean r0 = r3.requestFocus()
        L_0x0098:
            r2 = r0
            goto L_0x00c8
        L_0x009a:
            if (r7 != r4) goto L_0x00c8
            android.graphics.Rect r1 = r6.f3448e
            android.graphics.Rect r1 = r6.m(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f3448e
            android.graphics.Rect r2 = r6.m(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x0094
            if (r1 > r2) goto L_0x0094
            boolean r0 = r6.v()
            goto L_0x0098
        L_0x00b5:
            if (r7 == r5) goto L_0x00c4
            if (r7 != r1) goto L_0x00ba
            goto L_0x00c4
        L_0x00ba:
            if (r7 == r4) goto L_0x00bf
            r0 = 2
            if (r7 != r0) goto L_0x00c8
        L_0x00bf:
            boolean r2 = r6.v()
            goto L_0x00c8
        L_0x00c4:
            boolean r2 = r6.u()
        L_0x00c8:
            if (r2 == 0) goto L_0x00d1
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        L_0x00d1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.b.c(int):boolean");
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i8) {
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f3466p = true;
        if (this.f3463n.isFinished() || !this.f3463n.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f3463n.getCurrX();
        int currY = this.f3463n.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!w(currX)) {
                this.f3463n.abortAnimation();
                scrollTo(0, currY);
            }
        }
        a0.j0(this);
    }

    protected boolean d(View view, boolean z7, int i8, int i9, int i10) {
        int i11;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i12 = i9 + scrollX;
                if (i12 >= childAt.getLeft() && i12 < childAt.getRight() && (i11 = i10 + scrollY) >= childAt.getTop() && i11 < childAt.getBottom() && d(childAt, true, i8, i12 - childAt.getLeft(), i11 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z7 && view.canScrollHorizontally(-i8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || l(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        d n8;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 0 && (n8 = n(childAt)) != null && n8.f3475b == this.f3453h && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        boolean z7 = false;
        if (getOverScrollMode() != 0) {
            this.f3447d1.finish();
            this.f3449e1.finish();
        } else {
            if (!this.f3447d1.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.H * width);
                this.f3447d1.setSize(height, width);
                z7 = false | this.f3447d1.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f3449e1.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.Q + 1.0f)) * width2);
                this.f3449e1.setSize(height2, width2);
                z7 |= this.f3449e1.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z7) {
            a0.j0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3471x;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public a getAdapter() {
        return this.f3451g;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i8, int i9) {
        if (this.f3465o1 == 2) {
            i9 = (i8 - 1) - i9;
        }
        return ((e) this.f3467p1.get(i9).getLayoutParams()).f3484f;
    }

    public int getCurrentItem() {
        return this.f3453h;
    }

    public int getOffscreenPageLimit() {
        return this.P0;
    }

    public int getPageMargin() {
        return this.f3468q;
    }

    float i(float f8) {
        return (float) Math.sin((f8 - 0.5f) * 0.47123894f);
    }

    public boolean l(KeyEvent keyEvent) {
        int i8;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return c(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return c(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return v();
                } else {
                    i8 = 66;
                }
            } else if (keyEvent.hasModifiers(2)) {
                return u();
            } else {
                i8 = 17;
            }
            return c(i8);
        }
        return false;
    }

    d n(View view) {
        if (this.f3444c.size() <= 0) {
            return null;
        }
        Object obj = this.f3444c.get(0).f3474a;
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3450f1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f3469q1);
        Scroller scroller = this.f3463n;
        if (scroller != null && !scroller.isFinished()) {
            this.f3463n.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3468q > 0 && this.f3471x != null) {
            this.f3444c.size();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            E();
            return false;
        }
        if (action != 0) {
            if (this.Q0) {
                return true;
            }
            if (this.R0) {
                return false;
            }
        }
        if (action == 0) {
            float x7 = motionEvent.getX();
            this.X0 = x7;
            this.V0 = x7;
            float y7 = motionEvent.getY();
            this.Y0 = y7;
            this.W0 = y7;
            this.Z0 = motionEvent.getPointerId(0);
            this.R0 = false;
            this.f3466p = true;
            this.f3463n.computeScrollOffset();
            if (this.f3470r1 != 2 || Math.abs(this.f3463n.getFinalX() - this.f3463n.getCurrX()) <= this.f3443b1) {
                e(false);
                this.Q0 = false;
            } else {
                this.f3463n.abortAnimation();
                this.O0 = false;
                y();
                this.Q0 = true;
                D(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i8 = this.Z0;
            if (i8 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i8);
                float x8 = motionEvent.getX(findPointerIndex);
                float f8 = x8 - this.V0;
                float abs = Math.abs(f8);
                float y8 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y8 - this.Y0);
                int i9 = (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1));
                if (i9 == 0 || r(this.V0, f8) || !d(this, false, (int) f8, (int) x8, (int) y8)) {
                    int i10 = this.U0;
                    if (abs > i10 && abs * 0.5f > abs2) {
                        this.Q0 = true;
                        D(true);
                        setScrollState(1);
                        float f9 = this.X0;
                        float f10 = this.U0;
                        this.V0 = i9 > 0 ? f9 + f10 : f9 - f10;
                        this.W0 = y8;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > i10) {
                        this.R0 = true;
                    }
                    if (this.Q0 && x(x8)) {
                        a0.j0(this);
                    }
                } else {
                    this.V0 = x8;
                    this.W0 = y8;
                    this.R0 = true;
                    return false;
                }
            }
        } else if (action == 6) {
            t(motionEvent);
        }
        if (this.f3442a1 == null) {
            this.f3442a1 = VelocityTracker.obtain();
        }
        this.f3442a1.addMovement(motionEvent);
        return this.Q0;
    }

    /* WARN: Removed duplicated region for block: B:22:0x0071  */
    /* WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.b.onLayout(boolean, int, int, int, int):void");
    }

    /* WARN: Removed duplicated region for block: B:30:0x0082  */
    /* WARN: Removed duplicated region for block: B:33:0x0089  */
    /* WARN: Removed duplicated region for block: B:36:0x008e  */
    /* WARN: Removed duplicated region for block: B:38:0x0093  */
    /* WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* WARN: Removed duplicated region for block: B:42:0x00a8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.b.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        int i9;
        int i10;
        d n8;
        int childCount = getChildCount();
        int i11 = -1;
        if ((i8 & 2) != 0) {
            i11 = childCount;
            i10 = 0;
            i9 = 1;
        } else {
            i10 = childCount - 1;
            i9 = -1;
        }
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (n8 = n(childAt)) != null && n8.f3475b == this.f3453h && childAt.requestFocus(i8, rect)) {
                return true;
            }
            i10 += i9;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.r());
        this.f3456j = iVar.f3485d;
        this.f3459l = iVar.f3486e;
        this.f3461m = iVar.f3487g;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        iVar.f3485d = this.f3453h;
        return iVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        if (i8 != i10) {
            int i12 = this.f3468q;
            A(i8, i10, i12, i12);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f3445c1) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            motionEvent.getEdgeFlags();
        }
        return false;
    }

    d p(int i8) {
        for (int i9 = 0; i9 < this.f3444c.size(); i9++) {
            d dVar = this.f3444c.get(i9);
            if (dVar.f3475b == i8) {
                return dVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.M0) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void s(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f3454h1
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L_0x001b:
            if (r7 >= r6) goto L_0x006b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.b$e r9 = (androidx.viewpager.widget.b.e) r9
            boolean r10 = r9.f3479a
            if (r10 != 0) goto L_0x002c
            goto L_0x0068
        L_0x002c:
            int r9 = r9.f3480b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x004d
            r10 = 3
            if (r9 == r10) goto L_0x0047
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005c
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L_0x0059
        L_0x0047:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005c
        L_0x004d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L_0x0059:
            r11 = r9
            r9 = r3
            r3 = r11
        L_0x005c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0067
            r8.offsetLeftAndRight(r3)
        L_0x0067:
            r3 = r9
        L_0x0068:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006b:
            r12.f(r13, r14, r15)
            androidx.viewpager.widget.b$h r13 = r12.f3462m1
            if (r13 == 0) goto L_0x009f
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L_0x007a:
            if (r1 >= r14) goto L_0x009f
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.b$e r0 = (androidx.viewpager.widget.b.e) r0
            boolean r0 = r0.f3479a
            if (r0 == 0) goto L_0x008b
            goto L_0x009c
        L_0x008b:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.b$h r3 = r12.f3462m1
            r3.a(r15, r0)
        L_0x009c:
            int r1 = r1 + 1
            goto L_0x007a
        L_0x009f:
            r12.f3452g1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.b.s(int, float, int):void");
    }

    public void setAdapter(a aVar) {
        a aVar2 = this.f3451g;
        this.f3441a = 0;
        List<f> list = this.f3460l1;
        if (!(list == null || list.isEmpty())) {
            int size = this.f3460l1.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f3460l1.get(i8).a(this, aVar2, aVar);
            }
        }
    }

    public void setCurrentItem(int i8) {
        this.O0 = false;
        H(i8, !this.f3450f1, false);
    }

    public void setOffscreenPageLimit(int i8) {
        if (i8 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i8 + " too small; defaulting to 1");
            i8 = 1;
        }
        if (i8 != this.P0) {
            this.P0 = i8;
            y();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(g gVar) {
        this.f3457j1 = gVar;
    }

    public void setPageMargin(int i8) {
        int i9 = this.f3468q;
        this.f3468q = i8;
        int width = getWidth();
        A(width, width, i8, i9);
        requestLayout();
    }

    public void setPageMarginDrawable(int i8) {
        setPageMarginDrawable(androidx.core.content.a.d(getContext(), i8));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f3471x = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i8) {
        if (this.f3470r1 != i8) {
            this.f3470r1 = i8;
            if (this.f3462m1 != null) {
                j(i8 != 0);
            }
            h(i8);
        }
    }

    boolean u() {
        int i8 = this.f3453h;
        if (i8 <= 0) {
            return false;
        }
        G(i8 - 1, true);
        return true;
    }

    boolean v() {
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3471x;
    }

    void y() {
        z(this.f3453h);
    }

    void z(int i8) {
        int i9 = this.f3453h;
        if (i9 != i8) {
            p(i9);
            this.f3453h = i8;
        }
        K();
    }
}

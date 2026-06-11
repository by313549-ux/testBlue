package androidx.core.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.a;
import androidx.core.view.a0;
import androidx.core.view.j0;
import f0.c;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: b  reason: collision with root package name */
    private static Field f1978b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1979c;

    /* renamed from: d  reason: collision with root package name */
    private static Field f1980d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f1981e;

    /* renamed from: f  reason: collision with root package name */
    private static WeakHashMap<View, String> f1982f;

    /* renamed from: h  reason: collision with root package name */
    private static Field f1984h;

    /* renamed from: j  reason: collision with root package name */
    private static ThreadLocal<Rect> f1986j;

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicInteger f1977a = new AtomicInteger(1);

    /* renamed from: g  reason: collision with root package name */
    private static WeakHashMap<View, f0> f1983g = null;

    /* renamed from: i  reason: collision with root package name */
    private static boolean f1985i = false;

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f1987k = {v.b.b_res_0x7f0a0013, v.b.c_res_0x7f0a0014, v.b.n_res_0x7f0a001f, v.b.y_res_0x7f0a002a, v.b.B_res_0x7f0a002d, v.b.C_res_0x7f0a002e, v.b.D_res_0x7f0a002f, v.b.E_res_0x7f0a0030, v.b.F_res_0x7f0a0031, v.b.G_res_0x7f0a0032, v.b.d_res_0x7f0a0015, v.b.e_res_0x7f0a0016, v.b.f_res_0x7f0a0017, v.b.g_res_0x7f0a0018, v.b.h_res_0x7f0a0019, v.b.i_res_0x7f0a001a, v.b.j_res_0x7f0a001b, v.b.k_res_0x7f0a001c, v.b.l_res_0x7f0a001d, v.b.m_res_0x7f0a001e, v.b.o_res_0x7f0a0020, v.b.p_res_0x7f0a0021, v.b.q_res_0x7f0a0022, v.b.r_res_0x7f0a0023, v.b.s_res_0x7f0a0024, v.b.t_res_0x7f0a0025, v.b.u_res_0x7f0a0026, v.b.v_res_0x7f0a0027, v.b.w_res_0x7f0a0028, v.b.x_res_0x7f0a0029, v.b.z_res_0x7f0a002b, v.b.A_res_0x7f0a002c};

    /* renamed from: l  reason: collision with root package name */
    private static final v f1988l = z.f2088a;

    /* renamed from: m  reason: collision with root package name */
    private static final e f1989m = new e();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends f<Boolean> {
        a(int i8, Class cls, int i9) {
            super(i8, cls, i9);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: i */
        public Boolean d(View view) {
            return Boolean.valueOf(q.d(view));
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: j */
        public void e(View view, Boolean bool) {
            q.i(view, bool.booleanValue());
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends f<CharSequence> {
        b(int i8, Class cls, int i9, int i10) {
            super(i8, cls, i9, i10);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: i */
        public CharSequence d(View view) {
            return q.b(view);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: j */
        public void e(View view, CharSequence charSequence) {
            q.h(view, charSequence);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends f<CharSequence> {
        c(int i8, Class cls, int i9, int i10) {
            super(i8, cls, i9, i10);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: i */
        public CharSequence d(View view) {
            return s.a(view);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: j */
        public void e(View view, CharSequence charSequence) {
            s.b(view, charSequence);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends f<Boolean> {
        d(int i8, Class cls, int i9) {
            super(i8, cls, i9);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: i */
        public Boolean d(View view) {
            return Boolean.valueOf(q.c(view));
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: j */
        public void e(View view, Boolean bool) {
            q.g(view, bool.booleanValue());
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* loaded from: classes.dex */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f1990a = new WeakHashMap<>();

        e() {
        }

        private void b(View view, boolean z7) {
            boolean z8 = view.getVisibility() == 0;
            if (z7 != z8) {
                a0.b0(view, z8 ? 16 : 32);
                this.f1990a.put(view, Boolean.valueOf(z8));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            h.o(view.getViewTreeObserver(), this);
        }

        void a(View view) {
            this.f1990a.put(view, Boolean.valueOf(view.getVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (k.b(view)) {
                c(view);
            }
        }

        void d(View view) {
            this.f1990a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f1990a.entrySet()) {
                    b(entry.getKey(), entry.getValue().booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f1991a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f1992b;

        /* renamed from: c  reason: collision with root package name */
        private final int f1993c;

        /* renamed from: d  reason: collision with root package name */
        private final int f1994d;

        f(int i8, Class<T> cls, int i9) {
            this(i8, cls, 0, i9);
        }

        f(int i8, Class<T> cls, int i9, int i10) {
            this.f1991a = i8;
            this.f1992b = cls;
            this.f1994d = i9;
            this.f1993c = i10;
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= 19;
        }

        private boolean c() {
            return Build.VERSION.SDK_INT >= this.f1993c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T d(View view);

        abstract void e(View view, T t8);

        T f(View view) {
            if (c()) {
                return d(view);
            }
            if (!b()) {
                return null;
            }
            T t8 = (T) view.getTag(this.f1991a);
            if (this.f1992b.isInstance(t8)) {
                return t8;
            }
            return null;
        }

        void g(View view, T t8) {
            if (c()) {
                e(view, t8);
            } else if (b() && h(f(view), t8)) {
                a0.m(view);
                view.setTag(this.f1991a, t8);
                a0.b0(view, this.f1994d);
            }
        }

        abstract boolean h(T t8, T t9);
    }

    /* loaded from: classes.dex */
    static class g {
        static boolean a(View view) {
            return view.hasOnClickListeners();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h {
        static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        static int c(View view) {
            return view.getImportantForAccessibility();
        }

        static int d(View view) {
            return view.getMinimumHeight();
        }

        static int e(View view) {
            return view.getMinimumWidth();
        }

        static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        static boolean i(View view) {
            return view.hasTransientState();
        }

        static boolean j(View view, int i8, Bundle bundle) {
            return view.performAccessibilityAction(i8, bundle);
        }

        static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        static void l(View view, int i8, int i9, int i10, int i11) {
            view.postInvalidateOnAnimation(i8, i9, i10, i11);
        }

        static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        static void n(View view, Runnable runnable, long j8) {
            view.postOnAnimationDelayed(runnable, j8);
        }

        static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        static void p(View view) {
            view.requestFitSystemWindows();
        }

        static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        static void r(View view, boolean z7) {
            view.setHasTransientState(z7);
        }

        static void s(View view, int i8) {
            view.setImportantForAccessibility(i8);
        }
    }

    /* loaded from: classes.dex */
    static class i {
        static int a() {
            return View.generateViewId();
        }

        static Display b(View view) {
            return view.getDisplay();
        }

        static int c(View view) {
            return view.getLabelFor();
        }

        static int d(View view) {
            return view.getLayoutDirection();
        }

        static int e(View view) {
            return view.getPaddingEnd();
        }

        static int f(View view) {
            return view.getPaddingStart();
        }

        static boolean g(View view) {
            return view.isPaddingRelative();
        }

        static void h(View view, int i8) {
            view.setLabelFor(i8);
        }

        static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        static void j(View view, int i8) {
            view.setLayoutDirection(i8);
        }

        static void k(View view, int i8, int i9, int i10, int i11) {
            view.setPaddingRelative(i8, i9, i10, i11);
        }
    }

    /* loaded from: classes.dex */
    static class j {
        static Rect a(View view) {
            return view.getClipBounds();
        }

        static boolean b(View view) {
            return view.isInLayout();
        }

        static void c(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        static boolean b(View view) {
            return view.isAttachedToWindow();
        }

        static boolean c(View view) {
            return view.isLaidOut();
        }

        static boolean d(View view) {
            return view.isLayoutDirectionResolved();
        }

        static void e(ViewParent viewParent, View view, View view2, int i8) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i8);
        }

        static void f(View view, int i8) {
            view.setAccessibilityLiveRegion(i8);
        }

        static void g(AccessibilityEvent accessibilityEvent, int i8) {
            accessibilityEvent.setContentChangeTypes(i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class l {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* loaded from: classes.dex */
    private static class m {

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            j0 f1995a = null;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f1996b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ t f1997c;

            a(View view, t tVar) {
                this.f1996b = view;
                this.f1997c = tVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                j0 w7 = j0.w(windowInsets, view);
                int i8 = Build.VERSION.SDK_INT;
                if (i8 < 30) {
                    m.a(windowInsets, this.f1996b);
                    if (w7.equals(this.f1995a)) {
                        return this.f1997c.a(view, w7).u();
                    }
                }
                this.f1995a = w7;
                j0 a8 = this.f1997c.a(view, w7);
                if (i8 >= 30) {
                    return a8.u();
                }
                a0.p0(view);
                return a8.u();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(v.b.T);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static j0 b(View view, j0 j0Var, Rect rect) {
            WindowInsets u8 = j0Var.u();
            if (u8 != null) {
                return j0.w(view.computeSystemWindowInsets(u8, rect), view);
            }
            rect.setEmpty();
            return j0Var;
        }

        static boolean c(View view, float f8, float f9, boolean z7) {
            return view.dispatchNestedFling(f8, f9, z7);
        }

        static boolean d(View view, float f8, float f9) {
            return view.dispatchNestedPreFling(f8, f9);
        }

        static boolean e(View view, int i8, int i9, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i8, i9, iArr, iArr2);
        }

        static boolean f(View view, int i8, int i9, int i10, int i11, int[] iArr) {
            return view.dispatchNestedScroll(i8, i9, i10, i11, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static j0 j(View view) {
            return j0.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f8) {
            view.setElevation(f8);
        }

        static void t(View view, boolean z7) {
            view.setNestedScrollingEnabled(z7);
        }

        static void u(View view, t tVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(v.b.L_res_0x7f0a02a5, tVar);
            }
            if (tVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(v.b.T));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, tVar));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f8) {
            view.setTranslationZ(f8);
        }

        static void x(View view, float f8) {
            view.setZ(f8);
        }

        static boolean y(View view, int i8) {
            return view.startNestedScroll(i8);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* loaded from: classes.dex */
    private static class n {
        public static j0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            j0 v7 = j0.v(rootWindowInsets);
            v7.s(v7);
            v7.d(view.getRootView());
            return v7;
        }

        static int b(View view) {
            return view.getScrollIndicators();
        }

        static void c(View view, int i8) {
            view.setScrollIndicators(i8);
        }

        static void d(View view, int i8, int i9) {
            view.setScrollIndicators(i8, i9);
        }
    }

    /* loaded from: classes.dex */
    static class o {
        static void a(View view) {
            view.cancelDragAndDrop();
        }

        static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        static void d(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        static boolean e(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i8) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i8);
        }

        static void f(View view, View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* loaded from: classes.dex */
    static class p {
        static void a(View view, Collection<View> collection, int i8) {
            view.addKeyboardNavigationClusters(collection, i8);
        }

        static int b(View view) {
            return view.getImportantForAutofill();
        }

        static int c(View view) {
            return view.getNextClusterForwardId();
        }

        static boolean d(View view) {
            return view.hasExplicitFocusable();
        }

        static boolean e(View view) {
            return view.isFocusedByDefault();
        }

        static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        static boolean g(View view) {
            return view.isKeyboardNavigationCluster();
        }

        static View h(View view, View view2, int i8) {
            return view.keyboardNavigationClusterSearch(view2, i8);
        }

        static boolean i(View view) {
            return view.restoreDefaultFocus();
        }

        static void j(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void k(View view, boolean z7) {
            view.setFocusedByDefault(z7);
        }

        static void l(View view, int i8) {
            view.setImportantForAutofill(i8);
        }

        static void m(View view, boolean z7) {
            view.setKeyboardNavigationCluster(z7);
        }

        static void n(View view, int i8) {
            view.setNextClusterForwardId(i8);
        }

        static void o(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class q {
        static void a(View view, final v vVar) {
            int i8 = v.b.S;
            n.g gVar = (n.g) view.getTag(i8);
            if (gVar == null) {
                gVar = new n.g();
                view.setTag(i8, gVar);
            }
            Objects.requireNonNull(vVar);
            View.OnUnhandledKeyEventListener b0Var = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.b0
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return a0.v.this.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            gVar.put(vVar, b0Var);
            view.addOnUnhandledKeyEventListener(b0Var);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static void e(View view, v vVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            n.g gVar = (n.g) view.getTag(v.b.S);
            if (gVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) gVar.get(vVar)) != null) {
                view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            }
        }

        static <T> T f(View view, int i8) {
            return (T) view.requireViewById(i8);
        }

        static void g(View view, boolean z7) {
            view.setAccessibilityHeading(z7);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void i(View view, boolean z7) {
            view.setScreenReaderFocusable(z7);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class r {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void c(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i8, int i9) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i8, i9);
        }

        static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class s {
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        static void b(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* loaded from: classes.dex */
    private static final class t {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static c b(View view, c cVar) {
            ContentInfo f8 = cVar.f();
            ContentInfo performReceiveContent = view.performReceiveContent(f8);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == f8 ? cVar : c.g(performReceiveContent);
        }

        public static void c(View view, String[] strArr, u uVar) {
            if (uVar == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new u(uVar));
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class u implements OnReceiveContentListener {

        /* renamed from: a  reason: collision with root package name */
        private final u f1998a;

        u(u uVar) {
            this.f1998a = uVar;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            c g8 = c.g(contentInfo);
            c a8 = this.f1998a.a(view, g8);
            if (a8 == null) {
                return null;
            }
            return a8 == g8 ? contentInfo : a8.f();
        }
    }

    /* loaded from: classes.dex */
    public interface v {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* loaded from: classes.dex */
    static class w {

        /* renamed from: d  reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f1999d = new ArrayList<>();

        /* renamed from: a  reason: collision with root package name */
        private WeakHashMap<View, Boolean> f2000a = null;

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<WeakReference<View>> f2001b = null;

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<KeyEvent> f2002c = null;

        w() {
        }

        static w a(View view) {
            int i8 = v.b.R;
            w wVar = (w) view.getTag(i8);
            if (wVar != null) {
                return wVar;
            }
            w wVar2 = new w();
            view.setTag(i8, wVar2);
            return wVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f2000a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c8 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c8 != null) {
                            return c8;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f2001b == null) {
                this.f2001b = new SparseArray<>();
            }
            return this.f2001b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(v.b.S);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((v) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f2000a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f1999d;
            if (!arrayList.isEmpty()) {
                synchronized (arrayList) {
                    if (this.f2000a == null) {
                        this.f2000a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f1999d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f2000a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f2000a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c8 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c8 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference<>(c8));
                }
            }
            return c8 != null;
        }

        boolean f(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f2002c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f2002c = new WeakReference<>(keyEvent);
            WeakReference<View> weakReference2 = null;
            SparseArray<WeakReference<View>> d8 = d();
            if (keyEvent.getAction() == 1 && (indexOfKey = d8.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                weakReference2 = d8.valueAt(indexOfKey);
                d8.removeAt(indexOfKey);
            }
            if (weakReference2 == null) {
                weakReference2 = d8.get(keyEvent.getKeyCode());
            }
            if (weakReference2 == null) {
                return false;
            }
            View view = weakReference2.get();
            if (view != null && a0.V(view)) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    private static Rect A() {
        if (f1986j == null) {
            f1986j = new ThreadLocal<>();
        }
        Rect rect = f1986j.get();
        if (rect == null) {
            rect = new Rect();
            f1986j.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void A0(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            j.c(view, rect);
        }
    }

    private static v B(View view) {
        return view instanceof v ? (v) view : f1988l;
    }

    public static void B0(View view, float f8) {
        if (Build.VERSION.SDK_INT >= 21) {
            m.s(view, f8);
        }
    }

    public static boolean C(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.b(view);
        }
        return false;
    }

    public static void C0(View view, boolean z7) {
        if (Build.VERSION.SDK_INT >= 16) {
            h.r(view, z7);
        }
    }

    public static int D(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.c(view);
        }
        return 0;
    }

    public static void D0(View view, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 19) {
            if (i9 < 16) {
                return;
            }
            if (i8 == 4) {
                i8 = 2;
            }
        }
        h.s(view, i8);
    }

    @SuppressLint({"InlinedApi"})
    public static int E(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.b(view);
        }
        return 0;
    }

    public static void E0(View view, int i8) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.l(view, i8);
        }
    }

    public static int F(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return i.d(view);
        }
        return 0;
    }

    public static void F0(View view, t tVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            m.u(view, tVar);
        }
    }

    @Deprecated
    public static int G(View view) {
        return view.getMeasuredState();
    }

    public static void G0(View view, int i8, int i9, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 17) {
            i.k(view, i8, i9, i10, i11);
        } else {
            view.setPadding(i8, i9, i10, i11);
        }
    }

    public static int H(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.d(view);
        }
        if (!f1981e) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinHeight");
                f1980d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f1981e = true;
        }
        Field field = f1980d;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static void H0(View view, x xVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            o.d(view, (PointerIcon) (xVar != null ? xVar.a() : null));
        }
    }

    public static int I(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.e(view);
        }
        if (!f1979c) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinWidth");
                f1978b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f1979c = true;
        }
        Field field = f1978b;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static void I0(View view, boolean z7) {
        s0().g(view, Boolean.valueOf(z7));
    }

    public static String[] J(View view) {
        return Build.VERSION.SDK_INT >= 31 ? t.a(view) : (String[]) view.getTag(v.b.N_res_0x7f0a02a7);
    }

    public static void J0(View view, int i8, int i9) {
        if (Build.VERSION.SDK_INT >= 23) {
            n.d(view, i8, i9);
        }
    }

    public static int K(View view) {
        return Build.VERSION.SDK_INT >= 17 ? i.e(view) : view.getPaddingRight();
    }

    public static void K0(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            m.v(view, str);
            return;
        }
        if (f1982f == null) {
            f1982f = new WeakHashMap<>();
        }
        f1982f.put(view, str);
    }

    public static int L(View view) {
        return Build.VERSION.SDK_INT >= 17 ? i.f(view) : view.getPaddingLeft();
    }

    private static void L0(View view) {
        if (D(view) == 0) {
            D0(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (D((View) parent) == 4) {
                D0(view, 2);
                return;
            }
        }
    }

    public static j0 M(View view) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            return n.a(view);
        }
        if (i8 >= 21) {
            return m.j(view);
        }
        return null;
    }

    private static f<CharSequence> M0() {
        return new c(v.b.P_res_0x7f0a02a9, CharSequence.class, 64, 30);
    }

    public static CharSequence N(View view) {
        return M0().f(view);
    }

    public static void N0(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            m.z(view);
        } else if (view instanceof n) {
            ((n) view).stopNestedScroll();
        }
    }

    public static String O(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m.k(view);
        }
        WeakHashMap<View, String> weakHashMap = f1982f;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    private static void O0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    @Deprecated
    public static int P(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.g(view);
        }
        return 0;
    }

    public static float Q(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m.m(view);
        }
        return 0.0f;
    }

    public static boolean R(View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return g.a(view);
        }
        return false;
    }

    public static boolean S(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.h(view);
        }
        return true;
    }

    public static boolean T(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.i(view);
        }
        return false;
    }

    public static boolean U(View view) {
        Boolean f8 = b().f(view);
        return f8 != null && f8.booleanValue();
    }

    public static boolean V(View view) {
        return Build.VERSION.SDK_INT >= 19 ? k.b(view) : view.getWindowToken() != null;
    }

    public static boolean W(View view) {
        return Build.VERSION.SDK_INT >= 19 ? k.c(view) : view.getWidth() > 0 && view.getHeight() > 0;
    }

    public static boolean X(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m.p(view);
        }
        if (view instanceof n) {
            return ((n) view).isNestedScrollingEnabled();
        }
        return false;
    }

    public static boolean Y(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return i.g(view);
        }
        return false;
    }

    public static boolean Z(View view) {
        Boolean f8 = s0().f(view);
        return f8 != null && f8.booleanValue();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ c a0(c cVar) {
        return cVar;
    }

    private static f<Boolean> b() {
        return new d(v.b.J_res_0x7f0a02a3, Boolean.class, 28);
    }

    static void b0(View view, int i8) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z7 = s(view) != null && view.getVisibility() == 0;
            int i9 = 32;
            if (r(view) != 0 || z7) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z7) {
                    i9 = 2048;
                }
                obtain.setEventType(i9);
                k.g(obtain, i8);
                if (z7) {
                    obtain.getText().add(s(view));
                    L0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i8 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                k.g(obtain2, i8);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(s(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    k.e(view.getParent(), view, view, i8);
                } catch (AbstractMethodError e8) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e8);
                }
            }
        }
    }

    public static int c(View view, CharSequence charSequence, f0.f fVar) {
        int u8 = u(view, charSequence);
        if (u8 != -1) {
            d(view, new c.a(u8, charSequence, fVar));
        }
        return u8;
    }

    public static void c0(View view, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23) {
            view.offsetLeftAndRight(i8);
        } else if (i9 >= 21) {
            Rect A = A();
            boolean z7 = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                A.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z7 = !A.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            g(view, i8);
            if (z7 && A.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(A);
            }
        } else {
            g(view, i8);
        }
    }

    private static void d(View view, c.a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            m(view);
            n0(aVar.b(), view);
            t(view).add(aVar);
            b0(view, 0);
        }
    }

    public static void d0(View view, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23) {
            view.offsetTopAndBottom(i8);
        } else if (i9 >= 21) {
            Rect A = A();
            boolean z7 = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                A.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z7 = !A.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            h(view, i8);
            if (z7 && A.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(A);
            }
        } else {
            h(view, i8);
        }
    }

    public static f0 e(View view) {
        if (f1983g == null) {
            f1983g = new WeakHashMap<>();
        }
        f0 f0Var = f1983g.get(view);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(view);
        f1983g.put(view, f0Var2);
        return f0Var2;
    }

    public static j0 e0(View view, j0 j0Var) {
        WindowInsets u8;
        if (Build.VERSION.SDK_INT >= 21 && (u8 = j0Var.u()) != null) {
            WindowInsets b8 = l.b(view, u8);
            if (!b8.equals(u8)) {
                return j0.w(b8, view);
            }
        }
        return j0Var;
    }

    @Deprecated
    public static int f(int i8, int i9) {
        return View.combineMeasuredStates(i8, i9);
    }

    public static void f0(View view, f0.c cVar) {
        view.onInitializeAccessibilityNodeInfo(cVar.x0());
    }

    private static void g(View view, int i8) {
        view.offsetLeftAndRight(i8);
        if (view.getVisibility() == 0) {
            O0(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                O0((View) parent);
            }
        }
    }

    private static f<CharSequence> g0() {
        return new b(v.b.K_res_0x7f0a02a4, CharSequence.class, 8, 28);
    }

    private static void h(View view, int i8) {
        view.offsetTopAndBottom(i8);
        if (view.getVisibility() == 0) {
            O0(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                O0((View) parent);
            }
        }
    }

    public static boolean h0(View view, int i8, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return h.j(view, i8, bundle);
        }
        return false;
    }

    public static j0 i(View view, j0 j0Var, Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? m.b(view, j0Var, rect) : j0Var;
    }

    public static c i0(View view, c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return t.b(view, cVar);
        }
        u uVar = (u) view.getTag(v.b.M_res_0x7f0a02a6);
        if (uVar == null) {
            return B(view).a(cVar);
        }
        c a8 = uVar.a(view, cVar);
        if (a8 == null) {
            return null;
        }
        return B(view).a(a8);
    }

    public static j0 j(View view, j0 j0Var) {
        WindowInsets u8;
        if (Build.VERSION.SDK_INT >= 21 && (u8 = j0Var.u()) != null) {
            WindowInsets a8 = l.a(view, u8);
            if (!a8.equals(u8)) {
                return j0.w(a8, view);
            }
        }
        return j0Var;
    }

    public static void j0(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            h.k(view);
        } else {
            view.postInvalidate();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean k(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.a(view).b(view, keyEvent);
    }

    public static void k0(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            h.m(view, runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean l(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.a(view).f(keyEvent);
    }

    @SuppressLint({"LambdaLast"})
    public static void l0(View view, Runnable runnable, long j8) {
        if (Build.VERSION.SDK_INT >= 16) {
            h.n(view, runnable, j8);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j8);
        }
    }

    static void m(View view) {
        a o8 = o(view);
        if (o8 == null) {
            o8 = new a();
        }
        t0(view, o8);
    }

    public static void m0(View view, int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            n0(i8, view);
            b0(view, 0);
        }
    }

    public static int n() {
        AtomicInteger atomicInteger;
        int i8;
        int i9;
        if (Build.VERSION.SDK_INT >= 17) {
            return i.a();
        }
        do {
            atomicInteger = f1977a;
            i8 = atomicInteger.get();
            i9 = i8 + 1;
            if (i9 > 16777215) {
                i9 = 1;
            }
        } while (!atomicInteger.compareAndSet(i8, i9));
        return i8;
    }

    private static void n0(int i8, View view) {
        List<c.a> t8 = t(view);
        for (int i9 = 0; i9 < t8.size(); i9++) {
            if (t8.get(i9).b() == i8) {
                t8.remove(i9);
                return;
            }
        }
    }

    public static a o(View view) {
        View.AccessibilityDelegate p8 = p(view);
        if (p8 == null) {
            return null;
        }
        return p8 instanceof a.C0027a ? ((a.C0027a) p8).f1976a : new a(p8);
    }

    public static void o0(View view, c.a aVar, CharSequence charSequence, f0.f fVar) {
        if (fVar == null && charSequence == null) {
            m0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, fVar));
        }
    }

    private static View.AccessibilityDelegate p(View view) {
        return Build.VERSION.SDK_INT >= 29 ? r.a(view) : q(view);
    }

    public static void p0(View view) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 20) {
            l.c(view);
        } else if (i8 >= 16) {
            h.p(view);
        }
    }

    private static View.AccessibilityDelegate q(View view) {
        if (f1985i) {
            return null;
        }
        if (f1984h == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1984h = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1985i = true;
                return null;
            }
        }
        try {
            Object obj = f1984h.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f1985i = true;
            return null;
        }
    }

    @Deprecated
    public static int q0(int i8, int i9, int i10) {
        return View.resolveSizeAndState(i8, i9, i10);
    }

    public static int r(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return k.a(view);
        }
        return 0;
    }

    public static void r0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i8, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            r.c(view, context, iArr, attributeSet, typedArray, i8, i9);
        }
    }

    public static CharSequence s(View view) {
        return g0().f(view);
    }

    private static f<Boolean> s0() {
        return new a(v.b.O_res_0x7f0a02a8, Boolean.class, 28);
    }

    private static List<c.a> t(View view) {
        int i8 = v.b.H_res_0x7f0a02a1;
        ArrayList arrayList = (ArrayList) view.getTag(i8);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i8, arrayList2);
        return arrayList2;
    }

    public static void t0(View view, a aVar) {
        if (aVar == null && (p(view) instanceof a.C0027a)) {
            aVar = new a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.d());
    }

    private static int u(View view, CharSequence charSequence) {
        List<c.a> t8 = t(view);
        for (int i8 = 0; i8 < t8.size(); i8++) {
            if (TextUtils.equals(charSequence, t8.get(i8).c())) {
                return t8.get(i8).b();
            }
        }
        int i9 = 0;
        int i10 = -1;
        while (true) {
            int[] iArr = f1987k;
            if (i9 >= iArr.length || i10 != -1) {
                break;
            }
            int i11 = iArr[i9];
            boolean z7 = true;
            for (int i12 = 0; i12 < t8.size(); i12++) {
                z7 &= t8.get(i12).b() != i11;
            }
            if (z7) {
                i10 = i11;
            }
            i9++;
        }
        return i10;
    }

    public static void u0(View view, boolean z7) {
        b().g(view, Boolean.valueOf(z7));
    }

    public static ColorStateList v(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m.g(view);
        }
        if (view instanceof y) {
            return ((y) view).getSupportBackgroundTintList();
        }
        return null;
    }

    public static void v0(View view, int i8) {
        if (Build.VERSION.SDK_INT >= 19) {
            k.f(view, i8);
        }
    }

    public static PorterDuff.Mode w(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m.h(view);
        }
        if (view instanceof y) {
            return ((y) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    public static void w0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            g0().g(view, charSequence);
            if (charSequence != null) {
                f1989m.a(view);
            } else {
                f1989m.d(view);
            }
        }
    }

    public static Rect x(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return j.a(view);
        }
        return null;
    }

    public static void x0(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            h.q(view, drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static Display y(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return i.b(view);
        }
        if (V(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    public static void y0(View view, ColorStateList colorStateList) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 21) {
            m.q(view, colorStateList);
            if (i8 == 21) {
                Drawable background = view.getBackground();
                boolean z7 = (m.g(view) == null && m.h(view) == null) ? false : true;
                if (background != null && z7) {
                    if (background.isStateful()) {
                        background.setState(view.getDrawableState());
                    }
                    h.q(view, background);
                }
            }
        } else if (view instanceof y) {
            ((y) view).setSupportBackgroundTintList(colorStateList);
        }
    }

    public static float z(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return m.i(view);
        }
        return 0.0f;
    }

    public static void z0(View view, PorterDuff.Mode mode) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 21) {
            m.r(view, mode);
            if (i8 == 21) {
                Drawable background = view.getBackground();
                boolean z7 = (m.g(view) == null && m.h(view) == null) ? false : true;
                if (background != null && z7) {
                    if (background.isStateful()) {
                        background.setState(view.getDrawableState());
                    }
                    h.q(view, background);
                }
            }
        } else if (view instanceof y) {
            ((y) view).setSupportBackgroundTintMode(mode);
        }
    }
}

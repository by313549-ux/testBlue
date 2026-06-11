package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.b1;
import androidx.core.view.a0;
import androidx.core.view.x;
import androidx.viewpager.widget.b;
import com.google.android.material.internal.p;
import e1.j;
import e1.k;
import f0.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@b.c
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: i1  reason: collision with root package name */
    private static final int f4971i1 = k.f6048j;

    /* renamed from: j1  reason: collision with root package name */
    private static final e0.e<f> f4972j1 = new e0.g(16);
    float H;
    int K0;
    private final int L0;
    private final int M0;
    private final int N0;
    private int O0;
    int P0;
    final int Q;
    int Q0;
    int R0;
    int S0;
    boolean T0;
    boolean U0;
    int V0;
    int W0;
    boolean X0;
    private b Y0;
    private c Z0;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<f> f4973a;

    /* renamed from: a1  reason: collision with root package name */
    private final ArrayList<c> f4974a1;

    /* renamed from: b1  reason: collision with root package name */
    private c f4975b1;

    /* renamed from: c  reason: collision with root package name */
    private f f4976c;

    /* renamed from: c1  reason: collision with root package name */
    private ValueAnimator f4977c1;

    /* renamed from: d  reason: collision with root package name */
    final e f4978d;

    /* renamed from: d1  reason: collision with root package name */
    androidx.viewpager.widget.b f4979d1;

    /* renamed from: e  reason: collision with root package name */
    int f4980e;

    /* renamed from: e1  reason: collision with root package name */
    private g f4981e1;

    /* renamed from: f1  reason: collision with root package name */
    private b f4982f1;

    /* renamed from: g  reason: collision with root package name */
    int f4983g;

    /* renamed from: g1  reason: collision with root package name */
    private boolean f4984g1;

    /* renamed from: h  reason: collision with root package name */
    int f4985h;

    /* renamed from: h1  reason: collision with root package name */
    private final e0.e<h> f4986h1;

    /* renamed from: j  reason: collision with root package name */
    int f4987j;

    /* renamed from: l  reason: collision with root package name */
    int f4988l;

    /* renamed from: m  reason: collision with root package name */
    ColorStateList f4989m;

    /* renamed from: n  reason: collision with root package name */
    ColorStateList f4990n;

    /* renamed from: p  reason: collision with root package name */
    ColorStateList f4991p;

    /* renamed from: q  reason: collision with root package name */
    Drawable f4992q;

    /* renamed from: x  reason: collision with root package name */
    private int f4993x;

    /* renamed from: y  reason: collision with root package name */
    PorterDuff.Mode f4994y;

    /* renamed from: z  reason: collision with root package name */
    float f4995z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements b.f {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4997a;

        b() {
        }

        @Override // androidx.viewpager.widget.b.f
        public void a(androidx.viewpager.widget.b bVar, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f4979d1 == bVar) {
                tabLayout.H(aVar2, this.f4997a);
            }
        }

        void b(boolean z7) {
            this.f4997a = z7;
        }
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface c<T extends f> {
        void a(T t8);

        void b(T t8);

        void c(T t8);
    }

    /* loaded from: classes.dex */
    public interface d extends c<f> {
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        ValueAnimator f4999a;

        /* renamed from: d  reason: collision with root package name */
        float f5001d;

        /* renamed from: c  reason: collision with root package name */
        int f5000c = -1;

        /* renamed from: e  reason: collision with root package name */
        private int f5002e = -1;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f5004a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f5005b;

            a(View view, View view2) {
                this.f5004a = view;
                this.f5005b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.this.h(this.f5004a, this.f5005b, valueAnimator.getAnimatedFraction());
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f5007a;

            b(int i8) {
                this.f5007a = i8;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                e.this.f5000c = this.f5007a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                e.this.f5000c = this.f5007a;
            }
        }

        e(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* INFO: Access modifiers changed from: private */
        public void e() {
            View childAt = getChildAt(this.f5000c);
            b bVar = TabLayout.this.Y0;
            TabLayout tabLayout = TabLayout.this;
            bVar.d(tabLayout, childAt, tabLayout.f4992q);
        }

        /* INFO: Access modifiers changed from: private */
        public void h(View view, View view2, float f8) {
            if (view != null && view.getWidth() > 0) {
                b bVar = TabLayout.this.Y0;
                TabLayout tabLayout = TabLayout.this;
                bVar.c(tabLayout, view, view2, f8, tabLayout.f4992q);
            } else {
                Drawable drawable = TabLayout.this.f4992q;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f4992q.getBounds().bottom);
            }
            a0.j0(this);
        }

        private void i(boolean z7, int i8, int i9) {
            View childAt = getChildAt(this.f5000c);
            View childAt2 = getChildAt(i8);
            if (childAt2 == null) {
                e();
                return;
            }
            a aVar = new a(childAt, childAt2);
            if (z7) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f4999a = valueAnimator;
                valueAnimator.setInterpolator(f1.a.f6490b);
                valueAnimator.setDuration(i9);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.addUpdateListener(aVar);
                valueAnimator.addListener(new b(i8));
                valueAnimator.start();
                return;
            }
            this.f4999a.removeAllUpdateListeners();
            this.f4999a.addUpdateListener(aVar);
        }

        void c(int i8, int i9) {
            ValueAnimator valueAnimator = this.f4999a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f4999a.cancel();
            }
            i(true, i8, i9);
        }

        boolean d() {
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                if (getChildAt(i8).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* WARN: Removed duplicated region for block: B:18:0x004f  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void draw(android.graphics.Canvas r6) {
            /*
                r5 = this;
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f4992q
                android.graphics.Rect r0 = r0.getBounds()
                int r0 = r0.height()
                if (r0 >= 0) goto L_0x0016
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f4992q
                int r0 = r0.getIntrinsicHeight()
            L_0x0016:
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                int r1 = r1.R0
                r2 = 0
                if (r1 == 0) goto L_0x0037
                r3 = 1
                r4 = 2
                if (r1 == r3) goto L_0x0028
                if (r1 == r4) goto L_0x0041
                r0 = 3
                if (r1 == r0) goto L_0x003d
                r0 = 0
                goto L_0x0041
            L_0x0028:
                int r1 = r5.getHeight()
                int r1 = r1 - r0
                int r2 = r1 / 2
                int r1 = r5.getHeight()
                int r1 = r1 + r0
                int r0 = r1 / 2
                goto L_0x0041
            L_0x0037:
                int r1 = r5.getHeight()
                int r2 = r1 - r0
            L_0x003d:
                int r0 = r5.getHeight()
            L_0x0041:
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r1.f4992q
                android.graphics.Rect r1 = r1.getBounds()
                int r1 = r1.width()
                if (r1 <= 0) goto L_0x009b
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r1.f4992q
                android.graphics.Rect r1 = r1.getBounds()
                com.google.android.material.tabs.TabLayout r3 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r3 = r3.f4992q
                int r4 = r1.left
                int r1 = r1.right
                r3.setBounds(r4, r2, r1, r0)
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r0.f4992q
                int r0 = com.google.android.material.tabs.TabLayout.b(r0)
                r2 = 21
                if (r0 == 0) goto L_0x008c
                android.graphics.drawable.Drawable r1 = y.a.r(r1)
                int r0 = android.os.Build.VERSION.SDK_INT
                if (r0 != r2) goto L_0x0082
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                int r0 = com.google.android.material.tabs.TabLayout.b(r0)
                android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
                r1.setColorFilter(r0, r2)
                goto L_0x0098
            L_0x0082:
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                int r0 = com.google.android.material.tabs.TabLayout.b(r0)
                y.a.n(r1, r0)
                goto L_0x0098
            L_0x008c:
                int r0 = android.os.Build.VERSION.SDK_INT
                r3 = 0
                if (r0 != r2) goto L_0x0095
                r1.setColorFilter(r3)
                goto L_0x0098
            L_0x0095:
                y.a.o(r1, r3)
            L_0x0098:
                r1.draw(r6)
            L_0x009b:
                super.draw(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.e.draw(android.graphics.Canvas):void");
        }

        void f(int i8, float f8) {
            ValueAnimator valueAnimator = this.f4999a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f4999a.cancel();
            }
            this.f5000c = i8;
            this.f5001d = f8;
            h(getChildAt(i8), getChildAt(this.f5000c + 1), this.f5001d);
        }

        void g(int i8) {
            Rect bounds = TabLayout.this.f4992q.getBounds();
            TabLayout.this.f4992q.setBounds(bounds.left, 0, bounds.right, i8);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
            super.onLayout(z7, i8, i9, i10, i11);
            ValueAnimator valueAnimator = this.f4999a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                e();
            } else {
                i(false, this.f5000c, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i8, int i9) {
            super.onMeasure(i8, i9);
            if (View.MeasureSpec.getMode(i8) == 1073741824) {
                TabLayout tabLayout = TabLayout.this;
                boolean z7 = true;
                if (tabLayout.P0 == 1 || tabLayout.S0 == 2) {
                    int childCount = getChildCount();
                    int i10 = 0;
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = getChildAt(i11);
                        if (childAt.getVisibility() == 0) {
                            i10 = Math.max(i10, childAt.getMeasuredWidth());
                        }
                    }
                    if (i10 > 0) {
                        if (i10 * childCount <= getMeasuredWidth() - (((int) p.b(getContext(), 16)) * 2)) {
                            boolean z8 = false;
                            for (int i12 = 0; i12 < childCount; i12++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i12).getLayoutParams();
                                if (layoutParams.width != i10 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i10;
                                    layoutParams.weight = 0.0f;
                                    z8 = true;
                                }
                            }
                            z7 = z8;
                        } else {
                            TabLayout tabLayout2 = TabLayout.this;
                            tabLayout2.P0 = 0;
                            tabLayout2.O(false);
                        }
                        if (z7) {
                            super.onMeasure(i8, i9);
                        }
                    }
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i8) {
            super.onRtlPropertiesChanged(i8);
            if (Build.VERSION.SDK_INT < 23 && this.f5002e != i8) {
                requestLayout();
                this.f5002e = i8;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private Object f5009a;

        /* renamed from: b  reason: collision with root package name */
        private Drawable f5010b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f5011c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f5012d;

        /* renamed from: f  reason: collision with root package name */
        private View f5014f;

        /* renamed from: h  reason: collision with root package name */
        public TabLayout f5016h;

        /* renamed from: i  reason: collision with root package name */
        public h f5017i;

        /* renamed from: e  reason: collision with root package name */
        private int f5013e = -1;

        /* renamed from: g  reason: collision with root package name */
        private int f5015g = 1;

        /* renamed from: j  reason: collision with root package name */
        private int f5018j = -1;

        public View e() {
            return this.f5014f;
        }

        public Drawable f() {
            return this.f5010b;
        }

        public int g() {
            return this.f5013e;
        }

        public int h() {
            return this.f5015g;
        }

        public CharSequence i() {
            return this.f5011c;
        }

        public boolean j() {
            TabLayout tabLayout = this.f5016h;
            if (tabLayout != null) {
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                return selectedTabPosition != -1 && selectedTabPosition == this.f5013e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void k() {
            this.f5016h = null;
            this.f5017i = null;
            this.f5009a = null;
            this.f5010b = null;
            this.f5018j = -1;
            this.f5011c = null;
            this.f5012d = null;
            this.f5013e = -1;
            this.f5014f = null;
        }

        public void l() {
            TabLayout tabLayout = this.f5016h;
            if (tabLayout != null) {
                tabLayout.F(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public f m(CharSequence charSequence) {
            this.f5012d = charSequence;
            s();
            return this;
        }

        public f n(int i8) {
            return o(LayoutInflater.from(this.f5017i.getContext()).inflate(i8, (ViewGroup) this.f5017i, false));
        }

        public f o(View view) {
            this.f5014f = view;
            s();
            return this;
        }

        public f p(Drawable drawable) {
            this.f5010b = drawable;
            TabLayout tabLayout = this.f5016h;
            if (tabLayout.P0 == 1 || tabLayout.S0 == 2) {
                tabLayout.O(true);
            }
            s();
            if (g1.b.f6648a && this.f5017i.l() && this.f5017i.f5026g.isVisible()) {
                this.f5017i.invalidate();
            }
            return this;
        }

        void q(int i8) {
            this.f5013e = i8;
        }

        public f r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f5012d) && !TextUtils.isEmpty(charSequence)) {
                this.f5017i.setContentDescription(charSequence);
            }
            this.f5011c = charSequence;
            s();
            return this;
        }

        void s() {
            h hVar = this.f5017i;
            if (hVar != null) {
                hVar.t();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class g implements b.g {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TabLayout> f5019a;

        /* renamed from: b  reason: collision with root package name */
        private int f5020b;

        /* renamed from: c  reason: collision with root package name */
        private int f5021c;

        public g(TabLayout tabLayout) {
            this.f5019a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.b.g
        public void a(int i8, float f8, int i9) {
            TabLayout tabLayout = this.f5019a.get();
            if (tabLayout != null) {
                int i10 = this.f5021c;
                boolean z7 = false;
                boolean z8 = i10 != 2 || this.f5020b == 1;
                if (!(i10 == 2 && this.f5020b == 0)) {
                    z7 = true;
                }
                tabLayout.J(i8, f8, z8, z7);
            }
        }

        @Override // androidx.viewpager.widget.b.g
        public void b(int i8) {
            this.f5020b = this.f5021c;
            this.f5021c = i8;
        }

        @Override // androidx.viewpager.widget.b.g
        public void c(int i8) {
            TabLayout tabLayout = this.f5019a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i8 && i8 < tabLayout.getTabCount()) {
                int i9 = this.f5021c;
                tabLayout.G(tabLayout.x(i8), i9 == 0 || (i9 == 2 && this.f5020b == 0));
            }
        }

        void d() {
            this.f5021c = 0;
            this.f5020b = 0;
        }
    }

    /* loaded from: classes.dex */
    public final class h extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private f f5022a;

        /* renamed from: c  reason: collision with root package name */
        private TextView f5023c;

        /* renamed from: d  reason: collision with root package name */
        private ImageView f5024d;

        /* renamed from: e  reason: collision with root package name */
        private View f5025e;

        /* renamed from: g  reason: collision with root package name */
        private g1.a f5026g;

        /* renamed from: h  reason: collision with root package name */
        private View f5027h;

        /* renamed from: j  reason: collision with root package name */
        private TextView f5028j;

        /* renamed from: l  reason: collision with root package name */
        private ImageView f5029l;

        /* renamed from: m  reason: collision with root package name */
        private Drawable f5030m;

        /* renamed from: n  reason: collision with root package name */
        private int f5031n = 2;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements View.OnLayoutChangeListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f5033a;

            a(View view) {
                this.f5033a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                if (this.f5033a.getVisibility() == 0) {
                    h.this.s(this.f5033a);
                }
            }
        }

        public h(Context context) {
            super(context);
            u(context);
            a0.G0(this, TabLayout.this.f4980e, TabLayout.this.f4983g, TabLayout.this.f4985h, TabLayout.this.f4987j);
            setGravity(17);
            setOrientation(!TabLayout.this.T0 ? 1 : 0);
            setClickable(true);
            a0.H0(this, x.b(getContext(), 1002));
        }

        private void f(View view) {
            if (view != null) {
                view.addOnLayoutChangeListener(new a(view));
            }
        }

        private float g(Layout layout, int i8, float f8) {
            return layout.getLineWidth(i8) * (f8 / layout.getPaint().getTextSize());
        }

        private g1.a getBadge() {
            return this.f5026g;
        }

        private g1.a getOrCreateBadge() {
            if (this.f5026g == null) {
                this.f5026g = g1.a.c(getContext());
            }
            r();
            g1.a aVar = this.f5026g;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private void h(boolean z7) {
            setClipChildren(z7);
            setClipToPadding(z7);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z7);
                viewGroup.setClipToPadding(z7);
            }
        }

        private FrameLayout i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* INFO: Access modifiers changed from: private */
        public void j(Canvas canvas) {
            Drawable drawable = this.f5030m;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f5030m.draw(canvas);
            }
        }

        private FrameLayout k(View view) {
            if ((view == this.f5024d || view == this.f5023c) && g1.b.f6648a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* INFO: Access modifiers changed from: private */
        public boolean l() {
            return this.f5026g != null;
        }

        /* WARN: Multi-variable type inference failed */
        private void m() {
            FrameLayout frameLayout;
            if (g1.b.f6648a) {
                frameLayout = i();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(e1.h.a_res_0x7f0d002f, (ViewGroup) frameLayout, false);
            this.f5024d = imageView;
            frameLayout.addView(imageView, 0);
        }

        /* WARN: Multi-variable type inference failed */
        private void n() {
            FrameLayout frameLayout;
            if (g1.b.f6648a) {
                frameLayout = i();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(e1.h.b_res_0x7f0d0030, (ViewGroup) frameLayout, false);
            this.f5023c = textView;
            frameLayout.addView(textView);
        }

        private void p(View view) {
            if (l() && view != null) {
                h(false);
                g1.b.a(this.f5026g, view, k(view));
                this.f5025e = view;
            }
        }

        private void q() {
            if (l()) {
                h(true);
                View view = this.f5025e;
                if (view != null) {
                    g1.b.b(this.f5026g, view);
                    this.f5025e = null;
                }
            }
        }

        private void r() {
            f fVar;
            View view;
            View view2;
            f fVar2;
            if (l()) {
                if (this.f5027h == null) {
                    if (this.f5024d != null && (fVar2 = this.f5022a) != null && fVar2.f() != null) {
                        View view3 = this.f5025e;
                        view = this.f5024d;
                        if (view3 != view) {
                            q();
                            view2 = this.f5024d;
                            p(view2);
                            return;
                        }
                        s(view);
                        return;
                    } else if (!(this.f5023c == null || (fVar = this.f5022a) == null || fVar.h() != 1)) {
                        View view4 = this.f5025e;
                        view = this.f5023c;
                        if (view4 != view) {
                            q();
                            view2 = this.f5023c;
                            p(view2);
                            return;
                        }
                        s(view);
                        return;
                    }
                }
                q();
            }
        }

        /* INFO: Access modifiers changed from: private */
        public void s(View view) {
            if (l() && view == this.f5025e) {
                g1.b.c(this.f5026g, view, k(view));
            }
        }

        /* INFO: Access modifiers changed from: private */
        public void u(Context context) {
            int i8 = TabLayout.this.Q;
            GradientDrawable gradientDrawable = null;
            if (i8 != 0) {
                Drawable b8 = f.a.b(context, i8);
                this.f5030m = b8;
                if (b8 != null && b8.isStateful()) {
                    this.f5030m.setState(getDrawableState());
                }
            } else {
                this.f5030m = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable drawable = gradientDrawable2;
            if (TabLayout.this.f4991p != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList a8 = u1.b.a(TabLayout.this.f4991p);
                if (Build.VERSION.SDK_INT >= 21) {
                    boolean z7 = TabLayout.this.X0;
                    GradientDrawable gradientDrawable4 = gradientDrawable2;
                    if (z7) {
                        gradientDrawable4 = null;
                    }
                    if (!z7) {
                        gradientDrawable = gradientDrawable3;
                    }
                    drawable = new RippleDrawable(a8, gradientDrawable4, gradientDrawable);
                } else {
                    Drawable r8 = y.a.r(gradientDrawable3);
                    y.a.o(r8, a8);
                    drawable = new LayerDrawable(new Drawable[]{gradientDrawable2, r8});
                }
            }
            a0.x0(this, drawable);
            TabLayout.this.invalidate();
        }

        private void w(TextView textView, ImageView imageView) {
            f fVar = this.f5022a;
            CharSequence charSequence = null;
            Drawable mutate = (fVar == null || fVar.f() == null) ? null : y.a.r(this.f5022a.f()).mutate();
            if (mutate != null) {
                y.a.o(mutate, TabLayout.this.f4990n);
                PorterDuff.Mode mode = TabLayout.this.f4994y;
                if (mode != null) {
                    y.a.p(mutate, mode);
                }
            }
            f fVar2 = this.f5022a;
            charSequence = fVar2 != null ? fVar2.i() : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z7 = !TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (z7) {
                    textView.setText(charSequence);
                    if (this.f5022a.f5015g == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int b8 = (!z7 || imageView.getVisibility() != 0) ? 0 : (int) p.b(getContext(), 8);
                if (TabLayout.this.T0) {
                    if (b8 != androidx.core.view.h.a(marginLayoutParams)) {
                        androidx.core.view.h.c(marginLayoutParams, b8);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (b8 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = b8;
                    androidx.core.view.h.c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            f fVar3 = this.f5022a;
            if (fVar3 != null) {
                charSequence = fVar3.f5012d;
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 21 || i8 > 23) {
                if (!z7) {
                }
                b1.a(this, charSequence);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f5030m;
            boolean z7 = false;
            if (drawable != null && drawable.isStateful()) {
                z7 = false | this.f5030m.setState(drawableState);
            }
            if (z7) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public int getContentHeight() {
            View[] viewArr = {this.f5023c, this.f5024d, this.f5027h};
            int i8 = 0;
            int i9 = 0;
            boolean z7 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    i9 = z7 ? Math.min(i9, view.getTop()) : view.getTop();
                    i8 = z7 ? Math.max(i8, view.getBottom()) : view.getBottom();
                    z7 = true;
                }
            }
            return i8 - i9;
        }

        /* INFO: Access modifiers changed from: package-private */
        public int getContentWidth() {
            View[] viewArr = {this.f5023c, this.f5024d, this.f5027h};
            int i8 = 0;
            int i9 = 0;
            boolean z7 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    i9 = z7 ? Math.min(i9, view.getLeft()) : view.getLeft();
                    i8 = z7 ? Math.max(i8, view.getRight()) : view.getRight();
                    z7 = true;
                }
            }
            return i8 - i9;
        }

        public f getTab() {
            return this.f5022a;
        }

        void o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            g1.a aVar = this.f5026g;
            if (aVar != null && aVar.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f5026g.g()));
            }
            f0.c y02 = f0.c.y0(accessibilityNodeInfo);
            y02.a0(c.C0093c.a(0, 1, this.f5022a.g(), 1, false, isSelected()));
            if (isSelected()) {
                y02.Y(false);
                y02.P(c.a.f6461i);
            }
            y02.o0(getResources().getString(j.h_res_0x7f120087));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i8, int i9) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i8);
            int mode = View.MeasureSpec.getMode(i8);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i8 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.K0, Integer.MIN_VALUE);
            }
            super.onMeasure(i8, i9);
            if (this.f5023c != null) {
                float f8 = TabLayout.this.f4995z;
                int i10 = this.f5031n;
                ImageView imageView = this.f5024d;
                boolean z7 = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f5023c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f8 = TabLayout.this.H;
                    }
                } else {
                    i10 = 1;
                }
                float textSize = this.f5023c.getTextSize();
                int lineCount = this.f5023c.getLineCount();
                int d8 = androidx.core.widget.j.d(this.f5023c);
                int i11 = (f8 > textSize ? 1 : (f8 == textSize ? 0 : -1));
                if (i11 != 0 || (d8 >= 0 && i10 != d8)) {
                    if (TabLayout.this.S0 == 1 && i11 > 0 && lineCount == 1 && ((layout = this.f5023c.getLayout()) == null || g(layout, 0, f8) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z7 = false;
                    }
                    if (z7) {
                        this.f5023c.setTextSize(0, f8);
                        this.f5023c.setMaxLines(i10);
                        super.onMeasure(i8, i9);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f5022a == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f5022a.l();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z7) {
            boolean z8 = isSelected() != z7;
            super.setSelected(z7);
            if (z8 && z7 && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f5023c;
            if (textView != null) {
                textView.setSelected(z7);
            }
            ImageView imageView = this.f5024d;
            if (imageView != null) {
                imageView.setSelected(z7);
            }
            View view = this.f5027h;
            if (view != null) {
                view.setSelected(z7);
            }
        }

        void setTab(f fVar) {
            if (fVar != this.f5022a) {
                this.f5022a = fVar;
                t();
            }
        }

        final void t() {
            f fVar = this.f5022a;
            ImageView imageView = null;
            View e8 = fVar != null ? fVar.e() : null;
            if (e8 != null) {
                ViewParent parent = e8.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(e8);
                    }
                    addView(e8);
                }
                this.f5027h = e8;
                TextView textView = this.f5023c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView2 = this.f5024d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f5024d.setImageDrawable(null);
                }
                TextView textView2 = (TextView) e8.findViewById(16908308);
                this.f5028j = textView2;
                if (textView2 != null) {
                    this.f5031n = androidx.core.widget.j.d(textView2);
                }
                imageView = (ImageView) e8.findViewById(16908294);
            } else {
                View view = this.f5027h;
                if (view != null) {
                    removeView(view);
                    this.f5027h = null;
                }
                this.f5028j = null;
            }
            this.f5029l = imageView;
            if (this.f5027h == null) {
                if (this.f5024d == null) {
                    m();
                }
                if (this.f5023c == null) {
                    n();
                    this.f5031n = androidx.core.widget.j.d(this.f5023c);
                }
                androidx.core.widget.j.q(this.f5023c, TabLayout.this.f4988l);
                ColorStateList colorStateList = TabLayout.this.f4989m;
                if (colorStateList != null) {
                    this.f5023c.setTextColor(colorStateList);
                }
                w(this.f5023c, this.f5024d);
                r();
                f(this.f5024d);
                f(this.f5023c);
            } else {
                TextView textView3 = this.f5028j;
                if (!(textView3 == null && this.f5029l == null)) {
                    w(textView3, this.f5029l);
                }
            }
            if (fVar != null && !TextUtils.isEmpty(fVar.f5012d)) {
                setContentDescription(fVar.f5012d);
            }
            setSelected(fVar != null && fVar.j());
        }

        final void v() {
            ImageView imageView;
            setOrientation(!TabLayout.this.T0 ? 1 : 0);
            TextView textView = this.f5028j;
            if (textView == null && this.f5029l == null) {
                textView = this.f5023c;
                imageView = this.f5024d;
            } else {
                imageView = this.f5029l;
            }
            w(textView, imageView);
        }
    }

    /* loaded from: classes.dex */
    public static class i implements d {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.viewpager.widget.b f5035a;

        public i(androidx.viewpager.widget.b bVar) {
            this.f5035a = bVar;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(f fVar) {
            this.f5035a.setCurrentItem(fVar.g());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(f fVar) {
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.M_res_0x7f0403b9);
    }

    /* WARN: Finally extract failed */
    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TabLayout(android.content.Context r12, android.util.AttributeSet r13, int r14) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void E(int i8) {
        h hVar = (h) this.f4978d.getChildAt(i8);
        this.f4978d.removeViewAt(i8);
        if (hVar != null) {
            hVar.o();
            this.f4986h1.a(hVar);
        }
        requestLayout();
    }

    private void L(androidx.viewpager.widget.b bVar, boolean z7, boolean z8) {
        androidx.viewpager.widget.b bVar2 = this.f4979d1;
        if (bVar2 != null) {
            g gVar = this.f4981e1;
            if (gVar != null) {
                bVar2.C(gVar);
            }
            b bVar3 = this.f4982f1;
            if (bVar3 != null) {
                this.f4979d1.B(bVar3);
            }
        }
        c cVar = this.f4975b1;
        if (cVar != null) {
            D(cVar);
            this.f4975b1 = null;
        }
        if (bVar != null) {
            this.f4979d1 = bVar;
            if (this.f4981e1 == null) {
                this.f4981e1 = new g(this);
            }
            this.f4981e1.d();
            bVar.b(this.f4981e1);
            i iVar = new i(bVar);
            this.f4975b1 = iVar;
            c(iVar);
            bVar.getAdapter();
            if (this.f4982f1 == null) {
                this.f4982f1 = new b();
            }
            this.f4982f1.b(z7);
            bVar.a(this.f4982f1);
            I(bVar.getCurrentItem(), 0.0f, true);
        } else {
            this.f4979d1 = null;
            H(null, false);
        }
        this.f4984g1 = z8;
    }

    private void M() {
        int size = this.f4973a.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f4973a.get(i8).s();
        }
    }

    private void N(LinearLayout.LayoutParams layoutParams) {
        float f8;
        if (this.S0 == 1 && this.P0 == 0) {
            layoutParams.width = 0;
            f8 = 1.0f;
        } else {
            layoutParams.width = -2;
            f8 = 0.0f;
        }
        layoutParams.weight = f8;
    }

    private int getDefaultHeight() {
        int size = this.f4973a.size();
        boolean z7 = false;
        int i8 = 0;
        while (true) {
            if (i8 < size) {
                f fVar = this.f4973a.get(i8);
                if (fVar != null && fVar.f() != null && !TextUtils.isEmpty(fVar.i())) {
                    z7 = true;
                    break;
                }
                i8++;
            } else {
                break;
            }
        }
        return (!z7 || this.T0) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i8 = this.L0;
        if (i8 != -1) {
            return i8;
        }
        int i9 = this.S0;
        if (i9 == 0 || i9 == 2) {
            return this.N0;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f4978d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h(c cVar) {
        f z7 = z();
        CharSequence charSequence = cVar.f5036a;
        if (charSequence != null) {
            z7.r(charSequence);
        }
        Drawable drawable = cVar.f5037c;
        if (drawable != null) {
            z7.p(drawable);
        }
        int i8 = cVar.f5038d;
        if (i8 != 0) {
            z7.n(i8);
        }
        if (!TextUtils.isEmpty(cVar.getContentDescription())) {
            z7.m(cVar.getContentDescription());
        }
        e(z7);
    }

    private void i(f fVar) {
        h hVar = fVar.f5017i;
        hVar.setSelected(false);
        hVar.setActivated(false);
        this.f4978d.addView(hVar, fVar.g(), q());
    }

    private void j(View view) {
        if (view instanceof c) {
            h((c) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void k(int i8) {
        if (i8 != -1) {
            if (getWindowToken() == null || !a0.W(this) || this.f4978d.d()) {
                I(i8, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int n8 = n(i8, 0.0f);
            if (scrollX != n8) {
                w();
                this.f4977c1.setIntValues(scrollX, n8);
                this.f4977c1.start();
            }
            this.f4978d.c(i8, this.Q0);
        }
    }

    private void l(int i8) {
        e eVar;
        int i9;
        if (i8 != 0) {
            i9 = 1;
            if (i8 == 1) {
                eVar = this.f4978d;
                eVar.setGravity(i9);
            } else if (i8 != 2) {
                return;
            }
        } else {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        eVar = this.f4978d;
        i9 = 8388611;
        eVar.setGravity(i9);
    }

    private void m() {
        int i8 = this.S0;
        a0.G0(this.f4978d, (i8 == 0 || i8 == 2) ? Math.max(0, this.O0 - this.f4980e) : 0, 0, 0, 0);
        int i9 = this.S0;
        if (i9 == 0) {
            l(this.P0);
        } else if (i9 == 1 || i9 == 2) {
            if (this.P0 == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f4978d.setGravity(1);
        }
        O(true);
    }

    private int n(int i8, float f8) {
        View childAt;
        int i9 = this.S0;
        int i10 = 0;
        if ((i9 != 0 && i9 != 2) || (childAt = this.f4978d.getChildAt(i8)) == null) {
            return 0;
        }
        int i11 = i8 + 1;
        View childAt2 = i11 < this.f4978d.getChildCount() ? this.f4978d.getChildAt(i11) : null;
        int width = childAt.getWidth();
        if (childAt2 != null) {
            i10 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i12 = (int) ((width + i10) * 0.5f * f8);
        return a0.F(this) == 0 ? left + i12 : left - i12;
    }

    private void o(f fVar, int i8) {
        fVar.q(i8);
        this.f4973a.add(i8, fVar);
        int size = this.f4973a.size();
        while (true) {
            i8++;
            if (i8 < size) {
                this.f4973a.get(i8).q(i8);
            } else {
                return;
            }
        }
    }

    private static ColorStateList p(int i8, int i9) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i9, i8});
    }

    private LinearLayout.LayoutParams q() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        N(layoutParams);
        return layoutParams;
    }

    private h s(f fVar) {
        e0.e<h> eVar = this.f4986h1;
        h b8 = eVar != null ? eVar.b() : null;
        if (b8 == null) {
            b8 = new h(getContext());
        }
        b8.setTab(fVar);
        b8.setFocusable(true);
        b8.setMinimumWidth(getTabMinWidth());
        b8.setContentDescription(TextUtils.isEmpty(fVar.f5012d) ? fVar.f5011c : fVar.f5012d);
        return b8;
    }

    private void setSelectedTabView(int i8) {
        int childCount = this.f4978d.getChildCount();
        if (i8 < childCount) {
            int i9 = 0;
            while (i9 < childCount) {
                View childAt = this.f4978d.getChildAt(i9);
                boolean z7 = true;
                childAt.setSelected(i9 == i8);
                if (i9 != i8) {
                    z7 = false;
                }
                childAt.setActivated(z7);
                i9++;
            }
        }
    }

    private void t(f fVar) {
        for (int size = this.f4974a1.size() - 1; size >= 0; size--) {
            this.f4974a1.get(size).c(fVar);
        }
    }

    private void u(f fVar) {
        for (int size = this.f4974a1.size() - 1; size >= 0; size--) {
            this.f4974a1.get(size).b(fVar);
        }
    }

    private void v(f fVar) {
        for (int size = this.f4974a1.size() - 1; size >= 0; size--) {
            this.f4974a1.get(size).a(fVar);
        }
    }

    private void w() {
        if (this.f4977c1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f4977c1 = valueAnimator;
            valueAnimator.setInterpolator(f1.a.f6490b);
            this.f4977c1.setDuration(this.Q0);
            this.f4977c1.addUpdateListener(new a());
        }
    }

    void A() {
        C();
    }

    protected boolean B(f fVar) {
        return f4972j1.a(fVar);
    }

    public void C() {
        for (int childCount = this.f4978d.getChildCount() - 1; childCount >= 0; childCount--) {
            E(childCount);
        }
        Iterator<f> it = this.f4973a.iterator();
        while (it.hasNext()) {
            f next = it.next();
            it.remove();
            next.k();
            B(next);
        }
        this.f4976c = null;
    }

    @Deprecated
    public void D(c cVar) {
        this.f4974a1.remove(cVar);
    }

    public void F(f fVar) {
        G(fVar, true);
    }

    public void G(f fVar, boolean z7) {
        f fVar2 = this.f4976c;
        if (fVar2 != fVar) {
            int g8 = fVar != null ? fVar.g() : -1;
            if (z7) {
                if ((fVar2 == null || fVar2.g() == -1) && g8 != -1) {
                    I(g8, 0.0f, true);
                } else {
                    k(g8);
                }
                if (g8 != -1) {
                    setSelectedTabView(g8);
                }
            }
            this.f4976c = fVar;
            if (fVar2 != null) {
                v(fVar2);
            }
            if (fVar != null) {
                u(fVar);
            }
        } else if (fVar2 != null) {
            t(fVar);
            k(fVar.g());
        }
    }

    void H(androidx.viewpager.widget.a aVar, boolean z7) {
        A();
    }

    public void I(int i8, float f8, boolean z7) {
        J(i8, f8, z7, true);
    }

    public void J(int i8, float f8, boolean z7, boolean z8) {
        int round = Math.round(i8 + f8);
        if (round >= 0 && round < this.f4978d.getChildCount()) {
            if (z8) {
                this.f4978d.f(i8, f8);
            }
            ValueAnimator valueAnimator = this.f4977c1;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f4977c1.cancel();
            }
            scrollTo(i8 < 0 ? 0 : n(i8, f8), 0);
            if (z7) {
                setSelectedTabView(round);
            }
        }
    }

    public void K(androidx.viewpager.widget.b bVar, boolean z7) {
        L(bVar, z7, false);
    }

    void O(boolean z7) {
        for (int i8 = 0; i8 < this.f4978d.getChildCount(); i8++) {
            View childAt = this.f4978d.getChildAt(i8);
            childAt.setMinimumWidth(getTabMinWidth());
            N((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z7) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        j(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i8) {
        j(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }

    @Deprecated
    public void c(c cVar) {
        if (!this.f4974a1.contains(cVar)) {
            this.f4974a1.add(cVar);
        }
    }

    public void d(d dVar) {
        c(dVar);
    }

    public void e(f fVar) {
        g(fVar, this.f4973a.isEmpty());
    }

    public void f(f fVar, int i8, boolean z7) {
        if (fVar.f5016h == this) {
            o(fVar, i8);
            i(fVar);
            if (z7) {
                fVar.l();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public void g(f fVar, boolean z7) {
        f(fVar, this.f4973a.size(), z7);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        f fVar = this.f4976c;
        if (fVar != null) {
            return fVar.g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f4973a.size();
    }

    public int getTabGravity() {
        return this.P0;
    }

    public ColorStateList getTabIconTint() {
        return this.f4990n;
    }

    public int getTabIndicatorAnimationMode() {
        return this.W0;
    }

    public int getTabIndicatorGravity() {
        return this.R0;
    }

    int getTabMaxWidth() {
        return this.K0;
    }

    public int getTabMode() {
        return this.S0;
    }

    public ColorStateList getTabRippleColor() {
        return this.f4991p;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f4992q;
    }

    public ColorStateList getTabTextColors() {
        return this.f4989m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        w1.i.e(this);
        if (this.f4979d1 == null) {
            ViewParent parent = getParent();
            if (parent instanceof androidx.viewpager.widget.b) {
                L((androidx.viewpager.widget.b) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f4984g1) {
            setupWithViewPager(null);
            this.f4984g1 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i8 = 0; i8 < this.f4978d.getChildCount(); i8++) {
            View childAt = this.f4978d.getChildAt(i8);
            if (childAt instanceof h) {
                ((h) childAt).j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f0.c.y0(accessibilityNodeInfo).Z(c.b.a(1, getTabCount(), false, 1));
    }

    /* WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
        if (r0 != 2) goto L_0x008d;
     */
    /* WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L_0x0080;
     */
    /* WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        r4 = true;
     */
    /* WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L_0x0080;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.p.b(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L_0x002e
            if (r1 == 0) goto L_0x001f
            goto L_0x0041
        L_0x001f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L_0x0041
        L_0x002e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L_0x0041
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L_0x0041
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L_0x0041:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L_0x005f
            int r1 = r6.M0
            if (r1 <= 0) goto L_0x0050
            goto L_0x005d
        L_0x0050:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.p.b(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L_0x005d:
            r6.K0 = r1
        L_0x005f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto L_0x00ad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.S0
            if (r0 == 0) goto L_0x0082
            if (r0 == r5) goto L_0x0076
            r1 = 2
            if (r0 == r1) goto L_0x0082
            goto L_0x008d
        L_0x0076:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L_0x008d
        L_0x0080:
            r4 = 1
            goto L_0x008d
        L_0x0082:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L_0x008d
            goto L_0x0080
        L_0x008d:
            if (r4 == 0) goto L_0x00ad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.widget.HorizontalScrollView.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    protected f r() {
        f b8 = f4972j1.b();
        return b8 == null ? new f() : b8;
    }

    @Override // android.view.View
    public void setElevation(float f8) {
        super.setElevation(f8);
        w1.i.d(this, f8);
    }

    public void setInlineLabel(boolean z7) {
        if (this.T0 != z7) {
            this.T0 = z7;
            for (int i8 = 0; i8 < this.f4978d.getChildCount(); i8++) {
                View childAt = this.f4978d.getChildAt(i8);
                if (childAt instanceof h) {
                    ((h) childAt).v();
                }
            }
            m();
        }
    }

    public void setInlineLabelResource(int i8) {
        setInlineLabel(getResources().getBoolean(i8));
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.Z0;
        if (cVar2 != null) {
            D(cVar2);
        }
        this.Z0 = cVar;
        if (cVar != null) {
            c(cVar);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        w();
        this.f4977c1.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i8) {
        setSelectedTabIndicator(i8 != 0 ? f.a.b(getContext(), i8) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f4992q != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f4992q = drawable;
            int i8 = this.V0;
            if (i8 == -1) {
                i8 = drawable.getIntrinsicHeight();
            }
            this.f4978d.g(i8);
        }
    }

    public void setSelectedTabIndicatorColor(int i8) {
        this.f4993x = i8;
        O(false);
    }

    public void setSelectedTabIndicatorGravity(int i8) {
        if (this.R0 != i8) {
            this.R0 = i8;
            a0.j0(this.f4978d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i8) {
        this.V0 = i8;
        this.f4978d.g(i8);
    }

    public void setTabGravity(int i8) {
        if (this.P0 != i8) {
            this.P0 = i8;
            m();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f4990n != colorStateList) {
            this.f4990n = colorStateList;
            M();
        }
    }

    public void setTabIconTintResource(int i8) {
        setTabIconTint(f.a.a(getContext(), i8));
    }

    public void setTabIndicatorAnimationMode(int i8) {
        b bVar;
        this.W0 = i8;
        if (i8 == 0) {
            bVar = new b();
        } else if (i8 == 1) {
            bVar = new a();
        } else {
            throw new IllegalArgumentException(i8 + " is not a valid TabIndicatorAnimationMode");
        }
        this.Y0 = bVar;
    }

    public void setTabIndicatorFullWidth(boolean z7) {
        this.U0 = z7;
        this.f4978d.e();
        a0.j0(this.f4978d);
    }

    public void setTabMode(int i8) {
        if (i8 != this.S0) {
            this.S0 = i8;
            m();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f4991p != colorStateList) {
            this.f4991p = colorStateList;
            for (int i8 = 0; i8 < this.f4978d.getChildCount(); i8++) {
                View childAt = this.f4978d.getChildAt(i8);
                if (childAt instanceof h) {
                    ((h) childAt).u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i8) {
        setTabRippleColor(f.a.a(getContext(), i8));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f4989m != colorStateList) {
            this.f4989m = colorStateList;
            M();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        H(aVar, false);
    }

    public void setUnboundedRipple(boolean z7) {
        if (this.X0 != z7) {
            this.X0 = z7;
            for (int i8 = 0; i8 < this.f4978d.getChildCount(); i8++) {
                View childAt = this.f4978d.getChildAt(i8);
                if (childAt instanceof h) {
                    ((h) childAt).u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i8) {
        setUnboundedRipple(getResources().getBoolean(i8));
    }

    public void setupWithViewPager(androidx.viewpager.widget.b bVar) {
        K(bVar, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public f x(int i8) {
        if (i8 < 0 || i8 >= getTabCount()) {
            return null;
        }
        return this.f4973a.get(i8);
    }

    public boolean y() {
        return this.U0;
    }

    public f z() {
        f r8 = r();
        r8.f5016h = this;
        r8.f5017i = s(r8);
        if (r8.f5018j != -1) {
            r8.f5017i.setId(r8.f5018j);
        }
        return r8;
    }
}

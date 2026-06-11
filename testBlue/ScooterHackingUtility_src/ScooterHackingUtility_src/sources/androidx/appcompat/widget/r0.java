package androidx.appcompat.widget;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.widget.k0;

/* loaded from: classes.dex */
public class r0 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: n  reason: collision with root package name */
    private static final Interpolator f1112n = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    Runnable f1113a;

    /* renamed from: c  reason: collision with root package name */
    private c f1114c;

    /* renamed from: d  reason: collision with root package name */
    k0 f1115d;

    /* renamed from: e  reason: collision with root package name */
    private Spinner f1116e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1117g;

    /* renamed from: h  reason: collision with root package name */
    int f1118h;

    /* renamed from: j  reason: collision with root package name */
    int f1119j;

    /* renamed from: l  reason: collision with root package name */
    private int f1120l;

    /* renamed from: m  reason: collision with root package name */
    private int f1121m;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f1122a;

        a(View view) {
            this.f1122a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            r0.this.smoothScrollTo(this.f1122a.getLeft() - ((r0.this.getWidth() - this.f1122a.getWidth()) / 2), 0);
            r0.this.f1113a = null;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return r0.this.f1115d.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i8) {
            return ((d) r0.this.f1115d.getChildAt(i8)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i8) {
            return i8;
        }

        @Override // android.widget.Adapter
        public View getView(int i8, View view, ViewGroup viewGroup) {
            if (view == null) {
                return r0.this.c((a.c) getItem(i8), true);
            }
            ((d) view).a((a.c) getItem(i8));
            return view;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = r0.this.f1115d.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = r0.this.f1115d.getChildAt(i8);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1126a;

        /* renamed from: c  reason: collision with root package name */
        private a.c f1127c;

        /* renamed from: d  reason: collision with root package name */
        private TextView f1128d;

        /* renamed from: e  reason: collision with root package name */
        private ImageView f1129e;

        /* renamed from: g  reason: collision with root package name */
        private View f1130g;

        /* WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public d(android.content.Context r6, androidx.appcompat.app.a.c r7, boolean r8) {
            /*
                r4 = this;
                androidx.appcompat.widget.r0.this = r5
                int r5 = d.a.d_res_0x7f040009
                r0 = 0
                r4.<init>(r6, r0, r5)
                r1 = 1
                int[] r1 = new int[r1]
                r2 = 16842964(0x10100d4, float:2.3694152E-38)
                r3 = 0
                r1[r3] = r2
                r4.f1126a = r1
                r4.f1127c = r7
                androidx.appcompat.widget.y0 r5 = androidx.appcompat.widget.y0.v(r6, r0, r1, r5, r3)
                boolean r6 = r5.s(r3)
                if (r6 == 0) goto L_0x0026
                android.graphics.drawable.Drawable r6 = r5.g(r3)
                r4.setBackgroundDrawable(r6)
            L_0x0026:
                r5.w()
                if (r8 == 0) goto L_0x0031
                r5 = 8388627(0x800013, float:1.175497E-38)
                r4.setGravity(r5)
            L_0x0031:
                r4.c()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.r0.d.<init>(androidx.appcompat.widget.r0, android.content.Context, androidx.appcompat.app.a$c, boolean):void");
        }

        public void a(a.c cVar) {
            this.f1127c = cVar;
            c();
        }

        public a.c b() {
            return this.f1127c;
        }

        public void c() {
            a.c cVar = this.f1127c;
            View b8 = cVar.b();
            CharSequence charSequence = null;
            if (b8 != null) {
                ViewParent parent = b8.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b8);
                    }
                    addView(b8);
                }
                this.f1130g = b8;
                TextView textView = this.f1128d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1129e;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1129e.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1130g;
            if (view != null) {
                removeView(view);
                this.f1130g = null;
            }
            Drawable c8 = cVar.c();
            CharSequence d8 = cVar.d();
            if (c8 != null) {
                if (this.f1129e == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1129e = appCompatImageView;
                }
                this.f1129e.setImageDrawable(c8);
                this.f1129e.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1129e;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1129e.setImageDrawable(null);
                }
            }
            boolean z7 = !TextUtils.isEmpty(d8);
            if (z7) {
                if (this.f1128d == null) {
                    b0 b0Var = new b0(getContext(), null, d.a.e_res_0x7f04000a);
                    b0Var.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    b0Var.setLayoutParams(layoutParams2);
                    addView(b0Var);
                    this.f1128d = b0Var;
                }
                this.f1128d.setText(d8);
                this.f1128d.setVisibility(0);
            } else {
                TextView textView2 = this.f1128d;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1128d.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1129e;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            if (!z7) {
                charSequence = cVar.a();
            }
            b1.a(this, charSequence);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i8, int i9) {
            super.onMeasure(i8, i9);
            if (r0.this.f1118h > 0) {
                int measuredWidth = getMeasuredWidth();
                int i10 = r0.this.f1118h;
                if (measuredWidth > i10) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z7) {
            boolean z8 = isSelected() != z7;
            super.setSelected(z7);
            if (z8 && z7) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        y yVar = new y(getContext(), null, d.a.h_res_0x7f04000e);
        yVar.setLayoutParams(new k0.a(-2, -1));
        yVar.setOnItemSelectedListener(this);
        return yVar;
    }

    private boolean d() {
        Spinner spinner = this.f1116e;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (!d()) {
            if (this.f1116e == null) {
                this.f1116e = b();
            }
            removeView(this.f1115d);
            addView(this.f1116e, new ViewGroup.LayoutParams(-2, -1));
            if (this.f1116e.getAdapter() == null) {
                this.f1116e.setAdapter((SpinnerAdapter) new b());
            }
            Runnable runnable = this.f1113a;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f1113a = null;
            }
            this.f1116e.setSelection(this.f1121m);
        }
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1116e);
        addView(this.f1115d, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1116e.getSelectedItemPosition());
        return false;
    }

    public void a(int i8) {
        View childAt = this.f1115d.getChildAt(i8);
        Runnable runnable = this.f1113a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1113a = aVar;
        post(aVar);
    }

    d c(a.c cVar, boolean z7) {
        d dVar = new d(getContext(), cVar, z7);
        if (z7) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1120l));
        } else {
            dVar.setFocusable(true);
            if (this.f1114c == null) {
                this.f1114c = new c();
            }
            dVar.setOnClickListener(this.f1114c);
        }
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1113a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i.a b8 = i.a.b(getContext());
        setContentHeight(b8.f());
        this.f1119j = b8.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1113a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
        ((d) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        int i10;
        int mode = View.MeasureSpec.getMode(i8);
        boolean z7 = true;
        boolean z8 = mode == 1073741824;
        setFillViewport(z8);
        int childCount = this.f1115d.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            i10 = -1;
        } else {
            if (childCount > 2) {
                this.f1118h = (int) (View.MeasureSpec.getSize(i8) * 0.4f);
            } else {
                this.f1118h = View.MeasureSpec.getSize(i8) / 2;
            }
            i10 = Math.min(this.f1118h, this.f1119j);
        }
        this.f1118h = i10;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1120l, 1073741824);
        if (z8 || !this.f1117g) {
            z7 = false;
        }
        if (z7) {
            this.f1115d.measure(0, makeMeasureSpec);
            if (this.f1115d.getMeasuredWidth() > View.MeasureSpec.getSize(i8)) {
                e();
                int measuredWidth = getMeasuredWidth();
                super.onMeasure(i8, makeMeasureSpec);
                int measuredWidth2 = getMeasuredWidth();
                if (z8 && measuredWidth != measuredWidth2) {
                    setTabSelected(this.f1121m);
                    return;
                }
            }
        }
        f();
        int measuredWidth3 = getMeasuredWidth();
        super.onMeasure(i8, makeMeasureSpec);
        int measuredWidth22 = getMeasuredWidth();
        if (z8) {
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z7) {
        this.f1117g = z7;
    }

    public void setContentHeight(int i8) {
        this.f1120l = i8;
        requestLayout();
    }

    public void setTabSelected(int i8) {
        this.f1121m = i8;
        int childCount = this.f1115d.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = this.f1115d.getChildAt(i9);
            boolean z7 = i9 == i8;
            childAt.setSelected(z7);
            if (z7) {
                a(i8);
            }
            i9++;
        }
        Spinner spinner = this.f1116e;
        if (spinner != null && i8 >= 0) {
            spinner.setSelection(i8);
        }
    }
}

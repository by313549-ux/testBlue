package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.view.a0;
import androidx.core.widget.i;
import d.j;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class l0 implements j.e {
    private static Method Z0;

    /* renamed from: a1  reason: collision with root package name */
    private static Method f1050a1;

    /* renamed from: b1  reason: collision with root package name */
    private static Method f1051b1;
    private View H;
    private DataSetObserver K0;
    private View L0;
    private Drawable M0;
    private AdapterView.OnItemClickListener N0;
    private AdapterView.OnItemSelectedListener O0;
    final g P0;
    private int Q;
    private final f Q0;
    private final e R0;
    private final c S0;
    private Runnable T0;
    final Handler U0;
    private final Rect V0;
    private Rect W0;
    private boolean X0;
    PopupWindow Y0;

    /* renamed from: a  reason: collision with root package name */
    private Context f1052a;

    /* renamed from: c  reason: collision with root package name */
    private ListAdapter f1053c;

    /* renamed from: d  reason: collision with root package name */
    h0 f1054d;

    /* renamed from: e  reason: collision with root package name */
    private int f1055e;

    /* renamed from: g  reason: collision with root package name */
    private int f1056g;

    /* renamed from: h  reason: collision with root package name */
    private int f1057h;

    /* renamed from: j  reason: collision with root package name */
    private int f1058j;

    /* renamed from: l  reason: collision with root package name */
    private int f1059l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1060m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1061n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f1062p;

    /* renamed from: q  reason: collision with root package name */
    private int f1063q;

    /* renamed from: x  reason: collision with root package name */
    private boolean f1064x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f1065y;

    /* renamed from: z  reason: collision with root package name */
    int f1066z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View t8 = l0.this.t();
            if (t8 != null && t8.getWindowToken() != null) {
                l0.this.g();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
            h0 h0Var;
            if (i8 != -1 && (h0Var = l0.this.f1054d) != null) {
                h0Var.setListSelectionHidden(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.this.r();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends DataSetObserver {
        d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (l0.this.b()) {
                l0.this.g();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            l0.this.dismiss();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements AbsListView.OnScrollListener {
        e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i8) {
            if (i8 == 1 && !l0.this.A() && l0.this.Y0.getContentView() != null) {
                l0 l0Var = l0.this;
                l0Var.U0.removeCallbacks(l0Var.P0);
                l0.this.P0.run();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x7 = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = l0.this.Y0) != null && popupWindow.isShowing() && x7 >= 0 && x7 < l0.this.Y0.getWidth() && y7 >= 0 && y7 < l0.this.Y0.getHeight()) {
                l0 l0Var = l0.this;
                l0Var.U0.postDelayed(l0Var.P0, 250L);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                l0 l0Var2 = l0.this;
                l0Var2.U0.removeCallbacks(l0Var2.P0);
                return false;
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = l0.this.f1054d;
            if (h0Var != null && a0.V(h0Var) && l0.this.f1054d.getCount() > l0.this.f1054d.getChildCount()) {
                int childCount = l0.this.f1054d.getChildCount();
                l0 l0Var = l0.this;
                if (childCount <= l0Var.f1066z) {
                    l0Var.Y0.setInputMethodMode(2);
                    l0.this.g();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                Z0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1051b1 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1050a1 = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public l0(Context context) {
        this(context, null, d.a.E_res_0x7f040288);
    }

    public l0(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public l0(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f1055e = -2;
        this.f1056g = -2;
        this.f1059l = 1002;
        this.f1063q = 0;
        this.f1064x = false;
        this.f1065y = false;
        this.f1066z = Integer.MAX_VALUE;
        this.Q = 0;
        this.P0 = new g();
        this.Q0 = new f();
        this.R0 = new e();
        this.S0 = new c();
        this.V0 = new Rect();
        this.f1052a = context;
        this.U0 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f5520l1, i8, i9);
        this.f1057h = obtainStyledAttributes.getDimensionPixelOffset(j.f5525m1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(j.f5530n1, 0);
        this.f1058j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1060m = true;
        }
        obtainStyledAttributes.recycle();
        r rVar = new r(context, attributeSet, i8, i9);
        this.Y0 = rVar;
        rVar.setInputMethodMode(1);
    }

    private void C() {
        View view = this.H;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.H);
            }
        }
    }

    private void N(boolean z7) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = Z0;
            if (method != null) {
                try {
                    method.invoke(this.Y0, Boolean.valueOf(z7));
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.Y0.setIsClippedToScreen(z7);
        }
    }

    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:50:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int q() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.l0.q():int");
    }

    private int u(View view, int i8, boolean z7) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.Y0.getMaxAvailableHeight(view, i8, z7);
        }
        Method method = f1050a1;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.Y0, view, Integer.valueOf(i8), Boolean.valueOf(z7))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.Y0.getMaxAvailableHeight(view, i8);
    }

    public boolean A() {
        return this.Y0.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.X0;
    }

    public void D(View view) {
        this.L0 = view;
    }

    public void E(int i8) {
        this.Y0.setAnimationStyle(i8);
    }

    public void F(int i8) {
        Drawable background = this.Y0.getBackground();
        if (background != null) {
            background.getPadding(this.V0);
            Rect rect = this.V0;
            this.f1056g = rect.left + rect.right + i8;
            return;
        }
        Q(i8);
    }

    public void G(int i8) {
        this.f1063q = i8;
    }

    public void H(Rect rect) {
        this.W0 = rect != null ? new Rect(rect) : null;
    }

    public void I(int i8) {
        this.Y0.setInputMethodMode(i8);
    }

    public void J(boolean z7) {
        this.X0 = z7;
        this.Y0.setFocusable(z7);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.Y0.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.N0 = onItemClickListener;
    }

    public void M(boolean z7) {
        this.f1062p = true;
        this.f1061n = z7;
    }

    public void O(int i8) {
        this.Q = i8;
    }

    public void P(int i8) {
        h0 h0Var = this.f1054d;
        if (b() && h0Var != null) {
            h0Var.setListSelectionHidden(false);
            h0Var.setSelection(i8);
            if (h0Var.getChoiceMode() != 0) {
                h0Var.setItemChecked(i8, true);
            }
        }
    }

    public void Q(int i8) {
        this.f1056g = i8;
    }

    @Override // j.e
    public boolean b() {
        return this.Y0.isShowing();
    }

    public void c(Drawable drawable) {
        this.Y0.setBackgroundDrawable(drawable);
    }

    public void d(int i8) {
        this.f1057h = i8;
    }

    @Override // j.e
    public void dismiss() {
        this.Y0.dismiss();
        C();
        this.Y0.setContentView(null);
        this.f1054d = null;
        this.U0.removeCallbacks(this.P0);
    }

    public int e() {
        return this.f1057h;
    }

    @Override // j.e
    public void g() {
        int q8 = q();
        boolean A = A();
        i.b(this.Y0, this.f1059l);
        boolean z7 = true;
        if (!this.Y0.isShowing()) {
            int i8 = this.f1056g;
            if (i8 == -1) {
                i8 = -1;
            } else if (i8 == -2) {
                i8 = t().getWidth();
            }
            int i9 = this.f1055e;
            if (i9 == -1) {
                q8 = -1;
            } else if (i9 != -2) {
                q8 = i9;
            }
            this.Y0.setWidth(i8);
            this.Y0.setHeight(q8);
            N(true);
            this.Y0.setOutsideTouchable(!this.f1065y && !this.f1064x);
            this.Y0.setTouchInterceptor(this.Q0);
            if (this.f1062p) {
                i.a(this.Y0, this.f1061n);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = f1051b1;
                if (method != null) {
                    try {
                        method.invoke(this.Y0, this.W0);
                    } catch (Exception e8) {
                        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e8);
                    }
                }
            } else {
                this.Y0.setEpicenterBounds(this.W0);
            }
            i.c(this.Y0, t(), this.f1057h, this.f1058j, this.f1063q);
            this.f1054d.setSelection(-1);
            if (!this.X0 || this.f1054d.isInTouchMode()) {
                r();
            }
            if (!this.X0) {
                this.U0.post(this.S0);
            }
        } else if (a0.V(t())) {
            int i10 = this.f1056g;
            if (i10 == -1) {
                i10 = -1;
            } else if (i10 == -2) {
                i10 = t().getWidth();
            }
            int i11 = this.f1055e;
            if (i11 == -1) {
                if (!A) {
                    q8 = -1;
                }
                if (A) {
                    this.Y0.setWidth(this.f1056g == -1 ? -1 : 0);
                    this.Y0.setHeight(0);
                } else {
                    this.Y0.setWidth(this.f1056g == -1 ? -1 : 0);
                    this.Y0.setHeight(-1);
                }
            } else if (i11 != -2) {
                q8 = i11;
            }
            PopupWindow popupWindow = this.Y0;
            if (this.f1065y || this.f1064x) {
                z7 = false;
            }
            popupWindow.setOutsideTouchable(z7);
            this.Y0.update(t(), this.f1057h, this.f1058j, i10 < 0 ? -1 : i10, q8 < 0 ? -1 : q8);
        }
    }

    public int h() {
        if (!this.f1060m) {
            return 0;
        }
        return this.f1058j;
    }

    public Drawable j() {
        return this.Y0.getBackground();
    }

    @Override // j.e
    public ListView l() {
        return this.f1054d;
    }

    public void n(int i8) {
        this.f1058j = i8;
        this.f1060m = true;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.K0;
        if (dataSetObserver == null) {
            this.K0 = new d();
        } else {
            ListAdapter listAdapter2 = this.f1053c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1053c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.K0);
        }
        h0 h0Var = this.f1054d;
        if (h0Var != null) {
            h0Var.setAdapter(this.f1053c);
        }
    }

    public void r() {
        h0 h0Var = this.f1054d;
        if (h0Var != null) {
            h0Var.setListSelectionHidden(true);
            h0Var.requestLayout();
        }
    }

    h0 s(Context context, boolean z7) {
        return new h0(context, z7);
    }

    public View t() {
        return this.L0;
    }

    public Object v() {
        if (!b()) {
            return null;
        }
        return this.f1054d.getSelectedItem();
    }

    public long w() {
        if (!b()) {
            return Long.MIN_VALUE;
        }
        return this.f1054d.getSelectedItemId();
    }

    public int x() {
        if (!b()) {
            return -1;
        }
        return this.f1054d.getSelectedItemPosition();
    }

    public View y() {
        if (!b()) {
            return null;
        }
        return this.f1054d.getSelectedView();
    }

    public int z() {
        return this.f1056g;
    }
}

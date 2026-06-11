package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.d;
import androidx.appcompat.widget.l0;
import com.google.android.material.internal.e;
import com.google.android.material.internal.j;
import e1.b;
import e1.k;
import e1.l;

/* loaded from: classes.dex */
public class g extends d {

    /* renamed from: g  reason: collision with root package name */
    private final l0 f5172g;

    /* renamed from: h  reason: collision with root package name */
    private final AccessibilityManager f5173h;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f5174j;

    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
            g gVar = g.this;
            g.this.f(i8 < 0 ? gVar.f5172g.v() : gVar.getAdapter().getItem(i8));
            AdapterView.OnItemClickListener onItemClickListener = g.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i8 < 0) {
                    view = g.this.f5172g.y();
                    i8 = g.this.f5172g.x();
                    j8 = g.this.f5172g.w();
                }
                onItemClickListener.onItemClick(g.this.f5172g.l(), view, i8, j8);
            }
            g.this.f5172g.dismiss();
        }
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.f5996c);
    }

    public g(Context context, AttributeSet attributeSet, int i8) {
        super(y1.a.c(context, attributeSet, i8, 0), attributeSet, i8);
        this.f5174j = new Rect();
        Context context2 = getContext();
        TypedArray h8 = j.h(context2, attributeSet, l.H2, i8, k.f6044f, new int[0]);
        int i9 = l.I2;
        if (h8.hasValue(i9) && h8.getInt(i9, 0) == 0) {
            setKeyListener(null);
        }
        this.f5173h = (AccessibilityManager) context2.getSystemService("accessibility");
        l0 l0Var = new l0(context2);
        this.f5172g = l0Var;
        l0Var.J(true);
        l0Var.D(this);
        l0Var.I(2);
        l0Var.o(getAdapter());
        l0Var.L(new a());
        h8.recycle();
    }

    private TextInputLayout d() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private int e() {
        ListAdapter adapter = getAdapter();
        TextInputLayout d8 = d();
        int i8 = 0;
        if (adapter == null || d8 == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f5172g.x()) + 15);
        View view = null;
        int i9 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = adapter.getView(max, view, d8);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i9 = Math.max(i9, view.getMeasuredWidth());
        }
        Drawable j8 = this.f5172g.j();
        if (j8 != null) {
            j8.getPadding(this.f5174j);
            Rect rect = this.f5174j;
            i9 += rect.left + rect.right;
        }
        return i9 + d8.getEndIconView().getMeasuredWidth();
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Multi-variable type inference failed */
    public <T extends ListAdapter & Filterable> void f(Object obj) {
        if (Build.VERSION.SDK_INT >= 17) {
            setText(convertSelectionToString(obj), false);
            return;
        }
        ListAdapter adapter = getAdapter();
        setAdapter(null);
        setText(convertSelectionToString(obj));
        setAdapter(adapter);
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout d8 = d();
        return (d8 == null || !d8.P()) ? super.getHint() : d8.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout d8 = d();
        if (d8 != null && d8.P() && super.getHint() == null && e.a()) {
            setHint("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (View.MeasureSpec.getMode(i8) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), e()), View.MeasureSpec.getSize(i8)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t8) {
        super.setAdapter(t8);
        this.f5172g.o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f5173h;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f5172g.g();
        }
    }
}

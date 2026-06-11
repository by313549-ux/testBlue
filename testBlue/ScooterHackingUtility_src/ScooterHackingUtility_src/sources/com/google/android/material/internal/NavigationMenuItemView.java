package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.k0;
import androidx.core.view.a0;
import androidx.core.widget.j;
import e1.d;
import e1.e;
import e1.f;
import e1.h;
import f0.c;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends d implements k.a {
    private static final int[] Y0 = {16842912};
    private int O0;
    private boolean P0;
    boolean Q0;
    private final CheckedTextView R0;
    private FrameLayout S0;
    private g T0;
    private ColorStateList U0;
    private boolean V0;
    private Drawable W0;
    private final androidx.core.view.a X0;

    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, c cVar) {
            super.g(view, cVar);
            cVar.V(NavigationMenuItemView.this.Q0);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        a aVar = new a();
        this.X0 = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(h.c_res_0x7f0d0037, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(d.e_res_0x7f07007d));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(f.e_res_0x7f0a00e8);
        this.R0 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        a0.t0(checkedTextView, aVar);
    }

    private void B() {
        int i8;
        k0.a aVar;
        if (D()) {
            this.R0.setVisibility(8);
            FrameLayout frameLayout = this.S0;
            if (frameLayout != null) {
                aVar = (k0.a) frameLayout.getLayoutParams();
                i8 = -1;
            } else {
                return;
            }
        } else {
            this.R0.setVisibility(0);
            FrameLayout frameLayout2 = this.S0;
            if (frameLayout2 != null) {
                aVar = (k0.a) frameLayout2.getLayoutParams();
                i8 = -2;
            } else {
                return;
            }
        }
        ((LinearLayout.LayoutParams) aVar).width = i8;
        this.S0.setLayoutParams(aVar);
    }

    private StateListDrawable C() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(d.a.f5440w, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(Y0, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean D() {
        return this.T0.getTitle() == null && this.T0.getIcon() == null && this.T0.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.S0 == null) {
                this.S0 = (FrameLayout) ((ViewStub) findViewById(f.d_res_0x7f0a00e7)).inflate();
            }
            this.S0.removeAllViews();
            this.S0.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i8) {
        this.T0 = gVar;
        if (gVar.getItemId() > 0) {
            setId(gVar.getItemId());
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            a0.x0(this, C());
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.getTitle());
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.getContentDescription());
        b1.a(this, gVar.getTooltipText());
        B();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.T0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i8 + 1);
        g gVar = this.T0;
        if (gVar != null && gVar.isCheckable() && this.T0.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, Y0);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z7) {
        refreshDrawableState();
        if (this.Q0 != z7) {
            this.Q0 = z7;
            this.X0.l(this.R0, 2048);
        }
    }

    public void setChecked(boolean z7) {
        refreshDrawableState();
        this.R0.setChecked(z7);
    }

    public void setHorizontalPadding(int i8) {
        setPadding(i8, getPaddingTop(), i8, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.V0) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = y.a.r(drawable).mutate();
                y.a.o(drawable, this.U0);
            }
            int i8 = this.O0;
            drawable.setBounds(0, 0, i8, i8);
        } else if (this.P0) {
            if (this.W0 == null) {
                Drawable e8 = w.h.e(getResources(), e.g_res_0x7f0800a3, getContext().getTheme());
                this.W0 = e8;
                if (e8 != null) {
                    int i9 = this.O0;
                    e8.setBounds(0, 0, i9, i9);
                }
            }
            drawable = this.W0;
        }
        j.l(this.R0, drawable, null, null, null);
    }

    public void setIconPadding(int i8) {
        this.R0.setCompoundDrawablePadding(i8);
    }

    public void setIconSize(int i8) {
        this.O0 = i8;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.U0 = colorStateList;
        this.V0 = colorStateList != null;
        g gVar = this.T0;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i8) {
        this.R0.setMaxLines(i8);
    }

    public void setNeedsEmptyIcon(boolean z7) {
        this.P0 = z7;
    }

    public void setTextAppearance(int i8) {
        j.q(this.R0, i8);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.R0.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.R0.setText(charSequence);
    }
}

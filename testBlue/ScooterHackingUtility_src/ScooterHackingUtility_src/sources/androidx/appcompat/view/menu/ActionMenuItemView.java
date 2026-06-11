package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.j0;
import d.j;

/* loaded from: classes.dex */
public class ActionMenuItemView extends b0 implements k.a, View.OnClickListener, ActionMenuView.a {
    private int H;
    private int Q;

    /* renamed from: j  reason: collision with root package name */
    g f524j;

    /* renamed from: l  reason: collision with root package name */
    private CharSequence f525l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f526m;

    /* renamed from: n  reason: collision with root package name */
    e.b f527n;

    /* renamed from: p  reason: collision with root package name */
    private j0 f528p;

    /* renamed from: q  reason: collision with root package name */
    b f529q;

    /* renamed from: x  reason: collision with root package name */
    private boolean f530x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f531y;

    /* renamed from: z  reason: collision with root package name */
    private int f532z;

    /* loaded from: classes.dex */
    private class a extends j0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.j0
        public j.e b() {
            b bVar = ActionMenuItemView.this.f529q;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.j0
        protected boolean c() {
            j.e b8;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            e.b bVar = actionMenuItemView.f527n;
            return bVar != null && bVar.a(actionMenuItemView.f524j) && (b8 = b()) != null && b8.b();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract j.e a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        Resources resources = context.getResources();
        this.f530x = g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f5568v, i8, 0);
        this.f532z = obtainStyledAttributes.getDimensionPixelSize(j.f5573w, 0);
        obtainStyledAttributes.recycle();
        this.Q = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.H = -1;
        setSaveEnabled(false);
    }

    private boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i8 = configuration.screenWidthDp;
        return i8 >= 480 || (i8 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    private void h() {
        boolean z7 = true;
        boolean z8 = !TextUtils.isEmpty(this.f525l);
        if (this.f526m != null && (!this.f524j.B() || (!this.f530x && !this.f531y))) {
            z7 = false;
        }
        boolean z9 = z8 & z7;
        CharSequence charSequence = null;
        setText(z9 ? this.f525l : null);
        CharSequence contentDescription = this.f524j.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            contentDescription = z9 ? null : this.f524j.getTitle();
        }
        setContentDescription(contentDescription);
        CharSequence tooltipText = this.f524j.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z9) {
                charSequence = this.f524j.getTitle();
            }
            b1.a(this, charSequence);
            return;
        }
        b1.a(this, tooltipText);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return f();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return f() && this.f524j.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i8) {
        this.f524j = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.i(this));
        setId(gVar.getItemId());
        setVisibility(gVar.isVisible() ? 0 : 8);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.f528p == null) {
            this.f528p = new a();
        }
    }

    public boolean f() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f524j;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.b bVar = this.f527n;
        if (bVar != null) {
            bVar.a(this.f524j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f530x = g();
        h();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.b0, android.widget.TextView, android.view.View
    public void onMeasure(int i8, int i9) {
        int i10;
        boolean f8 = f();
        if (f8 && (i10 = this.H) >= 0) {
            super.setPadding(i10, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i8, i9);
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f532z) : this.f532z;
        if (mode != 1073741824 && this.f532z > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i9);
        }
        if (!f8 && this.f526m != null) {
            super.setPadding((getMeasuredWidth() - this.f526m.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        j0 j0Var;
        if (!this.f524j.hasSubMenu() || (j0Var = this.f528p) == null || !j0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z7) {
    }

    public void setChecked(boolean z7) {
    }

    public void setExpandedFormat(boolean z7) {
        if (this.f531y != z7) {
            this.f531y = z7;
            g gVar = this.f524j;
            if (gVar != null) {
                gVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f526m = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i8 = this.Q;
            if (intrinsicWidth > i8) {
                intrinsicHeight = (int) (intrinsicHeight * (i8 / intrinsicWidth));
                intrinsicWidth = i8;
            }
            if (intrinsicHeight > i8) {
                intrinsicWidth = (int) (intrinsicWidth * (i8 / intrinsicHeight));
            } else {
                i8 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i8);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(e.b bVar) {
        this.f527n = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i8, int i9, int i10, int i11) {
        this.H = i8;
        super.setPadding(i8, i9, i10, i11);
    }

    public void setPopupCallback(b bVar) {
        this.f529q = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f525l = charSequence;
        h();
    }
}

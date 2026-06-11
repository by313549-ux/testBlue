package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.y0;
import androidx.core.view.a0;
import d.a;
import d.f;
import d.g;
import d.j;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {
    private LayoutInflater H;
    private boolean Q;

    /* renamed from: a  reason: collision with root package name */
    private g f537a;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f538c;

    /* renamed from: d  reason: collision with root package name */
    private RadioButton f539d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f540e;

    /* renamed from: g  reason: collision with root package name */
    private CheckBox f541g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f542h;

    /* renamed from: j  reason: collision with root package name */
    private ImageView f543j;

    /* renamed from: l  reason: collision with root package name */
    private ImageView f544l;

    /* renamed from: m  reason: collision with root package name */
    private LinearLayout f545m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f546n;

    /* renamed from: p  reason: collision with root package name */
    private int f547p;

    /* renamed from: q  reason: collision with root package name */
    private Context f548q;

    /* renamed from: x  reason: collision with root package name */
    private boolean f549x;

    /* renamed from: y  reason: collision with root package name */
    private Drawable f550y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f551z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.D_res_0x7f040287);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet);
        y0 v7 = y0.v(getContext(), attributeSet, j.T1, i8, 0);
        this.f546n = v7.g(j.V1);
        this.f547p = v7.n(j.U1, -1);
        this.f549x = v7.a(j.W1, false);
        this.f548q = context;
        this.f550y = v7.g(j.X1);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, a.A_res_0x7f040163, 0);
        this.f551z = obtainStyledAttributes.hasValue(0);
        v7.w();
        obtainStyledAttributes.recycle();
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i8) {
        LinearLayout linearLayout = this.f545m;
        if (linearLayout != null) {
            linearLayout.addView(view, i8);
        } else {
            addView(view, i8);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(g.h_res_0x7f0d000e, (ViewGroup) this, false);
        this.f541g = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(g.i_res_0x7f0d000f, (ViewGroup) this, false);
        this.f538c = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(g.k_res_0x7f0d0011, (ViewGroup) this, false);
        this.f539d = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.H == null) {
            this.H = LayoutInflater.from(getContext());
        }
        return this.H;
    }

    private void setSubMenuArrowVisible(boolean z7) {
        ImageView imageView = this.f543j;
        if (imageView != null) {
            imageView.setVisibility(z7 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f544l;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f544l.getLayoutParams();
            rect.top += this.f544l.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i8) {
        this.f537a = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f537a;
    }

    public void h(boolean z7, char c8) {
        int i8 = (!z7 || !this.f537a.A()) ? 8 : 0;
        if (i8 == 0) {
            this.f542h.setText(this.f537a.h());
        }
        if (this.f542h.getVisibility() != i8) {
            this.f542h.setVisibility(i8);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        a0.x0(this, this.f546n);
        TextView textView = (TextView) findViewById(f.M_res_0x7f0a02e8);
        this.f540e = textView;
        int i8 = this.f547p;
        if (i8 != -1) {
            textView.setTextAppearance(this.f548q, i8);
        }
        this.f542h = (TextView) findViewById(f.F_res_0x7f0a0269);
        ImageView imageView = (ImageView) findViewById(f.I_res_0x7f0a0298);
        this.f543j = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f550y);
        }
        this.f544l = (ImageView) findViewById(f.r_res_0x7f0a0137);
        this.f545m = (LinearLayout) findViewById(f.l_res_0x7f0a00c9);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        if (this.f538c != null && this.f549x) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f538c.getLayoutParams();
            int i10 = layoutParams.height;
            if (i10 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i10;
            }
        }
        super.onMeasure(i8, i9);
    }

    public void setCheckable(boolean z7) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z7 || this.f539d != null || this.f541g != null) {
            if (this.f537a.m()) {
                if (this.f539d == null) {
                    g();
                }
                compoundButton2 = this.f539d;
                compoundButton = this.f541g;
            } else {
                if (this.f541g == null) {
                    c();
                }
                compoundButton2 = this.f541g;
                compoundButton = this.f539d;
            }
            if (z7) {
                compoundButton2.setChecked(this.f537a.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f541g;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f539d;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z7) {
        CompoundButton compoundButton;
        if (this.f537a.m()) {
            if (this.f539d == null) {
                g();
            }
            compoundButton = this.f539d;
        } else {
            if (this.f541g == null) {
                c();
            }
            compoundButton = this.f541g;
        }
        compoundButton.setChecked(z7);
    }

    public void setForceShowIcon(boolean z7) {
        this.Q = z7;
        this.f549x = z7;
    }

    public void setGroupDividerEnabled(boolean z7) {
        ImageView imageView = this.f544l;
        if (imageView != null) {
            imageView.setVisibility((this.f551z || !z7) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z7 = this.f537a.z() || this.Q;
        if (z7 || this.f549x) {
            ImageView imageView = this.f538c;
            if (imageView != null || drawable != null || this.f549x) {
                if (imageView == null) {
                    f();
                }
                if (drawable != null || this.f549x) {
                    ImageView imageView2 = this.f538c;
                    if (!z7) {
                        drawable = null;
                    }
                    imageView2.setImageDrawable(drawable);
                    if (this.f538c.getVisibility() != 0) {
                        this.f538c.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f538c.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView;
        int i8;
        if (charSequence != null) {
            this.f540e.setText(charSequence);
            if (this.f540e.getVisibility() != 0) {
                textView = this.f540e;
                i8 = 0;
            } else {
                return;
            }
        } else {
            i8 = 8;
            if (this.f540e.getVisibility() != 8) {
                textView = this.f540e;
            } else {
                return;
            }
        }
        textView.setVisibility(i8);
    }
}

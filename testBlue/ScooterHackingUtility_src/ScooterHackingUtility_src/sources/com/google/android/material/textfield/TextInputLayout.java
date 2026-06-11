package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.g0;
import androidx.core.view.a0;
import com.google.android.material.internal.CheckableImageButton;
import e1.j;
import e1.k;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v0.o;
import w1.m;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: d2  reason: collision with root package name */
    private static final int f5041d2 = k.f6050l;
    private ColorStateList A1;
    private boolean B1;
    private PorterDuff.Mode C1;
    private boolean D1;
    private Drawable E1;
    private int F1;
    private Drawable G1;
    private CharSequence H;
    private View.OnLongClickListener H1;
    private View.OnLongClickListener I1;
    private final CheckableImageButton J1;
    private TextView K0;
    private ColorStateList K1;
    private ColorStateList L0;
    private ColorStateList L1;
    private int M0;
    private ColorStateList M1;
    private v0.d N0;
    private int N1;
    private v0.d O0;
    private int O1;
    private ColorStateList P0;
    private int P1;
    private boolean Q;
    private ColorStateList Q0;
    private ColorStateList Q1;
    private CharSequence R0;
    private int R1;
    private final TextView S0;
    private int S1;
    private CharSequence T0;
    private int T1;
    private final TextView U0;
    private int U1;
    private boolean V0;
    private int V1;
    private CharSequence W0;
    private boolean W1;
    private boolean X0;
    final com.google.android.material.internal.a X1;
    private w1.h Y0;
    private boolean Y1;
    private w1.h Z0;
    private boolean Z1;

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f5042a;

    /* renamed from: a1  reason: collision with root package name */
    private m f5043a1;

    /* renamed from: a2  reason: collision with root package name */
    private ValueAnimator f5044a2;

    /* renamed from: b1  reason: collision with root package name */
    private final int f5045b1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f5046b2;

    /* renamed from: c  reason: collision with root package name */
    private final LinearLayout f5047c;

    /* renamed from: c1  reason: collision with root package name */
    private int f5048c1;

    /* renamed from: c2  reason: collision with root package name */
    private boolean f5049c2;

    /* renamed from: d  reason: collision with root package name */
    private final LinearLayout f5050d;

    /* renamed from: d1  reason: collision with root package name */
    private int f5051d1;

    /* renamed from: e  reason: collision with root package name */
    private final FrameLayout f5052e;

    /* renamed from: e1  reason: collision with root package name */
    private int f5053e1;

    /* renamed from: f1  reason: collision with root package name */
    private int f5054f1;

    /* renamed from: g  reason: collision with root package name */
    EditText f5055g;

    /* renamed from: g1  reason: collision with root package name */
    private int f5056g1;

    /* renamed from: h  reason: collision with root package name */
    private CharSequence f5057h;

    /* renamed from: h1  reason: collision with root package name */
    private int f5058h1;

    /* renamed from: i1  reason: collision with root package name */
    private int f5059i1;

    /* renamed from: j  reason: collision with root package name */
    private int f5060j;

    /* renamed from: j1  reason: collision with root package name */
    private final Rect f5061j1;

    /* renamed from: k1  reason: collision with root package name */
    private final Rect f5062k1;

    /* renamed from: l  reason: collision with root package name */
    private int f5063l;

    /* renamed from: l1  reason: collision with root package name */
    private final RectF f5064l1;

    /* renamed from: m  reason: collision with root package name */
    private final f f5065m;

    /* renamed from: m1  reason: collision with root package name */
    private Typeface f5066m1;

    /* renamed from: n  reason: collision with root package name */
    boolean f5067n;

    /* renamed from: n1  reason: collision with root package name */
    private final CheckableImageButton f5068n1;

    /* renamed from: o1  reason: collision with root package name */
    private ColorStateList f5069o1;

    /* renamed from: p  reason: collision with root package name */
    private int f5070p;

    /* renamed from: p1  reason: collision with root package name */
    private boolean f5071p1;

    /* renamed from: q  reason: collision with root package name */
    private boolean f5072q;

    /* renamed from: q1  reason: collision with root package name */
    private PorterDuff.Mode f5073q1;

    /* renamed from: r1  reason: collision with root package name */
    private boolean f5074r1;

    /* renamed from: s1  reason: collision with root package name */
    private Drawable f5075s1;

    /* renamed from: t1  reason: collision with root package name */
    private int f5076t1;

    /* renamed from: u1  reason: collision with root package name */
    private View.OnLongClickListener f5077u1;

    /* renamed from: v1  reason: collision with root package name */
    private final LinkedHashSet<f> f5078v1;

    /* renamed from: w1  reason: collision with root package name */
    private int f5079w1;

    /* renamed from: x  reason: collision with root package name */
    private TextView f5080x;

    /* renamed from: x1  reason: collision with root package name */
    private final SparseArray<e> f5081x1;

    /* renamed from: y  reason: collision with root package name */
    private int f5082y;

    /* renamed from: y1  reason: collision with root package name */
    private final CheckableImageButton f5083y1;

    /* renamed from: z  reason: collision with root package name */
    private int f5084z;

    /* renamed from: z1  reason: collision with root package name */
    private final LinkedHashSet<g> f5085z1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.w0(!textInputLayout.f5049c2);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f5067n) {
                textInputLayout2.p0(editable.length());
            }
            if (TextInputLayout.this.Q) {
                TextInputLayout.this.A0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f5083y1.performClick();
            TextInputLayout.this.f5083y1.jumpDrawablesToCurrentState();
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f5055g.requestLayout();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.X1.Z(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class e extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final TextInputLayout f5090d;

        public e(TextInputLayout textInputLayout) {
            this.f5090d = textInputLayout;
        }

        /* WARN: Code restructure failed: missing block: B:24:0x0083, code lost:
            if (r3 != null) goto L_0x0085;
         */
        @Override // androidx.core.view.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void g(android.view.View r14, f0.c r15) {
            /*
                r13 = this;
                super.g(r14, r15)
                com.google.android.material.textfield.TextInputLayout r14 = r13.f5090d
                android.widget.EditText r14 = r14.getEditText()
                if (r14 == 0) goto L_0x0010
                android.text.Editable r0 = r14.getText()
                goto L_0x0011
            L_0x0010:
                r0 = 0
            L_0x0011:
                com.google.android.material.textfield.TextInputLayout r1 = r13.f5090d
                java.lang.CharSequence r1 = r1.getHint()
                com.google.android.material.textfield.TextInputLayout r2 = r13.f5090d
                java.lang.CharSequence r2 = r2.getError()
                com.google.android.material.textfield.TextInputLayout r3 = r13.f5090d
                java.lang.CharSequence r3 = r3.getPlaceholderText()
                com.google.android.material.textfield.TextInputLayout r4 = r13.f5090d
                int r4 = r4.getCounterMaxLength()
                com.google.android.material.textfield.TextInputLayout r5 = r13.f5090d
                java.lang.CharSequence r5 = r5.getCounterOverflowDescription()
                boolean r6 = android.text.TextUtils.isEmpty(r0)
                r7 = 1
                r6 = r6 ^ r7
                boolean r8 = android.text.TextUtils.isEmpty(r1)
                r8 = r8 ^ r7
                com.google.android.material.textfield.TextInputLayout r9 = r13.f5090d
                boolean r9 = r9.O()
                r9 = r9 ^ r7
                boolean r10 = android.text.TextUtils.isEmpty(r2)
                r10 = r10 ^ r7
                if (r10 != 0) goto L_0x0051
                boolean r11 = android.text.TextUtils.isEmpty(r5)
                if (r11 != 0) goto L_0x004f
                goto L_0x0051
            L_0x004f:
                r11 = 0
                goto L_0x0052
            L_0x0051:
                r11 = 1
            L_0x0052:
                if (r8 == 0) goto L_0x0059
                java.lang.String r1 = r1.toString()
                goto L_0x005b
            L_0x0059:
                java.lang.String r1 = ""
            L_0x005b:
                java.lang.String r8 = ", "
                if (r6 == 0) goto L_0x0063
                r15.u0(r0)
                goto L_0x0088
            L_0x0063:
                boolean r12 = android.text.TextUtils.isEmpty(r1)
                if (r12 != 0) goto L_0x0083
                r15.u0(r1)
                if (r9 == 0) goto L_0x0088
                if (r3 == 0) goto L_0x0088
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                r9.append(r1)
                r9.append(r8)
                r9.append(r3)
                java.lang.String r3 = r9.toString()
                goto L_0x0085
            L_0x0083:
                if (r3 == 0) goto L_0x0088
            L_0x0085:
                r15.u0(r3)
            L_0x0088:
                boolean r3 = android.text.TextUtils.isEmpty(r1)
                if (r3 != 0) goto L_0x00b4
                int r3 = android.os.Build.VERSION.SDK_INT
                r9 = 26
                if (r3 < r9) goto L_0x0098
                r15.h0(r1)
                goto L_0x00af
            L_0x0098:
                if (r6 == 0) goto L_0x00ac
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r0)
                r3.append(r8)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
            L_0x00ac:
                r15.u0(r1)
            L_0x00af:
                r1 = r6 ^ 1
                r15.r0(r1)
            L_0x00b4:
                if (r0 == 0) goto L_0x00bd
                int r0 = r0.length()
                if (r0 != r4) goto L_0x00bd
                goto L_0x00be
            L_0x00bd:
                r4 = -1
            L_0x00be:
                r15.i0(r4)
                if (r11 == 0) goto L_0x00ca
                if (r10 == 0) goto L_0x00c6
                goto L_0x00c7
            L_0x00c6:
                r2 = r5
            L_0x00c7:
                r15.d0(r2)
            L_0x00ca:
                int r15 = android.os.Build.VERSION.SDK_INT
                r0 = 17
                if (r15 < r0) goto L_0x00d7
                if (r14 == 0) goto L_0x00d7
                int r15 = e1.f.N_res_0x7f0a02e3
                r14.setLabelFor(r15)
            L_0x00d7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.e.g(android.view.View, f0.c):void");
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(TextInputLayout textInputLayout, int i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends j0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        CharSequence f5091d;

        /* renamed from: e  reason: collision with root package name */
        boolean f5092e;

        /* renamed from: g  reason: collision with root package name */
        CharSequence f5093g;

        /* renamed from: h  reason: collision with root package name */
        CharSequence f5094h;

        /* renamed from: j  reason: collision with root package name */
        CharSequence f5095j;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            /* renamed from: a */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            /* renamed from: b */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            /* renamed from: c */
            public h[] newArray(int i8) {
                return new h[i8];
            }
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5091d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5092e = parcel.readInt() != 1 ? false : true;
            this.f5093g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5094h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5095j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f5091d) + " hint=" + ((Object) this.f5093g) + " helperText=" + ((Object) this.f5094h) + " placeholderText=" + ((Object) this.f5095j) + "}";
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            TextUtils.writeToParcel(this.f5091d, parcel, i8);
            parcel.writeInt(this.f5092e ? 1 : 0);
            TextUtils.writeToParcel(this.f5093g, parcel, i8);
            TextUtils.writeToParcel(this.f5094h, parcel, i8);
            TextUtils.writeToParcel(this.f5095j, parcel, i8);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.O);
    }

    /* WARN: Illegal instructions before constructor call */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Type inference failed for: r2v145 */
    /* WARN: Type inference failed for: r2v146 */
    /* WARN: Type inference failed for: r2v46, types: [boolean, int] */
    /* WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextInputLayout(android.content.Context r27, android.util.AttributeSet r28, int r29) {
        /*
            Method dump skipped, instructions count: 1566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private v0.d A() {
        v0.d dVar = new v0.d();
        dVar.V(87L);
        dVar.X(f1.a.f6489a);
        return dVar;
    }

    /* INFO: Access modifiers changed from: private */
    public void A0(int i8) {
        if (i8 != 0 || this.W1) {
            K();
        } else {
            k0();
        }
    }

    private boolean B() {
        return this.V0 && !TextUtils.isEmpty(this.W0) && (this.Y0 instanceof c);
    }

    private void B0() {
        if (this.f5055g != null) {
            a0.G0(this.S0, R() ? 0 : a0.L(this.f5055g), this.f5055g.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(e1.d.f6025x), this.f5055g.getCompoundPaddingBottom());
        }
    }

    private void C() {
        Iterator<f> it = this.f5078v1.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void C0() {
        this.S0.setVisibility((this.R0 == null || O()) ? 8 : 0);
        s0();
    }

    private void D(int i8) {
        Iterator<g> it = this.f5085z1.iterator();
        while (it.hasNext()) {
            it.next().a(this, i8);
        }
    }

    private void D0(boolean z7, boolean z8) {
        int defaultColor = this.Q1.getDefaultColor();
        int colorForState = this.Q1.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.Q1.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z7) {
            this.f5058h1 = colorForState2;
        } else if (z8) {
            this.f5058h1 = colorForState;
        } else {
            this.f5058h1 = defaultColor;
        }
    }

    private void E(Canvas canvas) {
        w1.h hVar = this.Z0;
        if (hVar != null) {
            Rect bounds = hVar.getBounds();
            bounds.top = bounds.bottom - this.f5053e1;
            this.Z0.draw(canvas);
        }
    }

    private void E0() {
        if (this.f5055g != null) {
            a0.G0(this.U0, getContext().getResources().getDimensionPixelSize(e1.d.f6025x), this.f5055g.getPaddingTop(), (L() || M()) ? 0 : a0.K(this.f5055g), this.f5055g.getPaddingBottom());
        }
    }

    private void F(Canvas canvas) {
        if (this.V0) {
            this.X1.l(canvas);
        }
    }

    private void F0() {
        int visibility = this.U0.getVisibility();
        int i8 = 0;
        boolean z7 = this.T0 != null && !O();
        TextView textView = this.U0;
        if (!z7) {
            i8 = 8;
        }
        textView.setVisibility(i8);
        if (visibility != this.U0.getVisibility()) {
            getEndIconDelegate().c(z7);
        }
        s0();
    }

    private void G(boolean z7) {
        ValueAnimator valueAnimator = this.f5044a2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f5044a2.cancel();
        }
        if (!z7 || !this.Z1) {
            this.X1.Z(0.0f);
        } else {
            i(0.0f);
        }
        if (B() && ((c) this.Y0).q0()) {
            y();
        }
        this.W1 = true;
        K();
        C0();
        F0();
    }

    private int H(int i8, boolean z7) {
        int compoundPaddingLeft = i8 + this.f5055g.getCompoundPaddingLeft();
        return (this.R0 == null || z7) ? compoundPaddingLeft : (compoundPaddingLeft - this.S0.getMeasuredWidth()) + this.S0.getPaddingLeft();
    }

    private int I(int i8, boolean z7) {
        int compoundPaddingRight = i8 - this.f5055g.getCompoundPaddingRight();
        return (this.R0 == null || !z7) ? compoundPaddingRight : compoundPaddingRight + (this.S0.getMeasuredWidth() - this.S0.getPaddingRight());
    }

    private boolean J() {
        return this.f5079w1 != 0;
    }

    private void K() {
        TextView textView = this.K0;
        if (textView != null && this.Q) {
            textView.setText((CharSequence) null);
            o.a(this.f5042a, this.O0);
            this.K0.setVisibility(4);
        }
    }

    private boolean M() {
        return this.J1.getVisibility() == 0;
    }

    private boolean Q() {
        return this.f5048c1 == 1 && (Build.VERSION.SDK_INT < 16 || this.f5055g.getMinLines() <= 1);
    }

    private int[] S(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    private void T() {
        p();
        c0();
        G0();
        m0();
        h();
        if (this.f5048c1 != 0) {
            v0();
        }
    }

    private void U() {
        if (B()) {
            RectF rectF = this.f5064l1;
            this.X1.o(rectF, this.f5055g.getWidth(), this.f5055g.getGravity());
            l(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f5053e1);
            ((c) this.Y0).w0(rectF);
        }
    }

    private void V() {
        if (B() && !this.W1) {
            y();
            U();
        }
    }

    private static void W(ViewGroup viewGroup, boolean z7) {
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            childAt.setEnabled(z7);
            if (childAt instanceof ViewGroup) {
                W((ViewGroup) childAt, z7);
            }
        }
    }

    private void Z(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int colorForState = colorStateList.getColorForState(S(checkableImageButton), colorStateList.getDefaultColor());
            Drawable mutate = y.a.r(drawable).mutate();
            y.a.o(mutate, ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    private void b0() {
        TextView textView = this.K0;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void c0() {
        if (j0()) {
            a0.x0(this.f5055g, this.Y0);
        }
    }

    private static void d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean R = a0.R(checkableImageButton);
        boolean z7 = false;
        int i8 = 1;
        boolean z8 = onLongClickListener != null;
        if (R || z8) {
            z7 = true;
        }
        checkableImageButton.setFocusable(z7);
        checkableImageButton.setClickable(R);
        checkableImageButton.setPressable(R);
        checkableImageButton.setLongClickable(z8);
        if (!z7) {
            i8 = 2;
        }
        a0.D0(checkableImageButton, i8);
    }

    private static void e0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        d0(checkableImageButton, onLongClickListener);
    }

    private static void f0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        d0(checkableImageButton, onLongClickListener);
    }

    private void g() {
        TextView textView = this.K0;
        if (textView != null) {
            this.f5042a.addView(textView);
            this.K0.setVisibility(0);
        }
    }

    private e getEndIconDelegate() {
        e eVar = this.f5081x1.get(this.f5079w1);
        return eVar != null ? eVar : this.f5081x1.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.J1.getVisibility() == 0) {
            return this.J1;
        }
        if (!J() || !L()) {
            return null;
        }
        return this.f5083y1;
    }

    private void h() {
        EditText editText;
        int L;
        int dimensionPixelSize;
        int K;
        Resources resources;
        int i8;
        if (this.f5055g != null && this.f5048c1 == 1) {
            if (t1.c.h(getContext())) {
                editText = this.f5055g;
                L = a0.L(editText);
                dimensionPixelSize = getResources().getDimensionPixelSize(e1.d.f6019r);
                K = a0.K(this.f5055g);
                resources = getResources();
                i8 = e1.d.f6018q;
            } else if (t1.c.g(getContext())) {
                editText = this.f5055g;
                L = a0.L(editText);
                dimensionPixelSize = getResources().getDimensionPixelSize(e1.d.f6017p);
                K = a0.K(this.f5055g);
                resources = getResources();
                i8 = e1.d.o_res_0x7f070155;
            } else {
                return;
            }
            a0.G0(editText, L, dimensionPixelSize, K, resources.getDimensionPixelSize(i8));
        }
    }

    private boolean h0() {
        return (this.J1.getVisibility() == 0 || ((J() && L()) || this.T0 != null)) && this.f5050d.getMeasuredWidth() > 0;
    }

    private boolean i0() {
        return !(getStartIconDrawable() == null && this.R0 == null) && this.f5047c.getMeasuredWidth() > 0;
    }

    private void j() {
        w1.h hVar = this.Y0;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(this.f5043a1);
            if (w()) {
                this.Y0.j0(this.f5053e1, this.f5058h1);
            }
            int q8 = q();
            this.f5059i1 = q8;
            this.Y0.b0(ColorStateList.valueOf(q8));
            if (this.f5079w1 == 3) {
                this.f5055g.getBackground().invalidateSelf();
            }
            k();
            invalidate();
        }
    }

    private boolean j0() {
        EditText editText = this.f5055g;
        return (editText == null || this.Y0 == null || editText.getBackground() != null || this.f5048c1 == 0) ? false : true;
    }

    private void k() {
        if (this.Z0 != null) {
            if (x()) {
                this.Z0.b0(ColorStateList.valueOf(this.f5058h1));
            }
            invalidate();
        }
    }

    private void k0() {
        TextView textView = this.K0;
        if (textView != null && this.Q) {
            textView.setText(this.H);
            o.a(this.f5042a, this.N0);
            this.K0.setVisibility(0);
            this.K0.bringToFront();
        }
    }

    private void l(RectF rectF) {
        float f8 = rectF.left;
        int i8 = this.f5045b1;
        rectF.left = f8 - i8;
        rectF.right += i8;
    }

    private void l0(boolean z7) {
        if (!z7 || getEndIconDrawable() == null) {
            m();
            return;
        }
        Drawable mutate = y.a.r(getEndIconDrawable()).mutate();
        y.a.n(mutate, this.f5065m.o());
        this.f5083y1.setImageDrawable(mutate);
    }

    private void m() {
        n(this.f5083y1, this.B1, this.A1, this.D1, this.C1);
    }

    private void m0() {
        Resources resources;
        int i8;
        if (this.f5048c1 == 1) {
            if (t1.c.h(getContext())) {
                resources = getResources();
                i8 = e1.d.f6021t;
            } else if (t1.c.g(getContext())) {
                resources = getResources();
                i8 = e1.d.f6020s;
            } else {
                return;
            }
            this.f5051d1 = resources.getDimensionPixelSize(i8);
        }
    }

    private void n(CheckableImageButton checkableImageButton, boolean z7, ColorStateList colorStateList, boolean z8, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z7 || z8)) {
            drawable = y.a.r(drawable).mutate();
            if (z7) {
                y.a.o(drawable, colorStateList);
            }
            if (z8) {
                y.a.p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void n0(Rect rect) {
        w1.h hVar = this.Z0;
        if (hVar != null) {
            int i8 = rect.bottom;
            hVar.setBounds(rect.left, i8 - this.f5056g1, rect.right, i8);
        }
    }

    private void o() {
        n(this.f5068n1, this.f5071p1, this.f5069o1, this.f5074r1, this.f5073q1);
    }

    private void o0() {
        if (this.f5080x != null) {
            EditText editText = this.f5055g;
            p0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void p() {
        int i8 = this.f5048c1;
        if (i8 == 0) {
            this.Y0 = null;
        } else if (i8 == 1) {
            this.Y0 = new w1.h(this.f5043a1);
            this.Z0 = new w1.h();
            return;
        } else if (i8 == 2) {
            this.Y0 = (!this.V0 || (this.Y0 instanceof c)) ? new w1.h(this.f5043a1) : new c(this.f5043a1);
        } else {
            throw new IllegalArgumentException(this.f5048c1 + " is illegal; only @BoxBackgroundMode constants are supported.");
        }
        this.Z0 = null;
    }

    private int q() {
        return this.f5048c1 == 1 ? l1.a.e(l1.a.d(this, e1.b.o_res_0x7f0400fb, 0), this.f5059i1) : this.f5059i1;
    }

    private static void q0(Context context, TextView textView, int i8, int i9, boolean z7) {
        textView.setContentDescription(context.getString(z7 ? j.c_res_0x7f120048 : j.b_res_0x7f120047, Integer.valueOf(i8), Integer.valueOf(i9)));
    }

    private Rect r(Rect rect) {
        int i8;
        int i9;
        if (this.f5055g != null) {
            Rect rect2 = this.f5062k1;
            boolean z7 = a0.F(this) == 1;
            rect2.bottom = rect.bottom;
            int i10 = this.f5048c1;
            if (i10 == 1) {
                rect2.left = H(rect.left, z7);
                i8 = rect.top + this.f5051d1;
            } else if (i10 != 2) {
                rect2.left = H(rect.left, z7);
                i8 = getPaddingTop();
            } else {
                rect2.left = rect.left + this.f5055g.getPaddingLeft();
                rect2.top = rect.top - v();
                i9 = rect.right - this.f5055g.getPaddingRight();
                rect2.right = i9;
                return rect2;
            }
            rect2.top = i8;
            i9 = I(rect.right, z7);
            rect2.right = i9;
            return rect2;
        }
        throw new IllegalStateException();
    }

    private void r0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f5080x;
        if (textView != null) {
            g0(textView, this.f5072q ? this.f5082y : this.f5084z);
            if (!this.f5072q && (colorStateList2 = this.P0) != null) {
                this.f5080x.setTextColor(colorStateList2);
            }
            if (this.f5072q && (colorStateList = this.Q0) != null) {
                this.f5080x.setTextColor(colorStateList);
            }
        }
    }

    private int s(Rect rect, Rect rect2, float f8) {
        return Q() ? (int) (rect2.top + f8) : rect.bottom - this.f5055g.getCompoundPaddingBottom();
    }

    private boolean s0() {
        boolean z7;
        if (this.f5055g == null) {
            return false;
        }
        boolean z8 = true;
        if (i0()) {
            int measuredWidth = this.f5047c.getMeasuredWidth() - this.f5055g.getPaddingLeft();
            if (this.f5075s1 == null || this.f5076t1 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f5075s1 = colorDrawable;
                this.f5076t1 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a8 = androidx.core.widget.j.a(this.f5055g);
            Drawable drawable = a8[0];
            Drawable drawable2 = this.f5075s1;
            if (drawable != drawable2) {
                androidx.core.widget.j.l(this.f5055g, drawable2, a8[1], a8[2], a8[3]);
                z7 = true;
            }
            z7 = false;
        } else {
            if (this.f5075s1 != null) {
                Drawable[] a9 = androidx.core.widget.j.a(this.f5055g);
                androidx.core.widget.j.l(this.f5055g, null, a9[1], a9[2], a9[3]);
                this.f5075s1 = null;
                z7 = true;
            }
            z7 = false;
        }
        if (h0()) {
            int measuredWidth2 = this.U0.getMeasuredWidth() - this.f5055g.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + androidx.core.view.h.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] a10 = androidx.core.widget.j.a(this.f5055g);
            Drawable drawable3 = this.E1;
            if (drawable3 == null || this.F1 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.E1 = colorDrawable2;
                    this.F1 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = a10[2];
                Drawable drawable5 = this.E1;
                if (drawable4 != drawable5) {
                    this.G1 = a10[2];
                    androidx.core.widget.j.l(this.f5055g, a10[0], a10[1], drawable5, a10[3]);
                } else {
                    z8 = z7;
                }
            } else {
                this.F1 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.j.l(this.f5055g, a10[0], a10[1], this.E1, a10[3]);
            }
        } else if (this.E1 == null) {
            return z7;
        } else {
            Drawable[] a11 = androidx.core.widget.j.a(this.f5055g);
            if (a11[2] == this.E1) {
                androidx.core.widget.j.l(this.f5055g, a11[0], a11[1], this.G1, a11[3]);
            } else {
                z8 = z7;
            }
            this.E1 = null;
        }
        return z8;
    }

    private void setEditText(EditText editText) {
        if (this.f5055g == null) {
            if (this.f5079w1 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f5055g = editText;
            setMinWidth(this.f5060j);
            setMaxWidth(this.f5063l);
            T();
            setTextInputAccessibilityDelegate(new e(this));
            this.X1.f0(this.f5055g.getTypeface());
            this.X1.X(this.f5055g.getTextSize());
            int gravity = this.f5055g.getGravity();
            this.X1.P((gravity & (-113)) | 48);
            this.X1.W(gravity);
            this.f5055g.addTextChangedListener(new a());
            if (this.L1 == null) {
                this.L1 = this.f5055g.getHintTextColors();
            }
            if (this.V0) {
                if (TextUtils.isEmpty(this.W0)) {
                    CharSequence hint = this.f5055g.getHint();
                    this.f5057h = hint;
                    setHint(hint);
                    this.f5055g.setHint((CharSequence) null);
                }
                this.X0 = true;
            }
            if (this.f5080x != null) {
                p0(this.f5055g.getText().length());
            }
            t0();
            this.f5065m.e();
            this.f5047c.bringToFront();
            this.f5050d.bringToFront();
            this.f5052e.bringToFront();
            this.J1.bringToFront();
            C();
            B0();
            E0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            x0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z7) {
        int i8 = 0;
        this.J1.setVisibility(z7 ? 0 : 8);
        FrameLayout frameLayout = this.f5052e;
        if (z7) {
            i8 = 8;
        }
        frameLayout.setVisibility(i8);
        E0();
        if (!J()) {
            s0();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.W0)) {
            this.W0 = charSequence;
            this.X1.d0(charSequence);
            if (!this.W1) {
                U();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z7) {
        if (this.Q != z7) {
            if (z7) {
                b0 b0Var = new b0(getContext());
                this.K0 = b0Var;
                b0Var.setId(e1.f.O_res_0x7f0a02e4);
                v0.d A = A();
                this.N0 = A;
                A.a0(67L);
                this.O0 = A();
                a0.v0(this.K0, 1);
                setPlaceholderTextAppearance(this.M0);
                setPlaceholderTextColor(this.L0);
                g();
            } else {
                b0();
                this.K0 = null;
            }
            this.Q = z7;
        }
    }

    private int t(Rect rect, float f8) {
        return Q() ? (int) (rect.centerY() - (f8 / 2.0f)) : rect.top + this.f5055g.getCompoundPaddingTop();
    }

    private Rect u(Rect rect) {
        if (this.f5055g != null) {
            Rect rect2 = this.f5062k1;
            float w7 = this.X1.w();
            rect2.left = rect.left + this.f5055g.getCompoundPaddingLeft();
            rect2.top = t(rect, w7);
            rect2.right = rect.right - this.f5055g.getCompoundPaddingRight();
            rect2.bottom = s(rect, rect2, w7);
            return rect2;
        }
        throw new IllegalStateException();
    }

    private boolean u0() {
        int max;
        if (this.f5055g == null || this.f5055g.getMeasuredHeight() >= (max = Math.max(this.f5050d.getMeasuredHeight(), this.f5047c.getMeasuredHeight()))) {
            return false;
        }
        this.f5055g.setMinimumHeight(max);
        return true;
    }

    private int v() {
        float q8;
        if (!this.V0) {
            return 0;
        }
        int i8 = this.f5048c1;
        if (i8 == 0 || i8 == 1) {
            q8 = this.X1.q();
        } else if (i8 != 2) {
            return 0;
        } else {
            q8 = this.X1.q() / 2.0f;
        }
        return (int) q8;
    }

    private void v0() {
        if (this.f5048c1 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5042a.getLayoutParams();
            int v7 = v();
            if (v7 != layoutParams.topMargin) {
                layoutParams.topMargin = v7;
                this.f5042a.requestLayout();
            }
        }
    }

    private boolean w() {
        return this.f5048c1 == 2 && x();
    }

    private boolean x() {
        return this.f5053e1 > -1 && this.f5058h1 != 0;
    }

    private void x0(boolean z7, boolean z8) {
        ColorStateList colorStateList;
        com.google.android.material.internal.a aVar;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f5055g;
        boolean z9 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f5055g;
        boolean z10 = editText2 != null && editText2.hasFocus();
        boolean k8 = this.f5065m.k();
        ColorStateList colorStateList2 = this.L1;
        if (colorStateList2 != null) {
            this.X1.O(colorStateList2);
            this.X1.V(this.L1);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.L1;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.V1) : this.V1;
            this.X1.O(ColorStateList.valueOf(colorForState));
            this.X1.V(ColorStateList.valueOf(colorForState));
        } else if (k8) {
            this.X1.O(this.f5065m.p());
        } else {
            if (this.f5072q && (textView = this.f5080x) != null) {
                aVar = this.X1;
                colorStateList = textView.getTextColors();
            } else if (z10 && (colorStateList = this.M1) != null) {
                aVar = this.X1;
            }
            aVar.O(colorStateList);
        }
        if (z9 || !this.Y1 || (isEnabled() && z10)) {
            if (z8 || this.W1) {
                z(z7);
            }
        } else if (z8 || !this.W1) {
            G(z7);
        }
    }

    private void y() {
        if (B()) {
            ((c) this.Y0).t0();
        }
    }

    private void y0() {
        EditText editText;
        if (this.K0 != null && (editText = this.f5055g) != null) {
            this.K0.setGravity(editText.getGravity());
            this.K0.setPadding(this.f5055g.getCompoundPaddingLeft(), this.f5055g.getCompoundPaddingTop(), this.f5055g.getCompoundPaddingRight(), this.f5055g.getCompoundPaddingBottom());
        }
    }

    private void z(boolean z7) {
        ValueAnimator valueAnimator = this.f5044a2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f5044a2.cancel();
        }
        if (!z7 || !this.Z1) {
            this.X1.Z(1.0f);
        } else {
            i(1.0f);
        }
        this.W1 = false;
        if (B()) {
            U();
        }
        z0();
        C0();
        F0();
    }

    private void z0() {
        EditText editText = this.f5055g;
        A0(editText == null ? 0 : editText.getText().length());
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Removed duplicated region for block: B:53:0x00a2  */
    /* WARN: Removed duplicated region for block: B:67:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G0() {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.G0():void");
    }

    public boolean L() {
        return this.f5052e.getVisibility() == 0 && this.f5083y1.getVisibility() == 0;
    }

    public boolean N() {
        return this.f5065m.y();
    }

    final boolean O() {
        return this.W1;
    }

    public boolean P() {
        return this.X0;
    }

    public boolean R() {
        return this.f5068n1.getVisibility() == 0;
    }

    public void X() {
        Z(this.f5083y1, this.A1);
    }

    public void Y() {
        Z(this.J1, this.K1);
    }

    public void a0() {
        Z(this.f5068n1, this.f5069o1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f5042a.addView(view, layoutParams2);
            this.f5042a.setLayoutParams(layoutParams);
            v0();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i8, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i8) {
        EditText editText = this.f5055g;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i8);
            return;
        }
        if (this.f5057h != null) {
            boolean z7 = this.X0;
            this.X0 = false;
            CharSequence hint = editText.getHint();
            this.f5055g.setHint(this.f5057h);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i8);
            } finally {
                this.f5055g.setHint(hint);
                this.X0 = z7;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i8);
            onProvideAutofillVirtualStructure(viewStructure, i8);
            viewStructure.setChildCount(this.f5042a.getChildCount());
            for (int i9 = 0; i9 < this.f5042a.getChildCount(); i9++) {
                View childAt = this.f5042a.getChildAt(i9);
                ViewStructure newChild = viewStructure.newChild(i9);
                childAt.dispatchProvideAutofillStructure(newChild, i8);
                if (childAt == this.f5055g) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f5049c2 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f5049c2 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        F(canvas);
        E(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (!this.f5046b2) {
            boolean z7 = true;
            this.f5046b2 = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            com.google.android.material.internal.a aVar = this.X1;
            boolean c02 = aVar != null ? aVar.c0(drawableState) | false : false;
            if (this.f5055g != null) {
                if (!a0.W(this) || !isEnabled()) {
                    z7 = false;
                }
                w0(z7);
            }
            t0();
            G0();
            if (c02) {
                invalidate();
            }
            this.f5046b2 = false;
        }
    }

    public void e(f fVar) {
        this.f5078v1.add(fVar);
        if (this.f5055g != null) {
            fVar.a(this);
        }
    }

    public void f(g gVar) {
        this.f5085z1.add(gVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L_0x001c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g0(android.widget.TextView r3, int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.j.q(r3, r4)     // Catch: Exception -> 0x001b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x001b
            r1 = 23
            if (r4 < r1) goto L_0x0018
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: Exception -> 0x001b
            int r4 = r4.getDefaultColor()     // Catch: Exception -> 0x001b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L_0x0018
            goto L_0x001c
        L_0x0018:
            r4 = 0
            r0 = 0
            goto L_0x001c
        L_0x001b:
        L_0x001c:
            if (r0 == 0) goto L_0x0030
            int r4 = e1.k.c_res_0x7f1301aa
            androidx.core.widget.j.q(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = e1.c.a_res_0x7f060059
            int r4 = androidx.core.content.a.b(r4, r0)
            r3.setTextColor(r4)
        L_0x0030:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.g0(android.widget.TextView, int):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f5055g;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    /* INFO: Access modifiers changed from: package-private */
    public w1.h getBoxBackground() {
        int i8 = this.f5048c1;
        if (i8 == 1 || i8 == 2) {
            return this.Y0;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f5059i1;
    }

    public int getBoxBackgroundMode() {
        return this.f5048c1;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f5051d1;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.Y0.s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.Y0.t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.Y0.K();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.Y0.J();
    }

    public int getBoxStrokeColor() {
        return this.P1;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.Q1;
    }

    public int getBoxStrokeWidth() {
        return this.f5054f1;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f5056g1;
    }

    public int getCounterMaxLength() {
        return this.f5070p;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f5067n || !this.f5072q || (textView = this.f5080x) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.P0;
    }

    public ColorStateList getCounterTextColor() {
        return this.P0;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.L1;
    }

    public EditText getEditText() {
        return this.f5055g;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f5083y1.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f5083y1.getDrawable();
    }

    public int getEndIconMode() {
        return this.f5079w1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public CheckableImageButton getEndIconView() {
        return this.f5083y1;
    }

    public CharSequence getError() {
        if (this.f5065m.x()) {
            return this.f5065m.n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f5065m.m();
    }

    public int getErrorCurrentTextColors() {
        return this.f5065m.o();
    }

    public Drawable getErrorIconDrawable() {
        return this.J1.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f5065m.o();
    }

    public CharSequence getHelperText() {
        if (this.f5065m.y()) {
            return this.f5065m.q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f5065m.r();
    }

    public CharSequence getHint() {
        if (this.V0) {
            return this.W0;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.X1.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.X1.t();
    }

    public ColorStateList getHintTextColor() {
        return this.M1;
    }

    public int getMaxWidth() {
        return this.f5063l;
    }

    public int getMinWidth() {
        return this.f5060j;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f5083y1.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f5083y1.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.Q) {
            return this.H;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.M0;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.L0;
    }

    public CharSequence getPrefixText() {
        return this.R0;
    }

    public ColorStateList getPrefixTextColor() {
        return this.S0.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.S0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f5068n1.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f5068n1.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.T0;
    }

    public ColorStateList getSuffixTextColor() {
        return this.U0.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.U0;
    }

    public Typeface getTypeface() {
        return this.f5066m1;
    }

    void i(float f8) {
        if (this.X1.x() != f8) {
            if (this.f5044a2 == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f5044a2 = valueAnimator;
                valueAnimator.setInterpolator(f1.a.f6490b);
                this.f5044a2.setDuration(167L);
                this.f5044a2.addUpdateListener(new d());
            }
            this.f5044a2.setFloatValues(this.X1.x(), f8);
            this.f5044a2.start();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        EditText editText = this.f5055g;
        if (editText != null) {
            Rect rect = this.f5061j1;
            com.google.android.material.internal.b.a(this, editText, rect);
            n0(rect);
            if (this.V0) {
                this.X1.X(this.f5055g.getTextSize());
                int gravity = this.f5055g.getGravity();
                this.X1.P((gravity & (-113)) | 48);
                this.X1.W(gravity);
                this.X1.L(r(rect));
                this.X1.T(u(rect));
                this.X1.H();
                if (B() && !this.W1) {
                    U();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        boolean u02 = u0();
        boolean s02 = s0();
        if (u02 || s02) {
            this.f5055g.post(new c());
        }
        y0();
        B0();
        E0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.r());
        setError(hVar.f5091d);
        if (hVar.f5092e) {
            this.f5083y1.post(new b());
        }
        setHint(hVar.f5093g);
        setHelperText(hVar.f5094h);
        setPlaceholderText(hVar.f5095j);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f5065m.k()) {
            hVar.f5091d = getError();
        }
        hVar.f5092e = J() && this.f5083y1.isChecked();
        hVar.f5093g = getHint();
        hVar.f5094h = getHelperText();
        hVar.f5095j = getPlaceholderText();
        return hVar;
    }

    void p0(int i8) {
        boolean z7 = this.f5072q;
        int i9 = this.f5070p;
        if (i9 == -1) {
            this.f5080x.setText(String.valueOf(i8));
            this.f5080x.setContentDescription(null);
            this.f5072q = false;
        } else {
            this.f5072q = i8 > i9;
            q0(getContext(), this.f5080x, i8, this.f5070p, this.f5072q);
            if (z7 != this.f5072q) {
                r0();
            }
            this.f5080x.setText(d0.a.c().j(getContext().getString(j.d_res_0x7f120049, Integer.valueOf(i8), Integer.valueOf(this.f5070p))));
        }
        if (this.f5055g != null && z7 != this.f5072q) {
            w0(false);
            G0();
            t0();
        }
    }

    public void setBoxBackgroundColor(int i8) {
        if (this.f5059i1 != i8) {
            this.f5059i1 = i8;
            this.R1 = i8;
            this.T1 = i8;
            this.U1 = i8;
            j();
        }
    }

    public void setBoxBackgroundColorResource(int i8) {
        setBoxBackgroundColor(androidx.core.content.a.b(getContext(), i8));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.R1 = defaultColor;
        this.f5059i1 = defaultColor;
        this.S1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.T1 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.U1 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        j();
    }

    public void setBoxBackgroundMode(int i8) {
        if (i8 != this.f5048c1) {
            this.f5048c1 = i8;
            if (this.f5055g != null) {
                T();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i8) {
        this.f5051d1 = i8;
    }

    public void setBoxStrokeColor(int i8) {
        if (this.P1 != i8) {
            this.P1 = i8;
            G0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (colorStateList.isStateful()) {
            this.N1 = colorStateList.getDefaultColor();
            this.V1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.O1 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else {
            if (this.P1 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            G0();
        }
        this.P1 = defaultColor;
        G0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.Q1 != colorStateList) {
            this.Q1 = colorStateList;
            G0();
        }
    }

    public void setBoxStrokeWidth(int i8) {
        this.f5054f1 = i8;
        G0();
    }

    public void setBoxStrokeWidthFocused(int i8) {
        this.f5056g1 = i8;
        G0();
    }

    public void setBoxStrokeWidthFocusedResource(int i8) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i8));
    }

    public void setBoxStrokeWidthResource(int i8) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i8));
    }

    public void setCounterEnabled(boolean z7) {
        if (this.f5067n != z7) {
            if (z7) {
                b0 b0Var = new b0(getContext());
                this.f5080x = b0Var;
                b0Var.setId(e1.f.L_res_0x7f0a02e1);
                Typeface typeface = this.f5066m1;
                if (typeface != null) {
                    this.f5080x.setTypeface(typeface);
                }
                this.f5080x.setMaxLines(1);
                this.f5065m.d(this.f5080x, 2);
                androidx.core.view.h.d((ViewGroup.MarginLayoutParams) this.f5080x.getLayoutParams(), getResources().getDimensionPixelOffset(e1.d.f6015k0));
                r0();
                o0();
            } else {
                this.f5065m.z(this.f5080x, 2);
                this.f5080x = null;
            }
            this.f5067n = z7;
        }
    }

    public void setCounterMaxLength(int i8) {
        if (this.f5070p != i8) {
            if (i8 <= 0) {
                i8 = -1;
            }
            this.f5070p = i8;
            if (this.f5067n) {
                o0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i8) {
        if (this.f5082y != i8) {
            this.f5082y = i8;
            r0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.Q0 != colorStateList) {
            this.Q0 = colorStateList;
            r0();
        }
    }

    public void setCounterTextAppearance(int i8) {
        if (this.f5084z != i8) {
            this.f5084z = i8;
            r0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.P0 != colorStateList) {
            this.P0 = colorStateList;
            r0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.L1 = colorStateList;
        this.M1 = colorStateList;
        if (this.f5055g != null) {
            w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z7) {
        W(this, z7);
        super.setEnabled(z7);
    }

    public void setEndIconActivated(boolean z7) {
        this.f5083y1.setActivated(z7);
    }

    public void setEndIconCheckable(boolean z7) {
        this.f5083y1.setCheckable(z7);
    }

    public void setEndIconContentDescription(int i8) {
        setEndIconContentDescription(i8 != 0 ? getResources().getText(i8) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f5083y1.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i8) {
        setEndIconDrawable(i8 != 0 ? f.a.b(getContext(), i8) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f5083y1.setImageDrawable(drawable);
        if (drawable != null) {
            m();
            X();
        }
    }

    public void setEndIconMode(int i8) {
        int i9 = this.f5079w1;
        this.f5079w1 = i8;
        D(i9);
        setEndIconVisible(i8 != 0);
        if (getEndIconDelegate().b(this.f5048c1)) {
            getEndIconDelegate().a();
            m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f5048c1 + " is not supported by the end icon mode " + i8);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        e0(this.f5083y1, onClickListener, this.H1);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.H1 = onLongClickListener;
        f0(this.f5083y1, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.A1 != colorStateList) {
            this.A1 = colorStateList;
            this.B1 = true;
            m();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.C1 != mode) {
            this.C1 = mode;
            this.D1 = true;
            m();
        }
    }

    public void setEndIconVisible(boolean z7) {
        if (L() != z7) {
            this.f5083y1.setVisibility(z7 ? 0 : 8);
            E0();
            s0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f5065m.x()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f5065m.M(charSequence);
        } else {
            this.f5065m.t();
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f5065m.B(charSequence);
    }

    public void setErrorEnabled(boolean z7) {
        this.f5065m.C(z7);
    }

    public void setErrorIconDrawable(int i8) {
        setErrorIconDrawable(i8 != 0 ? f.a.b(getContext(), i8) : null);
        Y();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.J1.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f5065m.x());
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        e0(this.J1, onClickListener, this.I1);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.I1 = onLongClickListener;
        f0(this.J1, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.K1 = colorStateList;
        Drawable drawable = this.J1.getDrawable();
        if (drawable != null) {
            drawable = y.a.r(drawable).mutate();
            y.a.o(drawable, colorStateList);
        }
        if (this.J1.getDrawable() != drawable) {
            this.J1.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.J1.getDrawable();
        if (drawable != null) {
            drawable = y.a.r(drawable).mutate();
            y.a.p(drawable, mode);
        }
        if (this.J1.getDrawable() != drawable) {
            this.J1.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i8) {
        this.f5065m.D(i8);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f5065m.E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z7) {
        if (this.Y1 != z7) {
            this.Y1 = z7;
            w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!N()) {
                setHelperTextEnabled(true);
            }
            this.f5065m.N(charSequence);
        } else if (N()) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f5065m.H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z7) {
        this.f5065m.G(z7);
    }

    public void setHelperTextTextAppearance(int i8) {
        this.f5065m.F(i8);
    }

    public void setHint(int i8) {
        setHint(i8 != 0 ? getResources().getText(i8) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.V0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z7) {
        this.Z1 = z7;
    }

    public void setHintEnabled(boolean z7) {
        if (z7 != this.V0) {
            this.V0 = z7;
            if (!z7) {
                this.X0 = false;
                if (!TextUtils.isEmpty(this.W0) && TextUtils.isEmpty(this.f5055g.getHint())) {
                    this.f5055g.setHint(this.W0);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f5055g.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.W0)) {
                        setHint(hint);
                    }
                    this.f5055g.setHint((CharSequence) null);
                }
                this.X0 = true;
            }
            if (this.f5055g != null) {
                v0();
            }
        }
    }

    public void setHintTextAppearance(int i8) {
        this.X1.M(i8);
        this.M1 = this.X1.p();
        if (this.f5055g != null) {
            w0(false);
            v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.M1 != colorStateList) {
            if (this.L1 == null) {
                this.X1.O(colorStateList);
            }
            this.M1 = colorStateList;
            if (this.f5055g != null) {
                w0(false);
            }
        }
    }

    public void setMaxWidth(int i8) {
        this.f5063l = i8;
        EditText editText = this.f5055g;
        if (editText != null && i8 != -1) {
            editText.setMaxWidth(i8);
        }
    }

    public void setMaxWidthResource(int i8) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i8));
    }

    public void setMinWidth(int i8) {
        this.f5060j = i8;
        EditText editText = this.f5055g;
        if (editText != null && i8 != -1) {
            editText.setMinWidth(i8);
        }
    }

    public void setMinWidthResource(int i8) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i8));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i8) {
        setPasswordVisibilityToggleContentDescription(i8 != 0 ? getResources().getText(i8) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f5083y1.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i8) {
        setPasswordVisibilityToggleDrawable(i8 != 0 ? f.a.b(getContext(), i8) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f5083y1.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z7) {
        if (z7 && this.f5079w1 != 1) {
            setEndIconMode(1);
        } else if (!z7) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.A1 = colorStateList;
        this.B1 = true;
        m();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.C1 = mode;
        this.D1 = true;
        m();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (!this.Q || !TextUtils.isEmpty(charSequence)) {
            if (!this.Q) {
                setPlaceholderTextEnabled(true);
            }
            this.H = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        z0();
    }

    public void setPlaceholderTextAppearance(int i8) {
        this.M0 = i8;
        TextView textView = this.K0;
        if (textView != null) {
            androidx.core.widget.j.q(textView, i8);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.L0 != colorStateList) {
            this.L0 = colorStateList;
            TextView textView = this.K0;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.R0 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.S0.setText(charSequence);
        C0();
    }

    public void setPrefixTextAppearance(int i8) {
        androidx.core.widget.j.q(this.S0, i8);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.S0.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z7) {
        this.f5068n1.setCheckable(z7);
    }

    public void setStartIconContentDescription(int i8) {
        setStartIconContentDescription(i8 != 0 ? getResources().getText(i8) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f5068n1.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i8) {
        setStartIconDrawable(i8 != 0 ? f.a.b(getContext(), i8) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f5068n1.setImageDrawable(drawable);
        if (drawable != null) {
            o();
            setStartIconVisible(true);
            a0();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        e0(this.f5068n1, onClickListener, this.f5077u1);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f5077u1 = onLongClickListener;
        f0(this.f5068n1, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f5069o1 != colorStateList) {
            this.f5069o1 = colorStateList;
            this.f5071p1 = true;
            o();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f5073q1 != mode) {
            this.f5073q1 = mode;
            this.f5074r1 = true;
            o();
        }
    }

    public void setStartIconVisible(boolean z7) {
        if (R() != z7) {
            this.f5068n1.setVisibility(z7 ? 0 : 8);
            B0();
            s0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.T0 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.U0.setText(charSequence);
        F0();
    }

    public void setSuffixTextAppearance(int i8) {
        androidx.core.widget.j.q(this.U0, i8);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.U0.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f5055g;
        if (editText != null) {
            a0.t0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f5066m1) {
            this.f5066m1 = typeface;
            this.X1.f0(typeface);
            this.f5065m.J(typeface);
            TextView textView = this.f5080x;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f5055g;
        if (editText != null && this.f5048c1 == 0 && (background = editText.getBackground()) != null) {
            if (g0.a(background)) {
                background = background.mutate();
            }
            if (this.f5065m.k()) {
                currentTextColor = this.f5065m.o();
            } else if (!this.f5072q || (textView = this.f5080x) == null) {
                y.a.c(background);
                this.f5055g.refreshDrawableState();
                return;
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            background.setColorFilter(androidx.appcompat.widget.j.e(currentTextColor, PorterDuff.Mode.SRC_IN));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w0(boolean z7) {
        x0(z7, false);
    }
}

package g1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import com.google.android.material.internal.h;
import e1.f;
import e1.i;
import e1.j;
import e1.k;
import e1.l;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import t1.c;
import t1.d;

/* loaded from: classes.dex */
public class a extends Drawable implements h.b {
    private WeakReference<FrameLayout> H;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f6615a;

    /* renamed from: d  reason: collision with root package name */
    private final h f6617d;

    /* renamed from: g  reason: collision with root package name */
    private float f6619g;

    /* renamed from: h  reason: collision with root package name */
    private float f6620h;

    /* renamed from: j  reason: collision with root package name */
    private float f6621j;

    /* renamed from: l  reason: collision with root package name */
    private final b f6622l;

    /* renamed from: m  reason: collision with root package name */
    private float f6623m;

    /* renamed from: n  reason: collision with root package name */
    private float f6624n;

    /* renamed from: p  reason: collision with root package name */
    private int f6625p;

    /* renamed from: q  reason: collision with root package name */
    private float f6626q;

    /* renamed from: x  reason: collision with root package name */
    private float f6627x;

    /* renamed from: y  reason: collision with root package name */
    private float f6628y;

    /* renamed from: z  reason: collision with root package name */
    private WeakReference<View> f6629z;
    private static final int Q = k.f6051m;
    private static final int K0 = e1.b.d_res_0x7f04004f;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f6618e = new Rect();

    /* renamed from: c  reason: collision with root package name */
    private final w1.h f6616c = new w1.h();

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: g1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0098a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f6630a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ FrameLayout f6631c;

        RunnableC0098a(View view, FrameLayout frameLayout) {
            this.f6630a = view;
            this.f6631c = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.E(this.f6630a, this.f6631c);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new C0099a();
        private int H;

        /* renamed from: a  reason: collision with root package name */
        private int f6633a;

        /* renamed from: c  reason: collision with root package name */
        private int f6634c;

        /* renamed from: d  reason: collision with root package name */
        private int f6635d;

        /* renamed from: e  reason: collision with root package name */
        private int f6636e;

        /* renamed from: g  reason: collision with root package name */
        private int f6637g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f6638h;

        /* renamed from: j  reason: collision with root package name */
        private int f6639j;

        /* renamed from: l  reason: collision with root package name */
        private int f6640l;

        /* renamed from: m  reason: collision with root package name */
        private int f6641m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f6642n;

        /* renamed from: p  reason: collision with root package name */
        private int f6643p;

        /* renamed from: q  reason: collision with root package name */
        private int f6644q;

        /* renamed from: x  reason: collision with root package name */
        private int f6645x;

        /* renamed from: y  reason: collision with root package name */
        private int f6646y;

        /* renamed from: z  reason: collision with root package name */
        private int f6647z;

        /* renamed from: g1.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0099a implements Parcelable.Creator<b> {
            C0099a() {
            }

            /* renamed from: a */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            /* renamed from: b */
            public b[] newArray(int i8) {
                return new b[i8];
            }
        }

        public b(Context context) {
            this.f6635d = 255;
            this.f6636e = -1;
            this.f6634c = new d(context, k.f6043e).i().getDefaultColor();
            this.f6638h = context.getString(j.k_res_0x7f1200cf);
            this.f6639j = i.f6031a;
            this.f6640l = j.f6032m;
            this.f6642n = true;
        }

        protected b(Parcel parcel) {
            this.f6635d = 255;
            this.f6636e = -1;
            this.f6633a = parcel.readInt();
            this.f6634c = parcel.readInt();
            this.f6635d = parcel.readInt();
            this.f6636e = parcel.readInt();
            this.f6637g = parcel.readInt();
            this.f6638h = parcel.readString();
            this.f6639j = parcel.readInt();
            this.f6641m = parcel.readInt();
            this.f6643p = parcel.readInt();
            this.f6644q = parcel.readInt();
            this.f6645x = parcel.readInt();
            this.f6646y = parcel.readInt();
            this.f6647z = parcel.readInt();
            this.H = parcel.readInt();
            this.f6642n = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f6633a);
            parcel.writeInt(this.f6634c);
            parcel.writeInt(this.f6635d);
            parcel.writeInt(this.f6636e);
            parcel.writeInt(this.f6637g);
            parcel.writeString(this.f6638h.toString());
            parcel.writeInt(this.f6639j);
            parcel.writeInt(this.f6641m);
            parcel.writeInt(this.f6643p);
            parcel.writeInt(this.f6644q);
            parcel.writeInt(this.f6645x);
            parcel.writeInt(this.f6646y);
            parcel.writeInt(this.f6647z);
            parcel.writeInt(this.H);
            parcel.writeInt(this.f6642n ? 1 : 0);
        }
    }

    private a(Context context) {
        this.f6615a = new WeakReference<>(context);
        com.google.android.material.internal.j.c(context);
        Resources resources = context.getResources();
        this.f6619g = resources.getDimensionPixelSize(e1.d.G);
        this.f6621j = resources.getDimensionPixelSize(e1.d.F);
        this.f6620h = resources.getDimensionPixelSize(e1.d.I);
        h hVar = new h(this);
        this.f6617d = hVar;
        hVar.e().setTextAlign(Paint.Align.CENTER);
        this.f6622l = new b(context);
        z(k.f6043e);
    }

    private void C(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != f.t_res_0x7f0a01d2) {
            WeakReference<FrameLayout> weakReference = this.H;
            if (weakReference == null || weakReference.get() != viewGroup) {
                D(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(f.t_res_0x7f0a01d2);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(indexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, indexOfChild);
                this.H = new WeakReference<>(frameLayout);
                frameLayout.post(new RunnableC0098a(view, frameLayout));
            }
        }
    }

    private static void D(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void F() {
        Context context = this.f6615a.get();
        WeakReference<View> weakReference = this.f6629z;
        FrameLayout frameLayout = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.f6618e);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.H;
            if (weakReference2 != null) {
                frameLayout = weakReference2.get();
            }
            if (frameLayout != null || b.f6648a) {
                if (frameLayout == null) {
                    frameLayout = (ViewGroup) view.getParent();
                }
                frameLayout.offsetDescendantRectToMyCoords(view, rect2);
            }
            b(context, rect2, view);
            b.d(this.f6618e, this.f6623m, this.f6624n, this.f6627x, this.f6628y);
            this.f6616c.Y(this.f6626q);
            if (!rect.equals(this.f6618e)) {
                this.f6616c.setBounds(this.f6618e);
            }
        }
    }

    private void G() {
        this.f6625p = ((int) Math.pow(10.0d, j() - 1.0d)) - 1;
    }

    private void b(Context context, Rect rect, View view) {
        float f8;
        int m8 = m();
        int i8 = this.f6622l.f6641m;
        this.f6624n = (i8 == 8388691 || i8 == 8388693) ? rect.bottom - m8 : rect.top + m8;
        if (k() <= 9) {
            f8 = !o() ? this.f6619g : this.f6620h;
            this.f6626q = f8;
            this.f6628y = f8;
        } else {
            float f9 = this.f6620h;
            this.f6626q = f9;
            this.f6628y = f9;
            f8 = (this.f6617d.f(f()) / 2.0f) + this.f6621j;
        }
        this.f6627x = f8;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(o() ? e1.d.H : e1.d.E);
        int l8 = l();
        int i9 = this.f6622l.f6641m;
        this.f6623m = (i9 == 8388659 || i9 == 8388691 ? a0.F(view) != 0 : a0.F(view) == 0) ? ((rect.right + this.f6627x) - dimensionPixelSize) - l8 : (rect.left - this.f6627x) + dimensionPixelSize + l8;
    }

    public static a c(Context context) {
        return d(context, null, K0, Q);
    }

    private static a d(Context context, AttributeSet attributeSet, int i8, int i9) {
        a aVar = new a(context);
        aVar.p(context, attributeSet, i8, i9);
        return aVar;
    }

    private void e(Canvas canvas) {
        Rect rect = new Rect();
        String f8 = f();
        this.f6617d.e().getTextBounds(f8, 0, f8.length(), rect);
        canvas.drawText(f8, this.f6623m, this.f6624n + (rect.height() / 2), this.f6617d.e());
    }

    private String f() {
        if (k() <= this.f6625p) {
            return NumberFormat.getInstance().format(k());
        }
        Context context = this.f6615a.get();
        return context == null ? "" : context.getString(j.f6033n, Integer.valueOf(this.f6625p), "+");
    }

    private int l() {
        return (o() ? this.f6622l.f6645x : this.f6622l.f6643p) + this.f6622l.f6647z;
    }

    private int m() {
        return (o() ? this.f6622l.f6646y : this.f6622l.f6644q) + this.f6622l.H;
    }

    private void p(Context context, AttributeSet attributeSet, int i8, int i9) {
        TypedArray h8 = com.google.android.material.internal.j.h(context, attributeSet, l.D, i8, i9, new int[0]);
        w(h8.getInt(l.M, 4));
        int i10 = l.N;
        if (h8.hasValue(i10)) {
            x(h8.getInt(i10, 0));
        }
        r(q(context, h8, l.E));
        int i11 = l.H;
        if (h8.hasValue(i11)) {
            t(q(context, h8, i11));
        }
        s(h8.getInt(l.F, 8388661));
        v(h8.getDimensionPixelOffset(l.K, 0));
        B(h8.getDimensionPixelOffset(l.O, 0));
        u(h8.getDimensionPixelOffset(l.L, i()));
        A(h8.getDimensionPixelOffset(l.P, n()));
        int i12 = l.G;
        if (h8.hasValue(i12)) {
            this.f6619g = h8.getDimensionPixelSize(i12, (int) this.f6619g);
        }
        int i13 = l.I;
        if (h8.hasValue(i13)) {
            this.f6621j = h8.getDimensionPixelSize(i13, (int) this.f6621j);
        }
        int i14 = l.J;
        if (h8.hasValue(i14)) {
            this.f6620h = h8.getDimensionPixelSize(i14, (int) this.f6620h);
        }
        h8.recycle();
    }

    private static int q(Context context, TypedArray typedArray, int i8) {
        return c.a(context, typedArray, i8).getDefaultColor();
    }

    private void y(d dVar) {
        Context context;
        if (this.f6617d.d() != dVar && (context = this.f6615a.get()) != null) {
            this.f6617d.h(dVar, context);
            F();
        }
    }

    private void z(int i8) {
        Context context = this.f6615a.get();
        if (context != null) {
            y(new d(context, i8));
        }
    }

    public void A(int i8) {
        this.f6622l.f6646y = i8;
        F();
    }

    public void B(int i8) {
        this.f6622l.f6644q = i8;
        F();
    }

    public void E(View view, FrameLayout frameLayout) {
        this.f6629z = new WeakReference<>(view);
        boolean z7 = b.f6648a;
        if (!z7 || frameLayout != null) {
            this.H = new WeakReference<>(frameLayout);
        } else {
            C(view);
        }
        if (!z7) {
            D(view);
        }
        F();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.h.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f6616c.draw(canvas);
            if (o()) {
                e(canvas);
            }
        }
    }

    public CharSequence g() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!o()) {
            return this.f6622l.f6638h;
        }
        if (this.f6622l.f6639j <= 0 || (context = this.f6615a.get()) == null) {
            return null;
        }
        return k() <= this.f6625p ? context.getResources().getQuantityString(this.f6622l.f6639j, k(), Integer.valueOf(k())) : context.getString(this.f6622l.f6640l, Integer.valueOf(this.f6625p));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6622l.f6635d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f6618e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f6618e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public FrameLayout h() {
        WeakReference<FrameLayout> weakReference = this.H;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int i() {
        return this.f6622l.f6643p;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public int j() {
        return this.f6622l.f6637g;
    }

    public int k() {
        if (!o()) {
            return 0;
        }
        return this.f6622l.f6636e;
    }

    public int n() {
        return this.f6622l.f6644q;
    }

    public boolean o() {
        return this.f6622l.f6636e != -1;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void r(int i8) {
        this.f6622l.f6633a = i8;
        ColorStateList valueOf = ColorStateList.valueOf(i8);
        if (this.f6616c.x() != valueOf) {
            this.f6616c.b0(valueOf);
            invalidateSelf();
        }
    }

    public void s(int i8) {
        if (this.f6622l.f6641m != i8) {
            this.f6622l.f6641m = i8;
            WeakReference<View> weakReference = this.f6629z;
            if (weakReference != null && weakReference.get() != null) {
                View view = this.f6629z.get();
                WeakReference<FrameLayout> weakReference2 = this.H;
                E(view, weakReference2 != null ? weakReference2.get() : null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f6622l.f6635d = i8;
        this.f6617d.e().setAlpha(i8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void t(int i8) {
        this.f6622l.f6634c = i8;
        if (this.f6617d.e().getColor() != i8) {
            this.f6617d.e().setColor(i8);
            invalidateSelf();
        }
    }

    public void u(int i8) {
        this.f6622l.f6645x = i8;
        F();
    }

    public void v(int i8) {
        this.f6622l.f6643p = i8;
        F();
    }

    public void w(int i8) {
        if (this.f6622l.f6637g != i8) {
            this.f6622l.f6637g = i8;
            G();
            this.f6617d.i(true);
            F();
            invalidateSelf();
        }
    }

    public void x(int i8) {
        int max = Math.max(0, i8);
        if (this.f6622l.f6636e != max) {
            this.f6622l.f6636e = max;
            this.f6617d.i(true);
            F();
            invalidateSelf();
        }
    }
}

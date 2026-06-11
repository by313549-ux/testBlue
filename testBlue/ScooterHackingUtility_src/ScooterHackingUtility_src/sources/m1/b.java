package m1;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.app.b;
import androidx.core.view.a0;
import e1.k;
import i.d;
import l1.a;
import w1.h;

/* loaded from: classes.dex */
public class b extends b.a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f8202e = e1.b.f5995a;

    /* renamed from: f  reason: collision with root package name */
    private static final int f8203f = k.b_res_0x7f130130;

    /* renamed from: g  reason: collision with root package name */
    private static final int f8204g = e1.b.f6003v;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f8205c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f8206d;

    public b(Context context) {
        this(context, 0);
    }

    public b(Context context, int i8) {
        super(r(context), t(context, i8));
        Context b8 = b();
        Resources.Theme theme = b8.getTheme();
        int i9 = f8202e;
        int i10 = f8203f;
        this.f8206d = c.a(b8, i9, i10);
        int b9 = a.b(b8, e1.b.o_res_0x7f0400fb, getClass().getCanonicalName());
        h hVar = new h(b8, null, i9, i10);
        hVar.Q(b8);
        hVar.b0(ColorStateList.valueOf(b9));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(16844145, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                hVar.Y(dimension);
            }
        }
        this.f8205c = hVar;
    }

    private static Context r(Context context) {
        int s8 = s(context);
        Context c8 = y1.a.c(context, null, f8202e, f8203f);
        return s8 == 0 ? c8 : new d(c8, s8);
    }

    private static int s(Context context) {
        TypedValue a8 = t1.b.a(context, f8204g);
        if (a8 == null) {
            return 0;
        }
        return a8.data;
    }

    private static int t(Context context, int i8) {
        return i8 == 0 ? s(context) : i8;
    }

    public b A(CharSequence charSequence) {
        return (b) super.h(charSequence);
    }

    public b B(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.i(charSequence, onClickListener);
    }

    public b C(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.j(charSequence, onClickListener);
    }

    /* renamed from: D */
    public b k(DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.k(onKeyListener);
    }

    public b E(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.l(charSequence, onClickListener);
    }

    /* renamed from: F */
    public b m(ListAdapter listAdapter, int i8, DialogInterface.OnClickListener onClickListener) {
        return (b) super.m(listAdapter, i8, onClickListener);
    }

    public b G(CharSequence[] charSequenceArr, int i8, DialogInterface.OnClickListener onClickListener) {
        return (b) super.n(charSequenceArr, i8, onClickListener);
    }

    /* renamed from: H */
    public b o(CharSequence charSequence) {
        return (b) super.o(charSequence);
    }

    public b I(View view) {
        return (b) super.p(view);
    }

    @Override // androidx.appcompat.app.b.a
    public androidx.appcompat.app.b a() {
        androidx.appcompat.app.b a8 = super.a();
        Window window = a8.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f8205c;
        if (drawable instanceof h) {
            ((h) drawable).a0(a0.z(decorView));
        }
        window.setBackgroundDrawable(c.b(this.f8205c, this.f8206d));
        decorView.setOnTouchListener(new a(a8, this.f8206d));
        return a8;
    }

    /* renamed from: u */
    public b c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (b) super.c(listAdapter, onClickListener);
    }

    public b v(Drawable drawable) {
        this.f8205c = drawable;
        return this;
    }

    public b w(boolean z7) {
        return (b) super.d(z7);
    }

    /* renamed from: x */
    public b e(View view) {
        return (b) super.e(view);
    }

    /* renamed from: y */
    public b f(Drawable drawable) {
        return (b) super.f(drawable);
    }

    public b z(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (b) super.g(charSequenceArr, onClickListener);
    }
}

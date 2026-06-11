package t1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import e1.l;
import w.h;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f10058a;

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f10059b;

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f10060c;

    /* renamed from: d  reason: collision with root package name */
    public final String f10061d;

    /* renamed from: e  reason: collision with root package name */
    public final int f10062e;

    /* renamed from: f  reason: collision with root package name */
    public final int f10063f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f10064g;

    /* renamed from: h  reason: collision with root package name */
    public final float f10065h;

    /* renamed from: i  reason: collision with root package name */
    public final float f10066i;

    /* renamed from: j  reason: collision with root package name */
    public final float f10067j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f10068k;

    /* renamed from: l  reason: collision with root package name */
    public final float f10069l;

    /* renamed from: m  reason: collision with root package name */
    private ColorStateList f10070m;

    /* renamed from: n  reason: collision with root package name */
    private float f10071n;

    /* renamed from: o  reason: collision with root package name */
    private final int f10072o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f10073p = false;

    /* renamed from: q  reason: collision with root package name */
    private Typeface f10074q;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends h.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f10075a;

        a(f fVar) {
            this.f10075a = fVar;
        }

        @Override // w.h.d
        public void d(int i8) {
            d.this.f10073p = true;
            this.f10075a.a(i8);
        }

        @Override // w.h.d
        public void e(Typeface typeface) {
            d dVar = d.this;
            dVar.f10074q = Typeface.create(typeface, dVar.f10062e);
            d.this.f10073p = true;
            this.f10075a.b(d.this.f10074q, false);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextPaint f10077a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f10078b;

        b(TextPaint textPaint, f fVar) {
            this.f10077a = textPaint;
            this.f10078b = fVar;
        }

        @Override // t1.f
        public void a(int i8) {
            this.f10078b.a(i8);
        }

        @Override // t1.f
        public void b(Typeface typeface, boolean z7) {
            d.this.p(this.f10077a, typeface);
            this.f10078b.b(typeface, z7);
        }
    }

    public d(Context context, int i8) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i8, l.f6162k6);
        l(obtainStyledAttributes.getDimension(l.f6171l6, 0.0f));
        k(c.a(context, obtainStyledAttributes, l.f6198o6));
        this.f10058a = c.a(context, obtainStyledAttributes, l.f6207p6);
        this.f10059b = c.a(context, obtainStyledAttributes, l.f6216q6);
        this.f10062e = obtainStyledAttributes.getInt(l.f6189n6, 0);
        this.f10063f = obtainStyledAttributes.getInt(l.f6180m6, 1);
        int e8 = c.e(obtainStyledAttributes, l.f6269w6, l.f6261v6);
        this.f10072o = obtainStyledAttributes.getResourceId(e8, 0);
        this.f10061d = obtainStyledAttributes.getString(e8);
        this.f10064g = obtainStyledAttributes.getBoolean(l.f6277x6, false);
        this.f10060c = c.a(context, obtainStyledAttributes, l.f6225r6);
        this.f10065h = obtainStyledAttributes.getFloat(l.f6234s6, 0.0f);
        this.f10066i = obtainStyledAttributes.getFloat(l.f6243t6, 0.0f);
        this.f10067j = obtainStyledAttributes.getFloat(l.f6252u6, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT >= 21) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i8, l.V3);
            int i9 = l.W3;
            this.f10068k = obtainStyledAttributes2.hasValue(i9);
            this.f10069l = obtainStyledAttributes2.getFloat(i9, 0.0f);
            obtainStyledAttributes2.recycle();
            return;
        }
        this.f10068k = false;
        this.f10069l = 0.0f;
    }

    private void d() {
        String str;
        if (this.f10074q == null && (str = this.f10061d) != null) {
            this.f10074q = Typeface.create(str, this.f10062e);
        }
        if (this.f10074q == null) {
            int i8 = this.f10063f;
            this.f10074q = i8 != 1 ? i8 != 2 ? i8 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f10074q = Typeface.create(this.f10074q, this.f10062e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i8 = this.f10072o;
        return (i8 != 0 ? h.c(context, i8) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f10074q;
    }

    public Typeface f(Context context) {
        if (this.f10073p) {
            return this.f10074q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g8 = h.g(context, this.f10072o);
                this.f10074q = g8;
                if (g8 != null) {
                    this.f10074q = Typeface.create(g8, this.f10062e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e8) {
                Log.d("TextAppearance", "Error loading font " + this.f10061d, e8);
            }
        }
        d();
        this.f10073p = true;
        return this.f10074q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        p(textPaint, e());
        h(context, new b(textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i8 = this.f10072o;
        if (i8 == 0) {
            this.f10073p = true;
        }
        if (this.f10073p) {
            fVar.b(this.f10074q, true);
            return;
        }
        try {
            h.i(context, i8, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f10073p = true;
            fVar.a(1);
        } catch (Exception e8) {
            Log.d("TextAppearance", "Error loading font " + this.f10061d, e8);
            this.f10073p = true;
            fVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f10070m;
    }

    public float j() {
        return this.f10071n;
    }

    public void k(ColorStateList colorStateList) {
        this.f10070m = colorStateList;
    }

    public void l(float f8) {
        this.f10071n = f8;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f10070m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f8 = this.f10067j;
        float f9 = this.f10065h;
        float f10 = this.f10066i;
        ColorStateList colorStateList2 = this.f10060c;
        textPaint.setShadowLayer(f8, f9, f10, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i8 = (~typeface.getStyle()) & this.f10062e;
        textPaint.setFakeBoldText((i8 & 1) != 0);
        textPaint.setTextSkewX((i8 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f10071n);
        if (Build.VERSION.SDK_INT >= 21 && this.f10068k) {
            textPaint.setLetterSpacing(this.f10069l);
        }
    }
}

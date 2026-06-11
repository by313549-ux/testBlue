package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import f.a;
import w.h;

/* loaded from: classes.dex */
public class y0 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1204a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f1205b;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f1206c;

    private y0(Context context, TypedArray typedArray) {
        this.f1204a = context;
        this.f1205b = typedArray;
    }

    public static y0 t(Context context, int i8, int[] iArr) {
        return new y0(context, context.obtainStyledAttributes(i8, iArr));
    }

    public static y0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new y0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static y0 v(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9) {
        return new y0(context, context.obtainStyledAttributes(attributeSet, iArr, i8, i9));
    }

    public boolean a(int i8, boolean z7) {
        return this.f1205b.getBoolean(i8, z7);
    }

    public int b(int i8, int i9) {
        return this.f1205b.getColor(i8, i9);
    }

    public ColorStateList c(int i8) {
        int resourceId;
        ColorStateList a8;
        return (!this.f1205b.hasValue(i8) || (resourceId = this.f1205b.getResourceId(i8, 0)) == 0 || (a8 = a.a(this.f1204a, resourceId)) == null) ? this.f1205b.getColorStateList(i8) : a8;
    }

    public float d(int i8, float f8) {
        return this.f1205b.getDimension(i8, f8);
    }

    public int e(int i8, int i9) {
        return this.f1205b.getDimensionPixelOffset(i8, i9);
    }

    public int f(int i8, int i9) {
        return this.f1205b.getDimensionPixelSize(i8, i9);
    }

    public Drawable g(int i8) {
        int resourceId;
        return (!this.f1205b.hasValue(i8) || (resourceId = this.f1205b.getResourceId(i8, 0)) == 0) ? this.f1205b.getDrawable(i8) : a.b(this.f1204a, resourceId);
    }

    public Drawable h(int i8) {
        int resourceId;
        if (!this.f1205b.hasValue(i8) || (resourceId = this.f1205b.getResourceId(i8, 0)) == 0) {
            return null;
        }
        return j.b().d(this.f1204a, resourceId, true);
    }

    public float i(int i8, float f8) {
        return this.f1205b.getFloat(i8, f8);
    }

    public Typeface j(int i8, int i9, h.d dVar) {
        int resourceId = this.f1205b.getResourceId(i8, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1206c == null) {
            this.f1206c = new TypedValue();
        }
        return h.h(this.f1204a, resourceId, this.f1206c, i9, dVar);
    }

    public int k(int i8, int i9) {
        return this.f1205b.getInt(i8, i9);
    }

    public int l(int i8, int i9) {
        return this.f1205b.getInteger(i8, i9);
    }

    public int m(int i8, int i9) {
        return this.f1205b.getLayoutDimension(i8, i9);
    }

    public int n(int i8, int i9) {
        return this.f1205b.getResourceId(i8, i9);
    }

    public String o(int i8) {
        return this.f1205b.getString(i8);
    }

    public CharSequence p(int i8) {
        return this.f1205b.getText(i8);
    }

    public CharSequence[] q(int i8) {
        return this.f1205b.getTextArray(i8);
    }

    public TypedArray r() {
        return this.f1205b;
    }

    public boolean s(int i8) {
        return this.f1205b.hasValue(i8);
    }

    public void w() {
        this.f1205b.recycle();
    }
}

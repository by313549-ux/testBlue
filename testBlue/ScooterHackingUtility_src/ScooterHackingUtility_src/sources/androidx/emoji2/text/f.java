package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import l0.a;

/* loaded from: classes.dex */
public class f {

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<a> f2195d = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f2196a;

    /* renamed from: b  reason: collision with root package name */
    private final l f2197b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f2198c = 0;

    /* INFO: Access modifiers changed from: package-private */
    public f(l lVar, int i8) {
        this.f2197b = lVar;
        this.f2196a = i8;
    }

    private a g() {
        ThreadLocal<a> threadLocal = f2195d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        this.f2197b.d().j(aVar, this.f2196a);
        return aVar;
    }

    public void a(Canvas canvas, float f8, float f9, Paint paint) {
        Typeface g8 = this.f2197b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g8);
        canvas.drawText(this.f2197b.c(), this.f2196a * 2, 2, f8, f9, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i8) {
        return g().h(i8);
    }

    public int c() {
        return g().i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int d() {
        return this.f2198c;
    }

    public short e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public short i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void k(boolean z7) {
        this.f2198c = z7 ? 2 : 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int c8 = c();
        for (int i8 = 0; i8 < c8; i8++) {
            sb.append(Integer.toHexString(b(i8)));
            sb.append(" ");
        }
        return sb.toString();
    }
}

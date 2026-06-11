package x;

import android.graphics.Insets;
import android.graphics.Rect;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final b f11034e = new b(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f11035a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11036b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11037c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11038d;

    private b(int i8, int i9, int i10, int i11) {
        this.f11035a = i8;
        this.f11036b = i9;
        this.f11037c = i10;
        this.f11038d = i11;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f11035a, bVar2.f11035a), Math.max(bVar.f11036b, bVar2.f11036b), Math.max(bVar.f11037c, bVar2.f11037c), Math.max(bVar.f11038d, bVar2.f11038d));
    }

    public static b b(int i8, int i9, int i10, int i11) {
        return (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) ? f11034e : new b(i8, i9, i10, i11);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return Insets.of(this.f11035a, this.f11036b, this.f11037c, this.f11038d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11038d == bVar.f11038d && this.f11035a == bVar.f11035a && this.f11037c == bVar.f11037c && this.f11036b == bVar.f11036b;
    }

    public int hashCode() {
        return (((((this.f11035a * 31) + this.f11036b) * 31) + this.f11037c) * 31) + this.f11038d;
    }

    public String toString() {
        return "Insets{left=" + this.f11035a + ", top=" + this.f11036b + ", right=" + this.f11037c + ", bottom=" + this.f11038d + '}';
    }
}

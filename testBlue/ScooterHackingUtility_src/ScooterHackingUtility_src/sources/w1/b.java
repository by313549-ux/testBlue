package w1;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final c f10885a;

    /* renamed from: b  reason: collision with root package name */
    private final float f10886b;

    public b(float f8, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f10885a;
            f8 += ((b) cVar).f10886b;
        }
        this.f10885a = cVar;
        this.f10886b = f8;
    }

    @Override // w1.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f10885a.a(rectF) + this.f10886b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10885a.equals(bVar.f10885a) && this.f10886b == bVar.f10886b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10885a, Float.valueOf(this.f10886b)});
    }
}

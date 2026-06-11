package w1;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class k implements c {

    /* renamed from: a  reason: collision with root package name */
    private final float f10931a;

    public k(float f8) {
        this.f10931a = f8;
    }

    @Override // w1.c
    public float a(RectF rectF) {
        return this.f10931a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f10931a == ((k) obj).f10931a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10931a)});
    }
}

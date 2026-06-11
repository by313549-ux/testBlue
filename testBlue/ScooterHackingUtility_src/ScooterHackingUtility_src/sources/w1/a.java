package w1;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final float f10884a;

    public a(float f8) {
        this.f10884a = f8;
    }

    @Override // w1.c
    public float a(RectF rectF) {
        return this.f10884a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f10884a == ((a) obj).f10884a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10884a)});
    }
}

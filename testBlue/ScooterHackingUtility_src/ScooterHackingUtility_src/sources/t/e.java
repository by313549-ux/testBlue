package t;

import android.view.View;
import p.c;
import p.f;

/* loaded from: classes.dex */
public abstract class e extends f {

    /* loaded from: classes.dex */
    public static class a extends e {
        @Override // t.e
        public boolean b(View view, float f8, long j8, c cVar) {
            return this.f9319h;
        }

        public boolean c(View view, c cVar, float f8, long j8, double d8, double d9) {
            view.setRotation(a(f8, j8, view, cVar) + ((float) Math.toDegrees(Math.atan2(d9, d8))));
            return this.f9319h;
        }
    }

    public float a(float f8, long j8, View view, c cVar) {
        this.f9312a.c(f8, this.f9318g);
        float[] fArr = this.f9318g;
        float f9 = fArr[1];
        if (f9 == 0.0f) {
            this.f9319h = false;
            return fArr[2];
        } else if (Float.isNaN(this.f9321j)) {
            throw null;
        } else {
            this.f9321j = (float) ((this.f9321j + (((j8 - this.f9320i) * 1.0E-9d) * f9)) % 1.0d);
            throw null;
        }
    }

    public abstract boolean b(View view, float f8, long j8, c cVar);
}

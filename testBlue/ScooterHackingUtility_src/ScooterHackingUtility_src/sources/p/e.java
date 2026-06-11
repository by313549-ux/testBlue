package p;

import java.text.DecimalFormat;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    protected a f9307a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f9308b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    protected float[] f9309c = new float[10];

    /* renamed from: d  reason: collision with root package name */
    private int f9310d;

    /* renamed from: e  reason: collision with root package name */
    private String f9311e;

    public float a(float f8) {
        return (float) this.f9307a.a(f8, 0);
    }

    public String toString() {
        String str = this.f9311e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i8 = 0; i8 < this.f9310d; i8++) {
            str = str + "[" + this.f9308b[i8] + " , " + decimalFormat.format(this.f9309c[i8]) + "] ";
        }
        return str;
    }
}

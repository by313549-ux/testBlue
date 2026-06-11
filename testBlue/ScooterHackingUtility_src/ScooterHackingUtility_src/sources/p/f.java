package p;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    protected a f9312a;

    /* renamed from: e  reason: collision with root package name */
    protected int f9316e;

    /* renamed from: f  reason: collision with root package name */
    protected String f9317f;

    /* renamed from: i  reason: collision with root package name */
    protected long f9320i;

    /* renamed from: b  reason: collision with root package name */
    protected int f9313b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected int[] f9314c = new int[10];

    /* renamed from: d  reason: collision with root package name */
    protected float[][] f9315d = (float[][]) Array.newInstance(float.class, 10, 3);

    /* renamed from: g  reason: collision with root package name */
    protected float[] f9318g = new float[3];

    /* renamed from: h  reason: collision with root package name */
    protected boolean f9319h = false;

    /* renamed from: j  reason: collision with root package name */
    protected float f9321j = Float.NaN;

    public String toString() {
        String str = this.f9317f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i8 = 0; i8 < this.f9316e; i8++) {
            str = str + "[" + this.f9314c[i8] + " , " + decimalFormat.format(this.f9315d[i8]) + "] ";
        }
        return str;
    }
}

package k2;

import java.io.Serializable;

/* loaded from: classes.dex */
public class b implements c, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private double f7327a;

    /* renamed from: c  reason: collision with root package name */
    private double f7328c;

    public b(double d8, double d9) {
        this.f7327a = d8;
        this.f7328c = d9;
    }

    @Override // k2.c
    public double getX() {
        return this.f7327a;
    }

    @Override // k2.c
    public double getY() {
        return this.f7328c;
    }

    public String toString() {
        return "[" + this.f7327a + "/" + this.f7328c + "]";
    }
}

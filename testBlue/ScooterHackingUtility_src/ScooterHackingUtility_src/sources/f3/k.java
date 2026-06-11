package f3;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class k<R> implements i<R>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final int f6525a;

    public k(int i8) {
        this.f6525a = i8;
    }

    @Override // f3.i
    public int e() {
        return this.f6525a;
    }

    public String toString() {
        String c8 = o.c(this);
        j.c(c8, "Reflection.renderLambdaToString(this)");
        return c8;
    }
}

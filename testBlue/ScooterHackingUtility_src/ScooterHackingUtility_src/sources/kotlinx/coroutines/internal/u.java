package kotlinx.coroutines.internal;

import m3.m0;

/* loaded from: classes.dex */
public abstract class u {
    public abstract d<?> a();

    public final boolean b(u uVar) {
        d<?> a8;
        d<?> a9 = a();
        return (a9 == null || (a8 = uVar.a()) == null || a9.f() >= a8.f()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return m0.a(this) + '@' + m0.b(this);
    }
}

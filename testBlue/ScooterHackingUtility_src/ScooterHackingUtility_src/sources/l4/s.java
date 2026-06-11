package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class s extends m {
    public static s i(byte[] bArr) {
        j jVar = new j(bArr);
        try {
            s C = jVar.C();
            if (jVar.available() == 0) {
                return C;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // l4.m, l4.e
    public s c() {
        return this;
    }

    @Override // l4.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && f(((e) obj).c());
    }

    abstract boolean f(s sVar);

    /* INFO: Access modifiers changed from: package-private */
    public abstract void g(q qVar);

    /* INFO: Access modifiers changed from: package-private */
    public abstract int h();

    @Override // l4.m
    public abstract int hashCode();

    /* INFO: Access modifiers changed from: package-private */
    public abstract boolean j();

    /* INFO: Access modifiers changed from: package-private */
    public s k() {
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public s l() {
        return this;
    }
}

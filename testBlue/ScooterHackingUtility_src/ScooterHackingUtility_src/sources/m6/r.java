package m6;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class r implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final int f8448a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f8449c;

    /* INFO: Access modifiers changed from: protected */
    public r(int i8, byte[] bArr) {
        this.f8448a = i8;
        this.f8449c = bArr;
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public r clone() {
        return new r(c(), d());
    }

    public int c() {
        return this.f8448a;
    }

    public byte[] d() {
        return x.c(this.f8449c);
    }
}

package m6;

import java.util.Objects;

/* loaded from: classes.dex */
final class m {

    /* renamed from: a  reason: collision with root package name */
    private final byte[][] f8412a;

    /* INFO: Access modifiers changed from: protected */
    public m(l lVar, byte[][] bArr) {
        Objects.requireNonNull(lVar, "params == null");
        Objects.requireNonNull(bArr, "publicKey == null");
        if (x.k(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        } else if (bArr.length == lVar.c()) {
            for (byte[] bArr2 : bArr) {
                if (bArr2.length != lVar.b()) {
                    throw new IllegalArgumentException("wrong publicKey format");
                }
            }
            this.f8412a = x.d(bArr);
        } else {
            throw new IllegalArgumentException("wrong publicKey size");
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[][] a() {
        return x.d(this.f8412a);
    }
}

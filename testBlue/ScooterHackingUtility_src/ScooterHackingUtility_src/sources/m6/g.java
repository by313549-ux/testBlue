package m6;

import java.util.Objects;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.Xof;

/* loaded from: classes.dex */
final class g {

    /* renamed from: a  reason: collision with root package name */
    private final Digest f8384a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8385b;

    /* INFO: Access modifiers changed from: protected */
    public g(Digest digest, int i8) {
        Objects.requireNonNull(digest, "digest == null");
        this.f8384a = digest;
        this.f8385b = i8;
    }

    private byte[] d(int i8, byte[] bArr, byte[] bArr2) {
        byte[] p8 = x.p(i8, this.f8385b);
        this.f8384a.update(p8, 0, p8.length);
        this.f8384a.update(bArr, 0, bArr.length);
        this.f8384a.update(bArr2, 0, bArr2.length);
        int i9 = this.f8385b;
        byte[] bArr3 = new byte[i9];
        Digest digest = this.f8384a;
        if (digest instanceof Xof) {
            ((Xof) digest).doFinal(bArr3, 0, i9);
        } else {
            digest.doFinal(bArr3, 0);
        }
        return bArr3;
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i8 = this.f8385b;
        if (length != i8) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == i8) {
            return d(0, bArr, bArr2);
        } else {
            throw new IllegalArgumentException("wrong in length");
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i8 = this.f8385b;
        if (length != i8) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == i8 * 2) {
            return d(1, bArr, bArr2);
        } else {
            throw new IllegalArgumentException("wrong in length");
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f8385b) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == 32) {
            return d(3, bArr, bArr2);
        } else {
            throw new IllegalArgumentException("wrong address length");
        }
    }
}

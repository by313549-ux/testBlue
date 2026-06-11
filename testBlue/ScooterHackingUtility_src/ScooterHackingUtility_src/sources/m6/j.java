package m6;

import java.util.Objects;
import m6.i;

/* loaded from: classes.dex */
final class j {

    /* renamed from: a  reason: collision with root package name */
    private final l f8398a;

    /* renamed from: b  reason: collision with root package name */
    private final g f8399b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f8400c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f8401d;

    /* INFO: Access modifiers changed from: protected */
    public j(l lVar) {
        Objects.requireNonNull(lVar, "params == null");
        this.f8398a = lVar;
        int b8 = lVar.b();
        this.f8399b = new g(lVar.a(), b8);
        this.f8400c = new byte[b8];
        this.f8401d = new byte[b8];
    }

    private byte[] a(byte[] bArr, int i8, int i9, i iVar) {
        int b8 = this.f8398a.b();
        Objects.requireNonNull(bArr, "startHash == null");
        if (bArr.length == b8) {
            Objects.requireNonNull(iVar, "otsHashAddress == null");
            Objects.requireNonNull(iVar.d(), "otsHashAddress byte array == null");
            int i10 = i8 + i9;
            if (i10 > this.f8398a.d() - 1) {
                throw new IllegalArgumentException("max chain length must not be greater than w");
            } else if (i9 == 0) {
                return bArr;
            } else {
                byte[] a8 = a(bArr, i8, i9 - 1, iVar);
                i iVar2 = (i) new i.b().g(iVar.b()).h(iVar.c()).p(iVar.g()).n(iVar.e()).o(i10 - 1).f(0).l();
                byte[] c8 = this.f8399b.c(this.f8401d, iVar2.d());
                byte[] c9 = this.f8399b.c(this.f8401d, ((i) new i.b().g(iVar2.b()).h(iVar2.c()).p(iVar2.g()).n(iVar2.e()).o(iVar2.f()).f(1).l()).d());
                byte[] bArr2 = new byte[b8];
                for (int i11 = 0; i11 < b8; i11++) {
                    bArr2[i11] = (byte) (a8[i11] ^ c9[i11]);
                }
                return this.f8399b.a(c8, bArr2);
            }
        } else {
            throw new IllegalArgumentException("startHash needs to be " + b8 + "bytes");
        }
    }

    private byte[] b(int i8) {
        if (i8 >= 0 && i8 < this.f8398a.c()) {
            return this.f8399b.c(this.f8400c, x.p(i8, 32));
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    /* INFO: Access modifiers changed from: protected */
    public g c() {
        return this.f8399b;
    }

    /* INFO: Access modifiers changed from: protected */
    public l d() {
        return this.f8398a;
    }

    /* INFO: Access modifiers changed from: protected */
    public m e(i iVar) {
        Objects.requireNonNull(iVar, "otsHashAddress == null");
        byte[][] bArr = new byte[this.f8398a.c()];
        for (int i8 = 0; i8 < this.f8398a.c(); i8++) {
            iVar = (i) new i.b().g(iVar.b()).h(iVar.c()).p(iVar.g()).n(i8).o(iVar.f()).f(iVar.a()).l();
            bArr[i8] = a(b(i8), 0, this.f8398a.d() - 1, iVar);
        }
        return new m(this.f8398a, bArr);
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[] f() {
        return x.c(this.f8401d);
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[] g(byte[] bArr, i iVar) {
        return this.f8399b.c(bArr, ((i) new i.b().g(iVar.b()).h(iVar.c()).p(iVar.g()).l()).d());
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(bArr, "secretKeySeed == null");
        if (bArr.length == this.f8398a.b()) {
            Objects.requireNonNull(bArr2, "publicSeed == null");
            if (bArr2.length == this.f8398a.b()) {
                this.f8400c = bArr;
                this.f8401d = bArr2;
                return;
            }
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
    }
}

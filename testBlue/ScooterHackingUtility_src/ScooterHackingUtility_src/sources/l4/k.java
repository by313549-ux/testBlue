package l4;

import java.math.BigInteger;
import v6.a;
import v6.h;

/* loaded from: classes.dex */
public class k extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7626a;

    public k(long j8) {
        this.f7626a = BigInteger.valueOf(j8).toByteArray();
    }

    public k(BigInteger bigInteger) {
        this.f7626a = bigInteger.toByteArray();
    }

    /* INFO: Access modifiers changed from: package-private */
    public k(byte[] bArr, boolean z7) {
        if (h.c("org.spongycastle.asn1.allow_unsafe_integer") || !p(bArr)) {
            this.f7626a = z7 ? a.e(bArr) : bArr;
            return;
        }
        throw new IllegalArgumentException("malformed integer");
    }

    public static k m(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return (k) s.i((byte[]) obj);
            } catch (Exception e8) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e8.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean p(byte[] bArr) {
        if (bArr.length > 1) {
            if (bArr[0] == 0 && (bArr[1] & 128) == 0) {
                return true;
            }
            if (bArr[0] == -1 && (bArr[1] & 128) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof k)) {
            return false;
        }
        return a.a(this.f7626a, ((k) sVar).f7626a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(2, this.f7626a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7626a.length) + 1 + this.f7626a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        int i8 = 0;
        int i9 = 0;
        while (true) {
            byte[] bArr = this.f7626a;
            if (i8 == bArr.length) {
                return i9;
            }
            i9 ^= (bArr[i8] & 255) << (i8 % 4);
            i8++;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public BigInteger n() {
        return new BigInteger(1, this.f7626a);
    }

    public BigInteger o() {
        return new BigInteger(this.f7626a);
    }

    public String toString() {
        return o().toString();
    }
}

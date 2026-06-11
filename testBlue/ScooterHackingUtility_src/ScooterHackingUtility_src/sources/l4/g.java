package l4;

import v6.a;
import v6.h;

/* loaded from: classes.dex */
public class g extends s {

    /* renamed from: c  reason: collision with root package name */
    private static g[] f7610c = new g[12];

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7611a;

    public g(byte[] bArr) {
        if (h.c("org.spongycastle.asn1.allow_unsafe_integer") || !k.p(bArr)) {
            this.f7611a = a.e(bArr);
            return;
        }
        throw new IllegalArgumentException("malformed enumerated");
    }

    /* INFO: Access modifiers changed from: package-private */
    public static g m(byte[] bArr) {
        if (bArr.length > 1) {
            return new g(bArr);
        }
        if (bArr.length != 0) {
            int i8 = bArr[0] & 255;
            g[] gVarArr = f7610c;
            if (i8 >= gVarArr.length) {
                return new g(a.e(bArr));
            }
            g gVar = gVarArr[i8];
            if (gVar != null) {
                return gVar;
            }
            g gVar2 = new g(a.e(bArr));
            gVarArr[i8] = gVar2;
            return gVar2;
        }
        throw new IllegalArgumentException("ENUMERATED has zero length");
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof g)) {
            return false;
        }
        return a.a(this.f7611a, ((g) sVar).f7611a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(10, this.f7611a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7611a.length) + 1 + this.f7611a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7611a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }
}

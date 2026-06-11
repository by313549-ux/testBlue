package g6;

import java.math.BigInteger;
import l4.a1;
import l4.f;
import l4.k;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import v6.a;

/* loaded from: classes.dex */
public class m extends l4.m {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f6821a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f6822c;

    private m(t tVar) {
        if (k.m(tVar.o(0)).o().equals(BigInteger.valueOf(0L))) {
            this.f6821a = a.e(o.m(tVar.o(1)).o());
            this.f6822c = a.e(o.m(tVar.o(2)).o());
            return;
        }
        throw new IllegalArgumentException("unknown version of sequence");
    }

    public m(byte[] bArr, byte[] bArr2) {
        this.f6821a = a.e(bArr);
        this.f6822c = a.e(bArr2);
    }

    public static m f(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(0L));
        fVar.a(new w0(this.f6821a));
        fVar.a(new w0(this.f6822c));
        return new a1(fVar);
    }

    public byte[] g() {
        return a.e(this.f6821a);
    }

    public byte[] h() {
        return a.e(this.f6822c);
    }
}

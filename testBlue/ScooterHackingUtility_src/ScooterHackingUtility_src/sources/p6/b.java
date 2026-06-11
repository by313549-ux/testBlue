package p6;

import g6.e;
import g6.g;
import java.security.PublicKey;
import l4.u0;
import v6.a;

/* loaded from: classes.dex */
public class b implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f9390a;

    /* renamed from: c  reason: collision with root package name */
    private short[][] f9391c;

    /* renamed from: d  reason: collision with root package name */
    private short[] f9392d;

    /* renamed from: e  reason: collision with root package name */
    private int f9393e;

    public b(int i8, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f9393e = i8;
        this.f9390a = sArr;
        this.f9391c = sArr2;
        this.f9392d = sArr3;
    }

    public b(t6.b bVar) {
        this(bVar.d(), bVar.a(), bVar.c(), bVar.b());
    }

    public short[][] a() {
        return this.f9390a;
    }

    public short[] c() {
        return a.j(this.f9392d);
    }

    public short[][] d() {
        short[][] sArr = new short[this.f9391c.length];
        int i8 = 0;
        while (true) {
            short[][] sArr2 = this.f9391c;
            if (i8 == sArr2.length) {
                return sArr;
            }
            sArr[i8] = a.j(sArr2[i8]);
            i8++;
        }
    }

    public int e() {
        return this.f9393e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9393e == bVar.e() && k6.a.j(this.f9390a, bVar.a()) && k6.a.j(this.f9391c, bVar.d()) && k6.a.i(this.f9392d, bVar.c());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return r6.a.a(new d5.a(e.f6760a, u0.f7666a), new g(this.f9393e, this.f9390a, this.f9391c, this.f9392d));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return (((((this.f9393e * 37) + a.C(this.f9390a)) * 37) + a.C(this.f9391c)) * 37) + a.B(this.f9392d);
    }
}

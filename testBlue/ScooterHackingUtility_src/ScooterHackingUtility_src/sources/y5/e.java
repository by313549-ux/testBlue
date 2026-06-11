package y5;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public class e implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private d f11365a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f11366b;

    /* renamed from: c  reason: collision with root package name */
    private g f11367c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f11368d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f11369e;

    public e(d dVar, g gVar, BigInteger bigInteger) {
        this.f11365a = dVar;
        this.f11367c = gVar.y();
        this.f11368d = bigInteger;
        this.f11369e = BigInteger.valueOf(1L);
        this.f11366b = null;
    }

    public e(d dVar, g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f11365a = dVar;
        this.f11367c = gVar.y();
        this.f11368d = bigInteger;
        this.f11369e = bigInteger2;
        this.f11366b = bArr;
    }

    public d a() {
        return this.f11365a;
    }

    public g b() {
        return this.f11367c;
    }

    public BigInteger c() {
        return this.f11369e;
    }

    public BigInteger d() {
        return this.f11368d;
    }

    public byte[] e() {
        return this.f11366b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return a().l(eVar.a()) && b().e(eVar.b());
    }

    public int hashCode() {
        return a().hashCode() ^ b().hashCode();
    }
}

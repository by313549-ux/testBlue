package p6;

import g6.e;
import g6.f;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import l4.u0;
import y4.c;

/* loaded from: classes.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f9384a;

    /* renamed from: c  reason: collision with root package name */
    private short[] f9385c;

    /* renamed from: d  reason: collision with root package name */
    private short[][] f9386d;

    /* renamed from: e  reason: collision with root package name */
    private short[] f9387e;

    /* renamed from: g  reason: collision with root package name */
    private j6.a[] f9388g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f9389h;

    public a(t6.a aVar) {
        this(aVar.c(), aVar.a(), aVar.d(), aVar.b(), aVar.f(), aVar.e());
    }

    public a(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, j6.a[] aVarArr) {
        this.f9384a = sArr;
        this.f9385c = sArr2;
        this.f9386d = sArr3;
        this.f9387e = sArr4;
        this.f9389h = iArr;
        this.f9388g = aVarArr;
    }

    public short[] a() {
        return this.f9385c;
    }

    public short[] c() {
        return this.f9387e;
    }

    public short[][] d() {
        return this.f9384a;
    }

    public short[][] e() {
        return this.f9386d;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        boolean z7 = ((((k6.a.j(this.f9384a, aVar.d())) && k6.a.j(this.f9386d, aVar.e())) && k6.a.i(this.f9385c, aVar.a())) && k6.a.i(this.f9387e, aVar.c())) && Arrays.equals(this.f9389h, aVar.h());
        if (this.f9388g.length != aVar.g().length) {
            return false;
        }
        for (int length = this.f9388g.length - 1; length >= 0; length--) {
            z7 &= this.f9388g[length].equals(aVar.g()[length]);
        }
        return z7;
    }

    public j6.a[] g() {
        return this.f9388g;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new c(new d5.a(e.f6760a, u0.f7666a), new f(this.f9384a, this.f9385c, this.f9386d, this.f9387e, this.f9389h, this.f9388g)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int[] h() {
        return this.f9389h;
    }

    public int hashCode() {
        int length = (((((((((this.f9388g.length * 37) + v6.a.C(this.f9384a)) * 37) + v6.a.B(this.f9385c)) * 37) + v6.a.C(this.f9386d)) * 37) + v6.a.B(this.f9387e)) * 37) + v6.a.y(this.f9389h);
        for (int length2 = this.f9388g.length - 1; length2 >= 0; length2--) {
            length = (length * 37) + this.f9388g[length2].hashCode();
        }
        return length;
    }
}

package g6;

import java.math.BigInteger;
import l4.a1;
import l4.f;
import l4.f1;
import l4.k;
import l4.m;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import l4.x;
import v6.a;

/* loaded from: classes.dex */
public class l extends m {

    /* renamed from: a  reason: collision with root package name */
    private final int f6815a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f6816c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f6817d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f6818e;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f6819g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f6820h;

    public l(int i8, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f6815a = i8;
        this.f6816c = a.e(bArr);
        this.f6817d = a.e(bArr2);
        this.f6818e = a.e(bArr3);
        this.f6819g = a.e(bArr4);
        this.f6820h = a.e(bArr5);
    }

    private l(t tVar) {
        if (!k.m(tVar.o(0)).o().equals(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        } else if (tVar.size() == 2 || tVar.size() == 3) {
            t m8 = t.m(tVar.o(1));
            this.f6815a = k.m(m8.o(0)).o().intValue();
            this.f6816c = a.e(o.m(m8.o(1)).o());
            this.f6817d = a.e(o.m(m8.o(2)).o());
            this.f6818e = a.e(o.m(m8.o(3)).o());
            this.f6819g = a.e(o.m(m8.o(4)).o());
            if (tVar.size() == 3) {
                this.f6820h = a.e(o.n(x.m(tVar.o(2)), true).o());
            } else {
                this.f6820h = null;
            }
        } else {
            throw new IllegalArgumentException("key sequence wrong size");
        }
    }

    public static l h(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(0L));
        f fVar2 = new f();
        fVar2.a(new k(this.f6815a));
        fVar2.a(new w0(this.f6816c));
        fVar2.a(new w0(this.f6817d));
        fVar2.a(new w0(this.f6818e));
        fVar2.a(new w0(this.f6819g));
        fVar.a(new a1(fVar2));
        fVar.a(new f1(true, 0, new w0(this.f6820h)));
        return new a1(fVar);
    }

    public byte[] f() {
        return a.e(this.f6820h);
    }

    public int g() {
        return this.f6815a;
    }

    public byte[] i() {
        return a.e(this.f6818e);
    }

    public byte[] j() {
        return a.e(this.f6819g);
    }

    public byte[] k() {
        return a.e(this.f6817d);
    }

    public byte[] l() {
        return a.e(this.f6816c);
    }
}

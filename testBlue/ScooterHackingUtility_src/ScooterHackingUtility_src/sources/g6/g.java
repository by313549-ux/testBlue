package g6;

import k6.a;
import l4.a1;
import l4.e;
import l4.f;
import l4.k;
import l4.m;
import l4.n;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;

/* loaded from: classes.dex */
public class g extends m {

    /* renamed from: a  reason: collision with root package name */
    private k f6794a;

    /* renamed from: c  reason: collision with root package name */
    private n f6795c;

    /* renamed from: d  reason: collision with root package name */
    private k f6796d;

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f6797e;

    /* renamed from: g  reason: collision with root package name */
    private byte[][] f6798g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f6799h;

    public g(int i8, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f6794a = new k(0L);
        this.f6796d = new k(i8);
        this.f6797e = a.c(sArr);
        this.f6798g = a.c(sArr2);
        this.f6799h = a.a(sArr3);
    }

    private g(t tVar) {
        if (tVar.o(0) instanceof k) {
            this.f6794a = k.m(tVar.o(0));
        } else {
            this.f6795c = n.r(tVar.o(0));
        }
        this.f6796d = k.m(tVar.o(1));
        t m8 = t.m(tVar.o(2));
        this.f6797e = new byte[m8.size()];
        for (int i8 = 0; i8 < m8.size(); i8++) {
            this.f6797e[i8] = o.m(m8.o(i8)).o();
        }
        t tVar2 = (t) tVar.o(3);
        this.f6798g = new byte[tVar2.size()];
        for (int i9 = 0; i9 < tVar2.size(); i9++) {
            this.f6798g[i9] = o.m(tVar2.o(i9)).o();
        }
        this.f6799h = o.m(((t) tVar.o(4)).o(0)).o();
    }

    public static g j(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        e eVar = this.f6794a;
        if (eVar == null) {
            eVar = this.f6795c;
        }
        fVar.a(eVar);
        fVar.a(this.f6796d);
        f fVar2 = new f();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            byte[][] bArr = this.f6797e;
            if (i9 >= bArr.length) {
                break;
            }
            fVar2.a(new w0(bArr[i9]));
            i9++;
        }
        fVar.a(new a1(fVar2));
        f fVar3 = new f();
        while (true) {
            byte[][] bArr2 = this.f6798g;
            if (i8 < bArr2.length) {
                fVar3.a(new w0(bArr2[i8]));
                i8++;
            } else {
                fVar.a(new a1(fVar3));
                f fVar4 = new f();
                fVar4.a(new w0(this.f6799h));
                fVar.a(new a1(fVar4));
                return new a1(fVar);
            }
        }
    }

    public short[][] f() {
        return a.d(this.f6797e);
    }

    public short[] g() {
        return a.b(this.f6799h);
    }

    public short[][] h() {
        return a.d(this.f6798g);
    }

    public int i() {
        return this.f6796d.o().intValue();
    }
}

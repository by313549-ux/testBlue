package g6;

import j6.a;
import l4.a1;
import l4.e;
import l4.k;
import l4.m;
import l4.n;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;

/* loaded from: classes.dex */
public class f extends m {

    /* renamed from: a  reason: collision with root package name */
    private k f6786a;

    /* renamed from: c  reason: collision with root package name */
    private n f6787c;

    /* renamed from: d  reason: collision with root package name */
    private byte[][] f6788d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f6789e;

    /* renamed from: g  reason: collision with root package name */
    private byte[][] f6790g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f6791h;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f6792j;

    /* renamed from: l  reason: collision with root package name */
    private a[] f6793l;

    private f(t tVar) {
        int i8 = 0;
        if (tVar.o(0) instanceof k) {
            this.f6786a = k.m(tVar.o(0));
        } else {
            this.f6787c = n.r(tVar.o(0));
        }
        t tVar2 = (t) tVar.o(1);
        this.f6788d = new byte[tVar2.size()];
        for (int i9 = 0; i9 < tVar2.size(); i9++) {
            this.f6788d[i9] = ((o) tVar2.o(i9)).o();
        }
        this.f6789e = ((o) ((t) tVar.o(2)).o(0)).o();
        t tVar3 = (t) tVar.o(3);
        this.f6790g = new byte[tVar3.size()];
        for (int i10 = 0; i10 < tVar3.size(); i10++) {
            this.f6790g[i10] = ((o) tVar3.o(i10)).o();
        }
        this.f6791h = ((o) ((t) tVar.o(4)).o(0)).o();
        this.f6792j = ((o) ((t) tVar.o(5)).o(0)).o();
        t tVar4 = (t) tVar.o(6);
        byte[][][][] bArr = new byte[tVar4.size()][][];
        byte[][][][] bArr2 = new byte[tVar4.size()][][];
        byte[][][] bArr3 = new byte[tVar4.size()][];
        byte[][] bArr4 = new byte[tVar4.size()];
        int i11 = 0;
        while (i11 < tVar4.size()) {
            t tVar5 = (t) tVar4.o(i11);
            t tVar6 = (t) tVar5.o(i8);
            bArr[i11] = new byte[tVar6.size()][];
            for (int i12 = 0; i12 < tVar6.size(); i12++) {
                t tVar7 = (t) tVar6.o(i12);
                bArr[i11][i12] = new byte[tVar7.size()];
                for (int i13 = 0; i13 < tVar7.size(); i13++) {
                    bArr[i11][i12][i13] = ((o) tVar7.o(i13)).o();
                }
            }
            t tVar8 = (t) tVar5.o(1);
            bArr2[i11] = new byte[tVar8.size()][];
            for (int i14 = 0; i14 < tVar8.size(); i14++) {
                t tVar9 = (t) tVar8.o(i14);
                bArr2[i11][i14] = new byte[tVar9.size()];
                for (int i15 = 0; i15 < tVar9.size(); i15++) {
                    bArr2[i11][i14][i15] = ((o) tVar9.o(i15)).o();
                }
            }
            t tVar10 = (t) tVar5.o(2);
            bArr3[i11] = new byte[tVar10.size()];
            for (int i16 = 0; i16 < tVar10.size(); i16++) {
                bArr3[i11][i16] = ((o) tVar10.o(i16)).o();
            }
            bArr4[i11] = ((o) tVar5.o(3)).o();
            i11++;
            i8 = 0;
        }
        int length = this.f6792j.length - 1;
        this.f6793l = new a[length];
        int i17 = 0;
        while (i17 < length) {
            byte[] bArr5 = this.f6792j;
            int i18 = i17 + 1;
            this.f6793l[i17] = new a(bArr5[i17], bArr5[i18], k6.a.f(bArr[i17]), k6.a.f(bArr2[i17]), k6.a.d(bArr3[i17]), k6.a.b(bArr4[i17]));
            i17 = i18;
        }
    }

    public f(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        this.f6786a = new k(1L);
        this.f6788d = k6.a.c(sArr);
        this.f6789e = k6.a.a(sArr2);
        this.f6790g = k6.a.c(sArr3);
        this.f6791h = k6.a.a(sArr4);
        this.f6792j = k6.a.h(iArr);
        this.f6793l = aVarArr;
    }

    public static f h(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        l4.f fVar = new l4.f();
        e eVar = this.f6786a;
        if (eVar == null) {
            eVar = this.f6787c;
        }
        fVar.a(eVar);
        l4.f fVar2 = new l4.f();
        int i8 = 0;
        while (true) {
            byte[][] bArr = this.f6788d;
            if (i8 >= bArr.length) {
                break;
            }
            fVar2.a(new w0(bArr[i8]));
            i8++;
        }
        fVar.a(new a1(fVar2));
        l4.f fVar3 = new l4.f();
        fVar3.a(new w0(this.f6789e));
        fVar.a(new a1(fVar3));
        l4.f fVar4 = new l4.f();
        int i9 = 0;
        while (true) {
            byte[][] bArr2 = this.f6790g;
            if (i9 >= bArr2.length) {
                break;
            }
            fVar4.a(new w0(bArr2[i9]));
            i9++;
        }
        fVar.a(new a1(fVar4));
        l4.f fVar5 = new l4.f();
        fVar5.a(new w0(this.f6791h));
        fVar.a(new a1(fVar5));
        l4.f fVar6 = new l4.f();
        fVar6.a(new w0(this.f6792j));
        fVar.a(new a1(fVar6));
        l4.f fVar7 = new l4.f();
        for (int i10 = 0; i10 < this.f6793l.length; i10++) {
            l4.f fVar8 = new l4.f();
            byte[][][] e8 = k6.a.e(this.f6793l[i10].a());
            l4.f fVar9 = new l4.f();
            for (int i11 = 0; i11 < e8.length; i11++) {
                l4.f fVar10 = new l4.f();
                for (int i12 = 0; i12 < e8[i11].length; i12++) {
                    fVar10.a(new w0(e8[i11][i12]));
                }
                fVar9.a(new a1(fVar10));
            }
            fVar8.a(new a1(fVar9));
            byte[][][] e9 = k6.a.e(this.f6793l[i10].b());
            l4.f fVar11 = new l4.f();
            for (int i13 = 0; i13 < e9.length; i13++) {
                l4.f fVar12 = new l4.f();
                for (int i14 = 0; i14 < e9[i13].length; i14++) {
                    fVar12.a(new w0(e9[i13][i14]));
                }
                fVar11.a(new a1(fVar12));
            }
            fVar8.a(new a1(fVar11));
            byte[][] c8 = k6.a.c(this.f6793l[i10].d());
            l4.f fVar13 = new l4.f();
            for (byte[] bArr3 : c8) {
                fVar13.a(new w0(bArr3));
            }
            fVar8.a(new a1(fVar13));
            fVar8.a(new w0(k6.a.a(this.f6793l[i10].c())));
            fVar7.a(new a1(fVar8));
        }
        fVar.a(new a1(fVar7));
        return new a1(fVar);
    }

    public short[] f() {
        return k6.a.b(this.f6789e);
    }

    public short[] g() {
        return k6.a.b(this.f6791h);
    }

    public short[][] i() {
        return k6.a.d(this.f6788d);
    }

    public short[][] j() {
        return k6.a.d(this.f6790g);
    }

    public a[] k() {
        return this.f6793l;
    }

    public int[] l() {
        return k6.a.g(this.f6792j);
    }
}

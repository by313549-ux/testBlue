package g4;

import f3.j;
import h4.c;
import java.security.MessageDigest;
import v2.g;

/* loaded from: classes.dex */
public final class x extends h {

    /* renamed from: h  reason: collision with root package name */
    private final transient byte[][] f6713h;

    /* renamed from: j  reason: collision with root package name */
    private final transient int[] f6714j;

    /* WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(byte[][] bArr, int[] iArr) {
        super(h.f6669e.g());
        j.d(bArr, "segments");
        j.d(iArr, "directory");
        this.f6713h = bArr;
        this.f6714j = iArr;
    }

    private final h G() {
        return new h(F());
    }

    @Override // g4.h
    public h A() {
        return G().A();
    }

    @Override // g4.h
    public void C(e eVar, int i8, int i9) {
        j.d(eVar, "buffer");
        int i10 = i9 + i8;
        int b8 = c.b(this, i8);
        while (i8 < i10) {
            int i11 = b8 == 0 ? 0 : D()[b8 - 1];
            int i12 = D()[E().length + b8];
            int min = Math.min(i10, (D()[b8] - i11) + i11) - i8;
            int i13 = i12 + (i8 - i11);
            v vVar = new v(E()[b8], i13, i13 + min, true, false);
            v vVar2 = eVar.f6667a;
            if (vVar2 == null) {
                vVar.f6707g = vVar;
                vVar.f6706f = vVar;
                eVar.f6667a = vVar;
            } else {
                j.b(vVar2);
                v vVar3 = vVar2.f6707g;
                j.b(vVar3);
                vVar3.c(vVar);
            }
            i8 += min;
            b8++;
        }
        eVar.S(eVar.T() + y());
    }

    public final int[] D() {
        return this.f6714j;
    }

    public final byte[][] E() {
        return this.f6713h;
    }

    public byte[] F() {
        byte[] bArr = new byte[y()];
        int length = E().length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < length) {
            int i11 = D()[length + i8];
            int i12 = D()[i8];
            int i13 = i12 - i9;
            g.c(E()[i8], bArr, i10, i11, i11 + i13);
            i10 += i13;
            i8++;
            i9 = i12;
        }
        return bArr;
    }

    @Override // g4.h
    public String a() {
        return G().a();
    }

    @Override // g4.h
    public h d(String str) {
        j.d(str, "algorithm");
        MessageDigest instance = MessageDigest.getInstance(str);
        int length = E().length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int i10 = D()[length + i8];
            int i11 = D()[i8];
            instance.update(E()[i8], i10, i11 - i9);
            i8++;
            i9 = i11;
        }
        byte[] digest = instance.digest();
        j.c(digest, "digest.digest()");
        return new h(digest);
    }

    @Override // g4.h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.y() == y() && r(0, hVar, 0, y())) {
                return true;
            }
        }
        return false;
    }

    @Override // g4.h
    public int hashCode() {
        int h8 = h();
        if (h8 != 0) {
            return h8;
        }
        int length = E().length;
        int i8 = 0;
        int i9 = 1;
        int i10 = 0;
        while (i8 < length) {
            int i11 = D()[length + i8];
            int i12 = D()[i8];
            byte[] bArr = E()[i8];
            int i13 = (i12 - i10) + i11;
            while (i11 < i13) {
                i9 = (i9 * 31) + bArr[i11];
                i11++;
            }
            i8++;
            i10 = i12;
        }
        u(i9);
        return i9;
    }

    @Override // g4.h
    public int i() {
        return D()[E().length - 1];
    }

    @Override // g4.h
    public String l() {
        return G().l();
    }

    @Override // g4.h
    public byte[] m() {
        return F();
    }

    @Override // g4.h
    public byte o(int i8) {
        c.b(D()[E().length - 1], i8, 1L);
        int b8 = c.b(this, i8);
        return E()[b8][(i8 - (b8 == 0 ? 0 : D()[b8 - 1])) + D()[E().length + b8]];
    }

    @Override // g4.h
    public boolean r(int i8, h hVar, int i9, int i10) {
        j.d(hVar, "other");
        if (i8 < 0 || i8 > y() - i10) {
            return false;
        }
        int i11 = i10 + i8;
        int b8 = c.b(this, i8);
        while (i8 < i11) {
            int i12 = b8 == 0 ? 0 : D()[b8 - 1];
            int i13 = D()[E().length + b8];
            int min = Math.min(i11, (D()[b8] - i12) + i12) - i8;
            if (!hVar.t(i9, E()[b8], i13 + (i8 - i12), min)) {
                return false;
            }
            i9 += min;
            i8 += min;
            b8++;
        }
        return true;
    }

    @Override // g4.h
    public boolean t(int i8, byte[] bArr, int i9, int i10) {
        j.d(bArr, "other");
        if (i8 < 0 || i8 > y() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int i11 = i10 + i8;
        int b8 = c.b(this, i8);
        while (i8 < i11) {
            int i12 = b8 == 0 ? 0 : D()[b8 - 1];
            int i13 = D()[E().length + b8];
            int min = Math.min(i11, (D()[b8] - i12) + i12) - i8;
            if (!c.a(E()[b8], i13 + (i8 - i12), bArr, i9, min)) {
                return false;
            }
            i9 += min;
            i8 += min;
            b8++;
        }
        return true;
    }

    @Override // g4.h
    public String toString() {
        return G().toString();
    }
}

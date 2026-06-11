package h4;

import f3.j;
import g4.b;
import g4.e;
import g4.r;
import g4.v;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a */
    private static final byte[] f6868a = b.a("0123456789abcdef");

    public static final byte[] a() {
        return f6868a;
    }

    public static final String b(e eVar, long j8) {
        String str;
        j.d(eVar, "$this$readUtf8Line");
        long j9 = 1;
        if (j8 > 0) {
            long j10 = j8 - 1;
            if (eVar.m(j10) == ((byte) 13)) {
                str = eVar.R(j10);
                j9 = 2;
                eVar.skip(j9);
                return str;
            }
        }
        str = eVar.R(j8);
        eVar.skip(j9);
        return str;
    }

    public static final int c(e eVar, r rVar, boolean z7) {
        int i8;
        int i9;
        v vVar;
        int i10;
        j.d(eVar, "$this$selectPrefix");
        j.d(rVar, "options");
        v vVar2 = eVar.f6667a;
        if (vVar2 == null) {
            return z7 ? -2 : -1;
        }
        byte[] bArr = vVar2.f6701a;
        int i11 = vVar2.f6702b;
        int i12 = vVar2.f6703c;
        int[] e8 = rVar.e();
        v vVar3 = vVar2;
        int i13 = 0;
        int i14 = -1;
        loop0: while (true) {
            int i15 = i13 + 1;
            int i16 = e8[i13];
            int i17 = i15 + 1;
            int i18 = e8[i15];
            if (i18 != -1) {
                i14 = i18;
            }
            if (vVar3 == null) {
                break;
            }
            if (i16 < 0) {
                int i19 = i17 + (i16 * (-1));
                while (true) {
                    int i20 = i11 + 1;
                    int i21 = i17 + 1;
                    if ((bArr[i11] & 255) != e8[i17]) {
                        return i14;
                    }
                    boolean z8 = i21 == i19;
                    if (i20 == i12) {
                        j.b(vVar3);
                        v vVar4 = vVar3.f6706f;
                        j.b(vVar4);
                        i10 = vVar4.f6702b;
                        byte[] bArr2 = vVar4.f6701a;
                        i9 = vVar4.f6703c;
                        if (vVar4 != vVar2) {
                            vVar = vVar4;
                            bArr = bArr2;
                        } else if (!z8) {
                            break loop0;
                        } else {
                            bArr = bArr2;
                            vVar = null;
                        }
                    } else {
                        i9 = i12;
                        i10 = i20;
                        vVar = vVar3;
                    }
                    if (z8) {
                        i8 = e8[i21];
                        i11 = i10;
                        i12 = i9;
                        vVar3 = vVar;
                        break;
                    }
                    i11 = i10;
                    i12 = i9;
                    i17 = i21;
                    vVar3 = vVar;
                }
            } else {
                i11++;
                int i22 = bArr[i11] & 255;
                int i23 = i17 + i16;
                while (i17 != i23) {
                    if (i22 == e8[i17]) {
                        i8 = e8[i17 + i16];
                        if (i11 == i12) {
                            vVar3 = vVar3.f6706f;
                            j.b(vVar3);
                            i11 = vVar3.f6702b;
                            bArr = vVar3.f6701a;
                            i12 = vVar3.f6703c;
                            if (vVar3 == vVar2) {
                                vVar3 = null;
                            }
                        }
                    } else {
                        i17++;
                    }
                }
                return i14;
            }
            if (i8 >= 0) {
                return i8;
            }
            i13 = -i8;
        }
        if (z7) {
            return -2;
        }
        return i14;
    }

    public static /* synthetic */ int d(e eVar, r rVar, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return c(eVar, rVar, z7);
    }
}

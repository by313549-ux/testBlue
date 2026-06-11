package b4;

import f3.j;
import g4.h;
import l3.p;
import u3.b;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f3690d;

    /* renamed from: e  reason: collision with root package name */
    public static final e f3691e = new e();

    /* renamed from: a  reason: collision with root package name */
    public static final h f3687a = h.f6670g.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f3688b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f3689c = new String[64];

    static {
        String s8;
        String[] strArr = new String[256];
        for (int i8 = 0; i8 < 256; i8++) {
            String binaryString = Integer.toBinaryString(i8);
            j.c(binaryString, "Integer.toBinaryString(it)");
            s8 = p.s(b.p("%8s", binaryString), ' ', '0', false, 4, null);
            strArr[i8] = s8;
        }
        f3690d = strArr;
        String[] strArr2 = f3689c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i9 = 0; i9 < 1; i9++) {
            int i10 = iArr[i9];
            String[] strArr3 = f3689c;
            strArr3[i10 | 8] = j.i(strArr3[i10], "|PADDED");
        }
        String[] strArr4 = f3689c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr2[i11];
            for (int i13 = 0; i13 < 1; i13++) {
                int i14 = iArr[i13];
                String[] strArr5 = f3689c;
                int i15 = i14 | i12;
                strArr5[i15] = strArr5[i14] + "|" + strArr5[i12];
                strArr5[i15 | 8] = strArr5[i14] + "|" + strArr5[i12] + "|PADDED";
            }
        }
        int length = f3689c.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr6 = f3689c;
            if (strArr6[i16] == null) {
                strArr6[i16] = f3690d[i16];
            }
        }
    }

    private e() {
    }

    public final String a(int i8, int i9) {
        String str;
        boolean z7;
        int i10;
        Object obj;
        String str2;
        String str3;
        String t8;
        if (i9 == 0) {
            return "";
        }
        if (!(i8 == 2 || i8 == 3)) {
            if (i8 == 4 || i8 == 6) {
                return i9 == 1 ? "ACK" : f3690d[i9];
            }
            if (!(i8 == 7 || i8 == 8)) {
                String[] strArr = f3689c;
                if (i9 < strArr.length) {
                    str = strArr[i9];
                    j.b(str);
                } else {
                    str = f3690d[i9];
                }
                if (i8 == 5 && (i9 & 4) != 0) {
                    z7 = false;
                    i10 = 4;
                    obj = null;
                    str2 = "HEADERS";
                    str3 = "PUSH_PROMISE";
                } else if (i8 != 0 || (i9 & 32) == 0) {
                    return str;
                } else {
                    z7 = false;
                    i10 = 4;
                    obj = null;
                    str2 = "PRIORITY";
                    str3 = "COMPRESSED";
                }
                t8 = p.t(str, str2, str3, z7, i10, obj);
                return t8;
            }
        }
        return f3690d[i9];
    }

    public final String b(int i8) {
        String[] strArr = f3688b;
        return i8 < strArr.length ? strArr[i8] : b.p("0x%02x", Integer.valueOf(i8));
    }

    public final String c(boolean z7, int i8, int i9, int i10, int i11) {
        return b.p("%s 0x%08x %5d %-13s %s", z7 ? "<<" : ">>", Integer.valueOf(i8), Integer.valueOf(i9), b(i10), a(i10, i11));
    }
}

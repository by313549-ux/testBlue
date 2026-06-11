package g4;

import f3.j;
import g4.h;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f6649a;

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f6650b;

    static {
        h.a aVar = h.f6670g;
        f6649a = aVar.c("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").g();
        f6650b = aVar.c("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").g();
    }

    public static final String a(byte[] bArr, byte[] bArr2) {
        j.d(bArr, "$this$encodeBase64");
        j.d(bArr2, "map");
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int i10 = i8 + 1;
            byte b8 = bArr[i8];
            int i11 = i10 + 1;
            byte b9 = bArr[i10];
            i8 = i11 + 1;
            byte b10 = bArr[i11];
            int i12 = i9 + 1;
            bArr3[i9] = bArr2[(b8 & 255) >> 2];
            int i13 = i12 + 1;
            bArr3[i12] = bArr2[((b8 & 3) << 4) | ((b9 & 255) >> 4)];
            int i14 = i13 + 1;
            bArr3[i13] = bArr2[((b9 & 15) << 2) | ((b10 & 255) >> 6)];
            i9 = i14 + 1;
            bArr3[i14] = bArr2[b10 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b11 = bArr[i8];
            int i15 = i9 + 1;
            bArr3[i9] = bArr2[(b11 & 255) >> 2];
            int i16 = i15 + 1;
            bArr3[i15] = bArr2[(b11 & 3) << 4];
            byte b12 = (byte) 61;
            bArr3[i16] = b12;
            bArr3[i16 + 1] = b12;
        } else if (length2 == 2) {
            int i17 = i8 + 1;
            byte b13 = bArr[i8];
            byte b14 = bArr[i17];
            int i18 = i9 + 1;
            bArr3[i9] = bArr2[(b13 & 255) >> 2];
            int i19 = i18 + 1;
            bArr3[i18] = bArr2[((b13 & 3) << 4) | ((b14 & 255) >> 4)];
            bArr3[i19] = bArr2[(b14 & 15) << 2];
            bArr3[i19 + 1] = (byte) 61;
        }
        return b.b(bArr3);
    }

    public static /* synthetic */ String b(byte[] bArr, byte[] bArr2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            bArr2 = f6649a;
        }
        return a(bArr, bArr2);
    }
}

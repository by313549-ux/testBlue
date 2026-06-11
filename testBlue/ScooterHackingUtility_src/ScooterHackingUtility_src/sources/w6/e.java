package w6;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class e implements b {

    /* renamed from: a  reason: collision with root package name */
    protected final byte[] f11031a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: b  reason: collision with root package name */
    protected final byte[] f11032b = new byte[128];

    public e() {
        d();
    }

    private static boolean c(char c8) {
        return c8 == '\n' || c8 == '\r' || c8 == '\t' || c8 == ' ';
    }

    @Override // w6.b
    public int a(byte[] bArr, int i8, int i9, OutputStream outputStream) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            int i11 = bArr[i10] & 255;
            outputStream.write(this.f11031a[i11 >>> 4]);
            outputStream.write(this.f11031a[i11 & 15]);
        }
        return i9 * 2;
    }

    @Override // w6.b
    public int b(String str, OutputStream outputStream) {
        int length = str.length();
        while (length > 0 && c(str.charAt(length - 1))) {
            length--;
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            while (i8 < length && c(str.charAt(i8))) {
                i8++;
            }
            int i10 = i8 + 1;
            byte b8 = this.f11032b[str.charAt(i8)];
            while (i10 < length && c(str.charAt(i10))) {
                i10++;
            }
            i8 = i10 + 1;
            byte b9 = this.f11032b[str.charAt(i10)];
            if ((b8 | b9) >= 0) {
                outputStream.write((b8 << 4) | b9);
                i9++;
            } else {
                throw new IOException("invalid characters encountered in Hex string");
            }
        }
        return i9;
    }

    protected void d() {
        int i8 = 0;
        int i9 = 0;
        while (true) {
            byte[] bArr = this.f11032b;
            if (i9 < bArr.length) {
                bArr[i9] = -1;
                i9++;
            }
        }
        while (true) {
            byte[] bArr2 = this.f11031a;
            if (i8 < bArr2.length) {
                this.f11032b[bArr2[i8]] = (byte) i8;
                i8++;
            } else {
                byte[] bArr3 = this.f11032b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
        }
    }
}

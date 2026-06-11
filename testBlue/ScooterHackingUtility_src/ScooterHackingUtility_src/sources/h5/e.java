package h5;

import java.lang.reflect.Array;
import v6.a;
import v6.g;

/* loaded from: classes.dex */
public class e implements b {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f6872a;

    /* renamed from: b  reason: collision with root package name */
    private int[][][] f6873b;

    @Override // h5.b
    public void a(byte[] bArr) {
        if (this.f6873b == null) {
            this.f6873b = (int[][][]) Array.newInstance(int.class, 32, 16, 4);
        } else if (a.a(this.f6872a, bArr)) {
            return;
        }
        this.f6872a = a.e(bArr);
        c.b(bArr, this.f6873b[1][8]);
        for (int i8 = 4; i8 >= 1; i8 >>= 1) {
            int[][][] iArr = this.f6873b;
            c.g(iArr[1][i8 + i8], iArr[1][i8]);
        }
        int[][][] iArr2 = this.f6873b;
        int i9 = 0;
        c.g(iArr2[1][1], iArr2[0][8]);
        for (int i10 = 4; i10 >= 1; i10 >>= 1) {
            int[][][] iArr3 = this.f6873b;
            c.g(iArr3[0][i10 + i10], iArr3[0][i10]);
        }
        while (true) {
            for (int i11 = 2; i11 < 16; i11 += i11) {
                for (int i12 = 1; i12 < i11; i12++) {
                    int[][][] iArr4 = this.f6873b;
                    c.n(iArr4[i9][i11], iArr4[i9][i12], iArr4[i9][i11 + i12]);
                }
            }
            i9++;
            if (i9 == 32) {
                return;
            }
            if (i9 > 1) {
                for (int i13 = 8; i13 > 0; i13 >>= 1) {
                    int[][][] iArr5 = this.f6873b;
                    c.h(iArr5[i9 - 2][i13], iArr5[i9][i13]);
                }
            }
        }
    }

    @Override // h5.b
    public void b(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i8 = 15; i8 >= 0; i8--) {
            int[][][] iArr2 = this.f6873b;
            int i9 = i8 + i8;
            int[] iArr3 = iArr2[i9][bArr[i8] & 15];
            iArr[0] = iArr[0] ^ iArr3[0];
            iArr[1] = iArr[1] ^ iArr3[1];
            iArr[2] = iArr[2] ^ iArr3[2];
            iArr[3] = iArr3[3] ^ iArr[3];
            int[] iArr4 = iArr2[i9 + 1][(bArr[i8] & 240) >>> 4];
            iArr[0] = iArr[0] ^ iArr4[0];
            iArr[1] = iArr[1] ^ iArr4[1];
            iArr[2] = iArr[2] ^ iArr4[2];
            iArr[3] = iArr[3] ^ iArr4[3];
        }
        g.e(iArr, bArr, 0);
    }
}

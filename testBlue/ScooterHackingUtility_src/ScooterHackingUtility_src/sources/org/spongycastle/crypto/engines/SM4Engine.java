package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.signers.PSSSigner;
import v6.g;

/* loaded from: classes.dex */
public class SM4Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private final int[] X = new int[4];
    private int[] rk;
    private static final byte[] Sbox = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, Byte.MIN_VALUE, -33, -108, -6, 117, -113, 63, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, 15, 75, 112, 86, -99, 53, 30, 36, 14, 94, 99, 88, -47, -94, 37, 34, 124, 59, 1, 33, 120, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, 93, -92, -101, 52, 26, 85, -83, -109, 50, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, 13, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, PSSSigner.TRAILER_IMPLICIT, Byte.MAX_VALUE, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, 49, -120, -91, -51, 123, -67, 45, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, 95, 62, -41, -53, 57, 72};
    private static final int[] CK = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};
    private static final int[] FK = {-1548633402, 1453994832, 1736282519, -1301273892};

    private int F0(int[] iArr, int i8) {
        return T((iArr[3] ^ (iArr[1] ^ iArr[2])) ^ i8) ^ iArr[0];
    }

    private int F1(int[] iArr, int i8) {
        return T((iArr[0] ^ (iArr[2] ^ iArr[3])) ^ i8) ^ iArr[1];
    }

    private int F2(int[] iArr, int i8) {
        return T((iArr[1] ^ (iArr[3] ^ iArr[0])) ^ i8) ^ iArr[2];
    }

    private int F3(int[] iArr, int i8) {
        return T((iArr[2] ^ (iArr[0] ^ iArr[1])) ^ i8) ^ iArr[3];
    }

    private int L(int i8) {
        return rotateLeft(i8, 24) ^ (((rotateLeft(i8, 2) ^ i8) ^ rotateLeft(i8, 10)) ^ rotateLeft(i8, 18));
    }

    private int L_ap(int i8) {
        return rotateLeft(i8, 23) ^ (rotateLeft(i8, 13) ^ i8);
    }

    private void R(int[] iArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i8 + 2;
        int i11 = i8 + 3;
        iArr[i8] = iArr[i8] ^ iArr[i11];
        iArr[i11] = iArr[i8] ^ iArr[i11];
        iArr[i8] = iArr[i11] ^ iArr[i8];
        iArr[i9] = iArr[i9] ^ iArr[i10];
        iArr[i10] = iArr[i9] ^ iArr[i10];
        iArr[i9] = iArr[i9] ^ iArr[i10];
    }

    private int T(int i8) {
        return L(tau(i8));
    }

    private int T_ap(int i8) {
        return L_ap(tau(i8));
    }

    private int[] expandKey(boolean z7, byte[] bArr) {
        int[] iArr = new int[32];
        int[] iArr2 = {g.a(bArr, 0), g.a(bArr, 4), g.a(bArr, 8), g.a(bArr, 12)};
        int i8 = iArr2[0];
        int[] iArr3 = FK;
        int[] iArr4 = {i8 ^ iArr3[0], iArr2[1] ^ iArr3[1], iArr2[2] ^ iArr3[2], iArr2[3] ^ iArr3[3]};
        if (z7) {
            int i9 = iArr4[0];
            int i10 = (iArr4[1] ^ iArr4[2]) ^ iArr4[3];
            int[] iArr5 = CK;
            iArr[0] = i9 ^ T_ap(i10 ^ iArr5[0]);
            iArr[1] = iArr4[1] ^ T_ap(((iArr4[2] ^ iArr4[3]) ^ iArr[0]) ^ iArr5[1]);
            iArr[2] = iArr4[2] ^ T_ap(((iArr4[3] ^ iArr[0]) ^ iArr[1]) ^ iArr5[2]);
            iArr[3] = iArr4[3] ^ T_ap(((iArr[0] ^ iArr[1]) ^ iArr[2]) ^ iArr5[3]);
            for (int i11 = 4; i11 < 32; i11++) {
                iArr[i11] = iArr[i11 - 4] ^ T_ap(((iArr[i11 - 3] ^ iArr[i11 - 2]) ^ iArr[i11 - 1]) ^ CK[i11]);
            }
        } else {
            int i12 = iArr4[0];
            int i13 = (iArr4[1] ^ iArr4[2]) ^ iArr4[3];
            int[] iArr6 = CK;
            iArr[31] = i12 ^ T_ap(i13 ^ iArr6[0]);
            iArr[30] = iArr4[1] ^ T_ap(((iArr4[2] ^ iArr4[3]) ^ iArr[31]) ^ iArr6[1]);
            iArr[29] = iArr4[2] ^ T_ap(((iArr4[3] ^ iArr[31]) ^ iArr[30]) ^ iArr6[2]);
            iArr[28] = iArr4[3] ^ T_ap(((iArr[31] ^ iArr[30]) ^ iArr[29]) ^ iArr6[3]);
            for (int i14 = 27; i14 >= 0; i14--) {
                iArr[i14] = iArr[i14 + 4] ^ T_ap(((iArr[i14 + 3] ^ iArr[i14 + 2]) ^ iArr[i14 + 1]) ^ CK[31 - i14]);
            }
        }
        return iArr;
    }

    private int rotateLeft(int i8, int i9) {
        return (i8 >>> (-i9)) | (i8 << i9);
    }

    private int tau(int i8) {
        byte[] bArr = Sbox;
        return (bArr[i8 & 255] & 255) | ((bArr[(i8 >> 24) & 255] & 255) << 24) | ((bArr[(i8 >> 16) & 255] & 255) << 16) | ((bArr[(i8 >> 8) & 255] & 255) << 8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "SM4";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            if (key.length == 16) {
                this.rk = expandKey(z7, key);
                return;
            }
            throw new IllegalArgumentException("SM4 requires a 128 bit key");
        }
        throw new IllegalArgumentException("invalid parameter passed to SM4 init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (this.rk == null) {
            throw new IllegalStateException("SM4 not initialised");
        } else if (i8 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 16 <= bArr2.length) {
            this.X[0] = g.a(bArr, i8);
            this.X[1] = g.a(bArr, i8 + 4);
            this.X[2] = g.a(bArr, i8 + 8);
            this.X[3] = g.a(bArr, i8 + 12);
            for (int i10 = 0; i10 < 32; i10 += 4) {
                int[] iArr = this.X;
                iArr[0] = F0(iArr, this.rk[i10]);
                int[] iArr2 = this.X;
                iArr2[1] = F1(iArr2, this.rk[i10 + 1]);
                int[] iArr3 = this.X;
                iArr3[2] = F2(iArr3, this.rk[i10 + 2]);
                int[] iArr4 = this.X;
                iArr4[3] = F3(iArr4, this.rk[i10 + 3]);
            }
            R(this.X, 0);
            g.d(this.X[0], bArr2, i9);
            g.d(this.X[1], bArr2, i9 + 4);
            g.d(this.X[2], bArr2, i9 + 8);
            g.d(this.X[3], bArr2, i9 + 12);
            return 16;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}

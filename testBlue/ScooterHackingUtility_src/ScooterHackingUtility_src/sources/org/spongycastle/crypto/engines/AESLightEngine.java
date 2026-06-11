package org.spongycastle.crypto.engines;

import d.j;
import java.lang.reflect.Array;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.signers.PSSSigner;
import v6.g;

/* loaded from: classes.dex */
public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;

    /* renamed from: m1  reason: collision with root package name */
    private static final int f9174m1 = -2139062144;

    /* renamed from: m2  reason: collision with root package name */
    private static final int f9175m2 = 2139062143;

    /* renamed from: m3  reason: collision with root package name */
    private static final int f9176m3 = 27;

    /* renamed from: m4  reason: collision with root package name */
    private static final int f9177m4 = -1061109568;

    /* renamed from: m5  reason: collision with root package name */
    private static final int f9178m5 = 1061109567;
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;
    private static final byte[] S = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, Byte.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, PSSSigner.TRAILER_IMPLICIT, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
    private static final byte[] Si = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, Byte.MAX_VALUE, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, j.L0, 250, 239, 197, 145};

    private static int FFmulX(int i8) {
        return (((i8 & f9174m1) >>> 7) * 27) ^ ((f9175m2 & i8) << 1);
    }

    private static int FFmulX2(int i8) {
        int i9 = i8 & f9177m4;
        int i10 = i9 ^ (i9 >>> 1);
        return (i10 >>> 5) ^ (((f9178m5 & i8) << 2) ^ (i10 >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i8 = this.C0;
        int i9 = this.ROUNDS;
        int i10 = i8 ^ iArr[i9][0];
        int i11 = this.C1 ^ iArr[i9][1];
        int i12 = this.C2 ^ iArr[i9][2];
        int i13 = i9 - 1;
        int i14 = iArr[i9][3] ^ this.C3;
        while (true) {
            byte[] bArr = Si;
            int i15 = i10 & 255;
            if (i13 > 1) {
                int inv_mcol = inv_mcol((((bArr[i15] & 255) ^ ((bArr[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr[(i11 >> 24) & 255] << 24)) ^ iArr[i13][0];
                int inv_mcol2 = inv_mcol((((bArr[i11 & 255] & 255) ^ ((bArr[(i10 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr[(i12 >> 24) & 255] << 24)) ^ iArr[i13][1];
                int inv_mcol3 = inv_mcol((((bArr[i12 & 255] & 255) ^ ((bArr[(i11 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i10 >> 16) & 255] & 255) << 16)) ^ (bArr[(i14 >> 24) & 255] << 24)) ^ iArr[i13][2];
                int i16 = i13 - 1;
                int inv_mcol4 = inv_mcol((bArr[(i10 >> 24) & 255] << 24) ^ (((bArr[i14 & 255] & 255) ^ ((bArr[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i11 >> 16) & 255] & 255) << 16))) ^ iArr[i13][3];
                i10 = inv_mcol((((bArr[inv_mcol & 255] & 255) ^ ((bArr[(inv_mcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol2 >> 24) & 255] << 24)) ^ iArr[i16][0];
                i11 = inv_mcol((((bArr[inv_mcol2 & 255] & 255) ^ ((bArr[(inv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol3 >> 24) & 255] << 24)) ^ iArr[i16][1];
                i12 = inv_mcol((((bArr[inv_mcol3 & 255] & 255) ^ ((bArr[(inv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol4 >> 24) & 255] << 24)) ^ iArr[i16][2];
                i13 = i16 - 1;
                i14 = iArr[i16][3] ^ inv_mcol((((bArr[inv_mcol4 & 255] & 255) ^ ((bArr[(inv_mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol >> 24) & 255] << 24));
            } else {
                int inv_mcol5 = inv_mcol((((bArr[i15] & 255) ^ ((bArr[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr[(i11 >> 24) & 255] << 24)) ^ iArr[i13][0];
                int inv_mcol6 = inv_mcol((((bArr[i11 & 255] & 255) ^ ((bArr[(i10 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr[(i12 >> 24) & 255] << 24)) ^ iArr[i13][1];
                int inv_mcol7 = inv_mcol((((bArr[i12 & 255] & 255) ^ ((bArr[(i11 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i10 >> 16) & 255] & 255) << 16)) ^ (bArr[(i14 >> 24) & 255] << 24)) ^ iArr[i13][2];
                int inv_mcol8 = inv_mcol((bArr[(i10 >> 24) & 255] << 24) ^ (((bArr[i14 & 255] & 255) ^ ((bArr[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i11 >> 16) & 255] & 255) << 16))) ^ iArr[i13][3];
                this.C0 = ((((bArr[inv_mcol5 & 255] & 255) ^ ((bArr[(inv_mcol8 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol7 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol6 >> 24) & 255] << 24)) ^ iArr[0][0];
                this.C1 = ((((bArr[inv_mcol6 & 255] & 255) ^ ((bArr[(inv_mcol5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol8 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol7 >> 24) & 255] << 24)) ^ iArr[0][1];
                this.C2 = ((((bArr[inv_mcol7 & 255] & 255) ^ ((bArr[(inv_mcol6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol5 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol8 >> 24) & 255] << 24)) ^ iArr[0][2];
                this.C3 = iArr[0][3] ^ ((((bArr[inv_mcol8 & 255] & 255) ^ ((bArr[(inv_mcol7 >> 8) & 255] & 255) << 8)) ^ ((bArr[(inv_mcol6 >> 16) & 255] & 255) << 16)) ^ (bArr[(inv_mcol5 >> 24) & 255] << 24));
                return;
            }
        }
    }

    private void encryptBlock(int[][] iArr) {
        int i8 = this.C0 ^ iArr[0][0];
        int i9 = this.C1 ^ iArr[0][1];
        int i10 = this.C2 ^ iArr[0][2];
        int i11 = this.C3 ^ iArr[0][3];
        int i12 = 1;
        while (i12 < this.ROUNDS - 1) {
            byte[] bArr = S;
            int mcol = mcol((((bArr[i8 & 255] & 255) ^ ((bArr[(i9 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i10 >> 16) & 255] & 255) << 16)) ^ (bArr[(i11 >> 24) & 255] << 24)) ^ iArr[i12][0];
            int mcol2 = mcol((((bArr[i9 & 255] & 255) ^ ((bArr[(i10 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i11 >> 16) & 255] & 255) << 16)) ^ (bArr[(i8 >> 24) & 255] << 24)) ^ iArr[i12][1];
            int mcol3 = mcol((((bArr[i10 & 255] & 255) ^ ((bArr[(i11 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i8 >> 16) & 255] & 255) << 16)) ^ (bArr[(i9 >> 24) & 255] << 24)) ^ iArr[i12][2];
            int i13 = i12 + 1;
            int mcol4 = mcol(((((bArr[(i8 >> 8) & 255] & 255) << 8) ^ (bArr[i11 & 255] & 255)) ^ ((bArr[(i9 >> 16) & 255] & 255) << 16)) ^ (bArr[(i10 >> 24) & 255] << 24)) ^ iArr[i12][3];
            i8 = mcol((((bArr[mcol & 255] & 255) ^ ((bArr[(mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(mcol4 >> 24) & 255] << 24)) ^ iArr[i13][0];
            i9 = mcol((((bArr[mcol2 & 255] & 255) ^ ((bArr[(mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(mcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(mcol >> 24) & 255] << 24)) ^ iArr[i13][1];
            i10 = mcol((((bArr[mcol3 & 255] & 255) ^ ((bArr[(mcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(mcol >> 16) & 255] & 255) << 16)) ^ (bArr[(mcol2 >> 24) & 255] << 24)) ^ iArr[i13][2];
            i12 = i13 + 1;
            i11 = mcol((((bArr[mcol4 & 255] & 255) ^ ((bArr[(mcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr[(mcol3 >> 24) & 255] << 24)) ^ iArr[i13][3];
        }
        byte[] bArr2 = S;
        int mcol5 = mcol((((bArr2[i8 & 255] & 255) ^ ((bArr2[(i9 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i10 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i11 >> 24) & 255] << 24)) ^ iArr[i12][0];
        int mcol6 = mcol((((bArr2[i9 & 255] & 255) ^ ((bArr2[(i10 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i11 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i8 >> 24) & 255] << 24)) ^ iArr[i12][1];
        int mcol7 = mcol((((bArr2[i10 & 255] & 255) ^ ((bArr2[(i11 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i8 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i9 >> 24) & 255] << 24)) ^ iArr[i12][2];
        int i14 = i12 + 1;
        int mcol8 = mcol(((((bArr2[(i8 >> 8) & 255] & 255) << 8) ^ (bArr2[i11 & 255] & 255)) ^ ((bArr2[(i9 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i10 >> 24) & 255] << 24)) ^ iArr[i12][3];
        this.C0 = iArr[i14][0] ^ ((((bArr2[mcol5 & 255] & 255) ^ ((bArr2[(mcol6 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(mcol7 >> 16) & 255] & 255) << 16)) ^ (bArr2[(mcol8 >> 24) & 255] << 24));
        this.C1 = ((((bArr2[mcol6 & 255] & 255) ^ ((bArr2[(mcol7 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(mcol8 >> 16) & 255] & 255) << 16)) ^ (bArr2[(mcol5 >> 24) & 255] << 24)) ^ iArr[i14][1];
        this.C2 = ((((bArr2[mcol7 & 255] & 255) ^ ((bArr2[(mcol8 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(mcol5 >> 16) & 255] & 255) << 16)) ^ (bArr2[(mcol6 >> 24) & 255] << 24)) ^ iArr[i14][2];
        this.C3 = iArr[i14][3] ^ ((((bArr2[mcol8 & 255] & 255) ^ ((bArr2[(mcol5 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(mcol6 >> 16) & 255] & 255) << 16)) ^ (bArr2[(mcol7 >> 24) & 255] << 24));
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z7) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i8 = length >> 2;
        int i9 = i8 + 6;
        this.ROUNDS = i9;
        int[][] iArr = (int[][]) Array.newInstance(int.class, i9 + 1, 4);
        if (i8 == 4) {
            int j8 = g.j(bArr, 0);
            iArr[0][0] = j8;
            int j9 = g.j(bArr, 4);
            iArr[0][1] = j9;
            int j10 = g.j(bArr, 8);
            iArr[0][2] = j10;
            int j11 = g.j(bArr, 12);
            iArr[0][3] = j11;
            for (int i10 = 1; i10 <= 10; i10++) {
                j8 ^= subWord(shift(j11, 8)) ^ rcon[i10 - 1];
                iArr[i10][0] = j8;
                j9 ^= j8;
                iArr[i10][1] = j9;
                j10 ^= j9;
                iArr[i10][2] = j10;
                j11 ^= j10;
                iArr[i10][3] = j11;
            }
        } else if (i8 == 6) {
            int j12 = g.j(bArr, 0);
            iArr[0][0] = j12;
            int j13 = g.j(bArr, 4);
            iArr[0][1] = j13;
            int j14 = g.j(bArr, 8);
            iArr[0][2] = j14;
            int j15 = g.j(bArr, 12);
            iArr[0][3] = j15;
            int j16 = g.j(bArr, 16);
            iArr[1][0] = j16;
            int j17 = g.j(bArr, 20);
            iArr[1][1] = j17;
            int subWord = j12 ^ (subWord(shift(j17, 8)) ^ 1);
            iArr[1][2] = subWord;
            int i11 = j13 ^ subWord;
            iArr[1][3] = i11;
            int i12 = j14 ^ i11;
            iArr[2][0] = i12;
            int i13 = j15 ^ i12;
            iArr[2][1] = i13;
            int i14 = j16 ^ i13;
            iArr[2][2] = i14;
            int i15 = j17 ^ i14;
            iArr[2][3] = i15;
            int i16 = 2;
            for (int i17 = 3; i17 < 12; i17 += 3) {
                int subWord2 = subWord(shift(i15, 8)) ^ i16;
                int i18 = i16 << 1;
                int i19 = subWord ^ subWord2;
                iArr[i17][0] = i19;
                int i20 = i11 ^ i19;
                iArr[i17][1] = i20;
                int i21 = i12 ^ i20;
                iArr[i17][2] = i21;
                int i22 = i13 ^ i21;
                iArr[i17][3] = i22;
                int i23 = i14 ^ i22;
                int i24 = i17 + 1;
                iArr[i24][0] = i23;
                int i25 = i15 ^ i23;
                iArr[i24][1] = i25;
                int subWord3 = subWord(shift(i25, 8)) ^ i18;
                i16 = i18 << 1;
                subWord = i19 ^ subWord3;
                iArr[i24][2] = subWord;
                i11 = i20 ^ subWord;
                iArr[i24][3] = i11;
                i12 = i21 ^ i11;
                int i26 = i17 + 2;
                iArr[i26][0] = i12;
                i13 = i22 ^ i12;
                iArr[i26][1] = i13;
                i14 = i23 ^ i13;
                iArr[i26][2] = i14;
                i15 = i25 ^ i14;
                iArr[i26][3] = i15;
            }
            int subWord4 = (subWord(shift(i15, 8)) ^ i16) ^ subWord;
            iArr[12][0] = subWord4;
            int i27 = subWord4 ^ i11;
            iArr[12][1] = i27;
            int i28 = i27 ^ i12;
            iArr[12][2] = i28;
            iArr[12][3] = i28 ^ i13;
        } else if (i8 == 8) {
            int j18 = g.j(bArr, 0);
            iArr[0][0] = j18;
            int j19 = g.j(bArr, 4);
            iArr[0][1] = j19;
            int j20 = g.j(bArr, 8);
            iArr[0][2] = j20;
            int j21 = g.j(bArr, 12);
            iArr[0][3] = j21;
            int j22 = g.j(bArr, 16);
            iArr[1][0] = j22;
            int j23 = g.j(bArr, 20);
            iArr[1][1] = j23;
            int j24 = g.j(bArr, 24);
            iArr[1][2] = j24;
            int j25 = g.j(bArr, 28);
            iArr[1][3] = j25;
            int i29 = 1;
            for (int i30 = 2; i30 < 14; i30 += 2) {
                int subWord5 = subWord(shift(j25, 8)) ^ i29;
                i29 <<= 1;
                j18 ^= subWord5;
                iArr[i30][0] = j18;
                j19 ^= j18;
                iArr[i30][1] = j19;
                j20 ^= j19;
                iArr[i30][2] = j20;
                j21 ^= j20;
                iArr[i30][3] = j21;
                j22 ^= subWord(j21);
                int i31 = i30 + 1;
                iArr[i31][0] = j22;
                j23 ^= j22;
                iArr[i31][1] = j23;
                j24 ^= j23;
                iArr[i31][2] = j24;
                j25 ^= j24;
                iArr[i31][3] = j25;
            }
            int subWord6 = (subWord(shift(j25, 8)) ^ i29) ^ j18;
            iArr[14][0] = subWord6;
            int i32 = subWord6 ^ j19;
            iArr[14][1] = i32;
            int i33 = i32 ^ j20;
            iArr[14][2] = i33;
            iArr[14][3] = i33 ^ j21;
        } else {
            throw new IllegalStateException("Should never get here");
        }
        if (!z7) {
            for (int i34 = 1; i34 < this.ROUNDS; i34++) {
                for (int i35 = 0; i35 < 4; i35++) {
                    iArr[i34][i35] = inv_mcol(iArr[i34][i35]);
                }
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i8) {
        int shift = shift(i8, 8) ^ i8;
        int FFmulX = i8 ^ FFmulX(shift);
        int FFmulX2 = shift ^ FFmulX2(FFmulX);
        return FFmulX ^ (FFmulX2 ^ shift(FFmulX2, 16));
    }

    private static int mcol(int i8) {
        int shift = shift(i8, 8);
        int i9 = i8 ^ shift;
        return FFmulX(i9) ^ (shift ^ shift(i9, 16));
    }

    private void packBlock(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = this.C0;
        bArr[i8] = (byte) i10;
        int i11 = i9 + 1;
        bArr[i9] = (byte) (i10 >> 8);
        int i12 = i11 + 1;
        bArr[i11] = (byte) (i10 >> 16);
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i10 >> 24);
        int i14 = i13 + 1;
        int i15 = this.C1;
        bArr[i13] = (byte) i15;
        int i16 = i14 + 1;
        bArr[i14] = (byte) (i15 >> 8);
        int i17 = i16 + 1;
        bArr[i16] = (byte) (i15 >> 16);
        int i18 = i17 + 1;
        bArr[i17] = (byte) (i15 >> 24);
        int i19 = i18 + 1;
        int i20 = this.C2;
        bArr[i18] = (byte) i20;
        int i21 = i19 + 1;
        bArr[i19] = (byte) (i20 >> 8);
        int i22 = i21 + 1;
        bArr[i21] = (byte) (i20 >> 16);
        int i23 = i22 + 1;
        bArr[i22] = (byte) (i20 >> 24);
        int i24 = i23 + 1;
        int i25 = this.C3;
        bArr[i23] = (byte) i25;
        int i26 = i24 + 1;
        bArr[i24] = (byte) (i25 >> 8);
        bArr[i26] = (byte) (i25 >> 16);
        bArr[i26 + 1] = (byte) (i25 >> 24);
    }

    private static int shift(int i8, int i9) {
        return (i8 << (-i9)) | (i8 >>> i9);
    }

    private static int subWord(int i8) {
        byte[] bArr = S;
        return (bArr[(i8 >> 24) & 255] << 24) | (bArr[i8 & 255] & 255) | ((bArr[(i8 >> 8) & 255] & 255) << 8) | ((bArr[(i8 >> 16) & 255] & 255) << 16);
    }

    private void unpackBlock(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = bArr[i8] & 255;
        this.C0 = i10;
        int i11 = i9 + 1;
        int i12 = i10 | ((bArr[i9] & 255) << 8);
        this.C0 = i12;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i11] & 255) << 16);
        this.C0 = i14;
        int i15 = i13 + 1;
        this.C0 = i14 | (bArr[i13] << 24);
        int i16 = i15 + 1;
        int i17 = bArr[i15] & 255;
        this.C1 = i17;
        int i18 = i16 + 1;
        int i19 = ((bArr[i16] & 255) << 8) | i17;
        this.C1 = i19;
        int i20 = i18 + 1;
        int i21 = i19 | ((bArr[i18] & 255) << 16);
        this.C1 = i21;
        int i22 = i20 + 1;
        this.C1 = i21 | (bArr[i20] << 24);
        int i23 = i22 + 1;
        int i24 = bArr[i22] & 255;
        this.C2 = i24;
        int i25 = i23 + 1;
        int i26 = ((bArr[i23] & 255) << 8) | i24;
        this.C2 = i26;
        int i27 = i25 + 1;
        int i28 = i26 | ((bArr[i25] & 255) << 16);
        this.C2 = i28;
        int i29 = i27 + 1;
        this.C2 = i28 | (bArr[i27] << 24);
        int i30 = i29 + 1;
        int i31 = bArr[i29] & 255;
        this.C3 = i31;
        int i32 = i30 + 1;
        int i33 = ((bArr[i30] & 255) << 8) | i31;
        this.C3 = i33;
        int i34 = i33 | ((bArr[i32] & 255) << 16);
        this.C3 = i34;
        this.C3 = (bArr[i32 + 1] << 24) | i34;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "AES";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z7);
            this.forEncryption = z7;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (this.WorkingKey == null) {
            throw new IllegalStateException("AES engine not initialised");
        } else if (i8 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 16 <= bArr2.length) {
            boolean z7 = this.forEncryption;
            unpackBlock(bArr, i8);
            int[][] iArr = this.WorkingKey;
            if (z7) {
                encryptBlock(iArr);
            } else {
                decryptBlock(iArr);
            }
            packBlock(bArr2, i9);
            return 16;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}

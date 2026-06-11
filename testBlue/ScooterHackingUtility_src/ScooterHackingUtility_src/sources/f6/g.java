package f6;

import java.math.BigInteger;

/* loaded from: classes.dex */
public abstract class g {
    public static int A(int[] iArr, int[] iArr2, int[] iArr3) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j8 = 4294967295L;
        long j9 = iArr2[0] & 4294967295L;
        long j10 = iArr2[1] & 4294967295L;
        long j11 = iArr2[2] & 4294967295L;
        long j12 = iArr2[3] & 4294967295L;
        long j13 = iArr2[4] & 4294967295L;
        long j14 = iArr2[5] & 4294967295L;
        long j15 = iArr2[6] & 4294967295L;
        long j16 = iArr2[7] & 4294967295L;
        long j17 = 0;
        int i16 = 0;
        while (i16 < 8) {
            long j18 = iArr[i16] & j8;
            long j19 = (j18 * j9) + (iArr3[i8] & j8) + 0;
            iArr3[i16 + 0] = (int) j19;
            int i17 = i16 + 1;
            long j20 = (j19 >>> 32) + (j18 * j10) + (iArr3[i17] & j8);
            iArr3[i17] = (int) j20;
            long j21 = (j20 >>> 32) + (j18 * j11) + (iArr3[i9] & j8);
            iArr3[i16 + 2] = (int) j21;
            long j22 = (j21 >>> 32) + (j18 * j12) + (iArr3[i10] & j8);
            iArr3[i16 + 3] = (int) j22;
            long j23 = (j22 >>> 32) + (j18 * j13) + (iArr3[i11] & j8);
            iArr3[i16 + 4] = (int) j23;
            long j24 = (j23 >>> 32) + (j18 * j14) + (iArr3[i12] & j8);
            iArr3[i16 + 5] = (int) j24;
            long j25 = (j24 >>> 32) + (j18 * j15) + (iArr3[i13] & j8);
            iArr3[i16 + 6] = (int) j25;
            long j26 = (j25 >>> 32) + (j18 * j16) + (iArr3[i14] & j8);
            iArr3[i16 + 7] = (int) j26;
            long j27 = (j26 >>> 32) + j17 + (iArr3[i15] & j8);
            iArr3[i16 + 8] = (int) j27;
            j17 = j27 >>> 32;
            i16 = i17;
            j16 = j16;
            j14 = j14;
            j10 = j10;
            j8 = 4294967295L;
        }
        return (int) j17;
    }

    public static int B(int i8, int[] iArr, int[] iArr2) {
        long j8 = i8 & 4294967295L;
        long j9 = ((iArr2[0] & 4294967295L) * j8) + (iArr[0] & 4294967295L) + 0;
        iArr2[0] = (int) j9;
        long j10 = (j9 >>> 32) + ((iArr2[1] & 4294967295L) * j8) + (iArr[1] & 4294967295L);
        iArr2[1] = (int) j10;
        long j11 = (j10 >>> 32) + ((iArr2[2] & 4294967295L) * j8) + (iArr[2] & 4294967295L);
        iArr2[2] = (int) j11;
        long j12 = (j11 >>> 32) + ((iArr2[3] & 4294967295L) * j8) + (iArr[3] & 4294967295L);
        iArr2[3] = (int) j12;
        long j13 = (j12 >>> 32) + ((iArr2[4] & 4294967295L) * j8) + (iArr[4] & 4294967295L);
        iArr2[4] = (int) j13;
        long j14 = (j13 >>> 32) + ((iArr2[5] & 4294967295L) * j8) + (iArr[5] & 4294967295L);
        iArr2[5] = (int) j14;
        long j15 = (j14 >>> 32) + ((iArr2[6] & 4294967295L) * j8) + (iArr[6] & 4294967295L);
        iArr2[6] = (int) j15;
        long j16 = (j15 >>> 32) + (j8 * (iArr2[7] & 4294967295L)) + (4294967295L & iArr[7]);
        iArr2[7] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static void C(int[] iArr, int i8, int[] iArr2, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        long j8 = iArr[i8 + 0] & 4294967295L;
        int i23 = 0;
        int i24 = 16;
        int i25 = 7;
        while (true) {
            int i26 = i25 - 1;
            long j9 = iArr[i8 + i25] & 4294967295L;
            long j10 = j9 * j9;
            int i27 = i24 - 1;
            iArr2[i9 + i27] = (i23 << 31) | ((int) (j10 >>> 33));
            i24 = i27 - 1;
            iArr2[i9 + i24] = (int) (j10 >>> 1);
            i23 = (int) j10;
            if (i26 <= 0) {
                long j11 = j8 * j8;
                iArr2[i9 + 0] = (int) j11;
                long j12 = iArr[i8 + 1] & 4294967295L;
                long j13 = (((i23 << 31) & 4294967295L) | (j11 >>> 33)) + (j12 * j8);
                int i28 = (int) j13;
                iArr2[i9 + 1] = (i28 << 1) | (((int) (j11 >>> 32)) & 1);
                int i29 = i28 >>> 31;
                long j14 = (iArr2[i10] & 4294967295L) + (j13 >>> 32);
                long j15 = iArr[i8 + 2] & 4294967295L;
                long j16 = j14 + (j15 * j8);
                int i30 = (int) j16;
                iArr2[i9 + 2] = (i30 << 1) | i29;
                int i31 = i30 >>> 31;
                long j17 = (iArr2[i11] & 4294967295L) + (j16 >>> 32) + (j15 * j12);
                long j18 = (iArr2[i12] & 4294967295L) + (j17 >>> 32);
                long j19 = iArr[i8 + 3] & 4294967295L;
                long j20 = (iArr2[i13] & 4294967295L) + (j18 >>> 32);
                long j21 = (iArr2[i14] & 4294967295L) + (j20 >>> 32);
                long j22 = (j17 & 4294967295L) + (j19 * j8);
                int i32 = (int) j22;
                iArr2[i9 + 3] = (i32 << 1) | i31;
                long j23 = (j18 & 4294967295L) + (j22 >>> 32) + (j19 * j12);
                long j24 = (j20 & 4294967295L) + (j23 >>> 32) + (j19 * j15);
                long j25 = j21 + (j24 >>> 32);
                long j26 = j24 & 4294967295L;
                long j27 = iArr[i8 + 4] & 4294967295L;
                long j28 = (iArr2[i15] & 4294967295L) + (j25 >>> 32);
                long j29 = j25 & 4294967295L;
                long j30 = (j23 & 4294967295L) + (j27 * j8);
                int i33 = (int) j30;
                iArr2[i9 + 4] = (i32 >>> 31) | (i33 << 1);
                int i34 = i33 >>> 31;
                long j31 = j26 + (j30 >>> 32) + (j27 * j12);
                long j32 = j29 + (j31 >>> 32) + (j27 * j15);
                long j33 = (j28 & 4294967295L) + (j32 >>> 32) + (j27 * j19);
                long j34 = (iArr2[i16] & 4294967295L) + (j28 >>> 32) + (j33 >>> 32);
                long j35 = j33 & 4294967295L;
                long j36 = iArr[i8 + 5] & 4294967295L;
                long j37 = (iArr2[i17] & 4294967295L) + (j34 >>> 32);
                long j38 = (j31 & 4294967295L) + (j36 * j8);
                int i35 = (int) j38;
                iArr2[i9 + 5] = i34 | (i35 << 1);
                int i36 = i35 >>> 31;
                long j39 = (j32 & 4294967295L) + (j38 >>> 32) + (j36 * j12);
                long j40 = j35 + (j39 >>> 32) + (j36 * j15);
                long j41 = (j34 & 4294967295L) + (j40 >>> 32) + (j36 * j19);
                long j42 = (j37 & 4294967295L) + (j41 >>> 32) + (j36 * j27);
                long j43 = j41 & 4294967295L;
                long j44 = (iArr2[i18] & 4294967295L) + (j37 >>> 32) + (j42 >>> 32);
                long j45 = j42 & 4294967295L;
                long j46 = iArr[i8 + 6] & 4294967295L;
                long j47 = (iArr2[i19] & 4294967295L) + (j44 >>> 32);
                long j48 = j44 & 4294967295L;
                long j49 = (iArr2[i20] & 4294967295L) + (j47 >>> 32);
                long j50 = (j39 & 4294967295L) + (j46 * j8);
                int i37 = (int) j50;
                iArr2[i9 + 6] = i36 | (i37 << 1);
                int i38 = i37 >>> 31;
                long j51 = (j40 & 4294967295L) + (j50 >>> 32) + (j46 * j12);
                long j52 = j43 + (j51 >>> 32) + (j46 * j15);
                long j53 = j45 + (j52 >>> 32) + (j46 * j19);
                long j54 = j52 & 4294967295L;
                long j55 = j48 + (j53 >>> 32) + (j46 * j27);
                long j56 = (j47 & 4294967295L) + (j55 >>> 32) + (j46 * j36);
                long j57 = j49 + (j56 >>> 32);
                long j58 = j56 & 4294967295L;
                long j59 = iArr[i8 + 7] & 4294967295L;
                long j60 = (iArr2[i21] & 4294967295L) + (j57 >>> 32);
                long j61 = (j51 & 4294967295L) + (j8 * j59);
                int i39 = (int) j61;
                iArr2[i9 + 7] = (i39 << 1) | i38;
                long j62 = j54 + (j61 >>> 32) + (j59 * j12);
                long j63 = (j53 & 4294967295L) + (j62 >>> 32) + (j59 * j15);
                long j64 = (j55 & 4294967295L) + (j63 >>> 32) + (j59 * j19);
                long j65 = j58 + (j64 >>> 32) + (j59 * j27);
                long j66 = (j57 & 4294967295L) + (j65 >>> 32) + (j59 * j36);
                long j67 = (j60 & 4294967295L) + (j66 >>> 32) + (j59 * j46);
                long j68 = (iArr2[i22] & 4294967295L) + (j60 >>> 32) + (j67 >>> 32);
                int i40 = (int) j62;
                iArr2[i9 + 8] = (i39 >>> 31) | (i40 << 1);
                int i41 = (int) j63;
                iArr2[i9 + 9] = (i40 >>> 31) | (i41 << 1);
                int i42 = i41 >>> 31;
                int i43 = (int) j64;
                iArr2[i9 + 10] = i42 | (i43 << 1);
                int i44 = (int) j65;
                iArr2[i9 + 11] = (i43 >>> 31) | (i44 << 1);
                int i45 = (int) j66;
                iArr2[i9 + 12] = (i44 >>> 31) | (i45 << 1);
                int i46 = i45 >>> 31;
                int i47 = (int) j67;
                iArr2[i9 + 13] = i46 | (i47 << 1);
                int i48 = i47 >>> 31;
                int i49 = (int) j68;
                iArr2[i9 + 14] = i48 | (i49 << 1);
                int i50 = i49 >>> 31;
                int i51 = i9 + 15;
                iArr2[i51] = i50 | ((iArr2[i51] + ((int) (j68 >>> 32))) << 1);
                return;
            }
            i25 = i26;
        }
    }

    public static void D(int[] iArr, int[] iArr2) {
        long j8 = iArr[0] & 4294967295L;
        int i8 = 16;
        int i9 = 7;
        int i10 = 0;
        while (true) {
            int i11 = i9 - 1;
            long j9 = iArr[i9] & 4294967295L;
            long j10 = j9 * j9;
            int i12 = i8 - 1;
            iArr2[i12] = (i10 << 31) | ((int) (j10 >>> 33));
            i8 = i12 - 1;
            iArr2[i8] = (int) (j10 >>> 1);
            int i13 = (int) j10;
            if (i11 <= 0) {
                long j11 = j8 * j8;
                iArr2[0] = (int) j11;
                long j12 = iArr[1] & 4294967295L;
                long j13 = (((i13 << 31) & 4294967295L) | (j11 >>> 33)) + (j12 * j8);
                int i14 = (int) j13;
                iArr2[1] = (i14 << 1) | (((int) (j11 >>> 32)) & 1);
                int i15 = i14 >>> 31;
                long j14 = (iArr2[2] & 4294967295L) + (j13 >>> 32);
                long j15 = iArr[2] & 4294967295L;
                long j16 = j14 + (j15 * j8);
                int i16 = (int) j16;
                iArr2[2] = (i16 << 1) | i15;
                long j17 = (iArr2[3] & 4294967295L) + (j16 >>> 32) + (j15 * j12);
                long j18 = (iArr2[4] & 4294967295L) + (j17 >>> 32);
                long j19 = iArr[3] & 4294967295L;
                long j20 = (iArr2[5] & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (iArr2[6] & 4294967295L) + (j20 >>> 32);
                long j23 = (j17 & 4294967295L) + (j19 * j8);
                int i17 = (int) j23;
                iArr2[3] = (i17 << 1) | (i16 >>> 31);
                int i18 = i17 >>> 31;
                long j24 = j21 + (j23 >>> 32) + (j19 * j12);
                long j25 = (j20 & 4294967295L) + (j24 >>> 32) + (j19 * j15);
                long j26 = j22 + (j25 >>> 32);
                long j27 = iArr[4] & 4294967295L;
                long j28 = (iArr2[7] & 4294967295L) + (j26 >>> 32);
                long j29 = j26 & 4294967295L;
                long j30 = (iArr2[8] & 4294967295L) + (j28 >>> 32);
                long j31 = (j24 & 4294967295L) + (j27 * j8);
                int i19 = (int) j31;
                iArr2[4] = (i19 << 1) | i18;
                long j32 = (j25 & 4294967295L) + (j31 >>> 32) + (j27 * j12);
                long j33 = j29 + (j32 >>> 32) + (j27 * j15);
                long j34 = (j28 & 4294967295L) + (j33 >>> 32) + (j27 * j19);
                long j35 = j30 + (j34 >>> 32);
                long j36 = j34 & 4294967295L;
                long j37 = iArr[5] & 4294967295L;
                long j38 = (iArr2[9] & 4294967295L) + (j35 >>> 32);
                long j39 = j35 & 4294967295L;
                long j40 = (iArr2[10] & 4294967295L) + (j38 >>> 32);
                long j41 = (j32 & 4294967295L) + (j37 * j8);
                int i20 = (int) j41;
                iArr2[5] = (i20 << 1) | (i19 >>> 31);
                long j42 = (j33 & 4294967295L) + (j41 >>> 32) + (j37 * j12);
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = (j38 & 4294967295L) + (j44 >>> 32) + (j37 * j27);
                long j46 = j40 + (j45 >>> 32);
                long j47 = j45 & 4294967295L;
                long j48 = iArr[6] & 4294967295L;
                long j49 = (iArr2[11] & 4294967295L) + (j46 >>> 32);
                long j50 = j46 & 4294967295L;
                long j51 = (iArr2[12] & 4294967295L) + (j49 >>> 32);
                long j52 = (j42 & 4294967295L) + (j48 * j8);
                int i21 = (int) j52;
                iArr2[6] = (i21 << 1) | (i20 >>> 31);
                long j53 = (j43 & 4294967295L) + (j52 >>> 32) + (j48 * j12);
                long j54 = (j44 & 4294967295L) + (j53 >>> 32) + (j48 * j15);
                long j55 = j53 & 4294967295L;
                long j56 = j47 + (j54 >>> 32) + (j48 * j19);
                long j57 = j50 + (j56 >>> 32) + (j48 * j27);
                long j58 = (j49 & 4294967295L) + (j57 >>> 32) + (j48 * j37);
                long j59 = j51 + (j58 >>> 32);
                long j60 = j58 & 4294967295L;
                long j61 = iArr[7] & 4294967295L;
                long j62 = (iArr2[13] & 4294967295L) + (j59 >>> 32);
                long j63 = 4294967295L & j62;
                long j64 = j55 + (j8 * j61);
                int i22 = (int) j64;
                iArr2[7] = (i21 >>> 31) | (i22 << 1);
                int i23 = i22 >>> 31;
                long j65 = (j54 & 4294967295L) + (j64 >>> 32) + (j61 * j12);
                long j66 = (j56 & 4294967295L) + (j65 >>> 32) + (j61 * j15);
                long j67 = (j57 & 4294967295L) + (j66 >>> 32) + (j61 * j19);
                long j68 = j60 + (j67 >>> 32) + (j61 * j27);
                long j69 = (j59 & 4294967295L) + (j68 >>> 32) + (j61 * j37);
                long j70 = j63 + (j69 >>> 32) + (j61 * j48);
                long j71 = (iArr2[14] & 4294967295L) + (j62 >>> 32) + (j70 >>> 32);
                int i24 = (int) j65;
                iArr2[8] = i23 | (i24 << 1);
                int i25 = (int) j66;
                iArr2[9] = (i24 >>> 31) | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j67;
                iArr2[10] = i26 | (i27 << 1);
                int i28 = (int) j68;
                iArr2[11] = (i27 >>> 31) | (i28 << 1);
                int i29 = (int) j69;
                iArr2[12] = (i28 >>> 31) | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j70;
                iArr2[13] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j71;
                iArr2[14] = i32 | (i33 << 1);
                iArr2[15] = (i33 >>> 31) | ((iArr2[15] + ((int) (j71 >>> 32))) << 1);
                return;
            }
            i9 = i11;
            i10 = i13;
        }
    }

    public static int E(int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j8 = ((iArr[i8 + 0] & 4294967295L) - (iArr2[i9 + 0] & 4294967295L)) + 0;
        iArr3[i10 + 0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr[i8 + 1] & 4294967295L) - (iArr2[i9 + 1] & 4294967295L));
        iArr3[i10 + 1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[i8 + 2] & 4294967295L) - (iArr2[i9 + 2] & 4294967295L));
        iArr3[i10 + 2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[i8 + 3] & 4294967295L) - (iArr2[i9 + 3] & 4294967295L));
        iArr3[i10 + 3] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[i8 + 4] & 4294967295L) - (iArr2[i9 + 4] & 4294967295L));
        iArr3[i10 + 4] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr[i8 + 5] & 4294967295L) - (iArr2[i9 + 5] & 4294967295L));
        iArr3[i10 + 5] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr[i8 + 6] & 4294967295L) - (iArr2[i9 + 6] & 4294967295L));
        iArr3[i10 + 6] = (int) j14;
        long j15 = (j14 >> 32) + ((iArr[i8 + 7] & 4294967295L) - (iArr2[i9 + 7] & 4294967295L));
        iArr3[i10 + 7] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static int F(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = ((iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L)) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr[1] & 4294967295L) - (iArr2[1] & 4294967295L));
        iArr3[1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr[2] & 4294967295L) - (iArr2[2] & 4294967295L));
        iArr3[2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr[3] & 4294967295L) - (iArr2[3] & 4294967295L));
        iArr3[3] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr[4] & 4294967295L) - (iArr2[4] & 4294967295L));
        iArr3[4] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr[5] & 4294967295L) - (iArr2[5] & 4294967295L));
        iArr3[5] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr[6] & 4294967295L) - (iArr2[6] & 4294967295L));
        iArr3[6] = (int) j14;
        long j15 = (j14 >> 32) + ((iArr[7] & 4294967295L) - (iArr2[7] & 4294967295L));
        iArr3[7] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static int G(int[] iArr, int[] iArr2) {
        long j8 = ((iArr2[0] & 4294967295L) - (iArr[0] & 4294967295L)) + 0;
        iArr2[0] = (int) j8;
        long j9 = (j8 >> 32) + ((iArr2[1] & 4294967295L) - (iArr[1] & 4294967295L));
        iArr2[1] = (int) j9;
        long j10 = (j9 >> 32) + ((iArr2[2] & 4294967295L) - (iArr[2] & 4294967295L));
        iArr2[2] = (int) j10;
        long j11 = (j10 >> 32) + ((iArr2[3] & 4294967295L) - (iArr[3] & 4294967295L));
        iArr2[3] = (int) j11;
        long j12 = (j11 >> 32) + ((iArr2[4] & 4294967295L) - (iArr[4] & 4294967295L));
        iArr2[4] = (int) j12;
        long j13 = (j12 >> 32) + ((iArr2[5] & 4294967295L) - (iArr[5] & 4294967295L));
        iArr2[5] = (int) j13;
        long j14 = (j13 >> 32) + ((iArr2[6] & 4294967295L) - (iArr[6] & 4294967295L));
        iArr2[6] = (int) j14;
        long j15 = (j14 >> 32) + ((iArr2[7] & 4294967295L) - (4294967295L & iArr[7]));
        iArr2[7] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static BigInteger H(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i8 = 0; i8 < 8; i8++) {
            int i9 = iArr[i8];
            if (i9 != 0) {
                v6.g.d(i9, bArr, (7 - i8) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger I(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i8 = 0; i8 < 4; i8++) {
            long j8 = jArr[i8];
            if (j8 != 0) {
                v6.g.p(j8, bArr, (3 - i8) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void J(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
    }

    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L);
        iArr3[1] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L);
        iArr3[2] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L);
        iArr3[3] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L);
        iArr3[4] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L);
        iArr3[5] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L);
        iArr3[6] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[7] & 4294967295L) + (iArr2[7] & 4294967295L);
        iArr3[7] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + (iArr3[0] & 4294967295L) + 0;
        iArr3[0] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L) + (iArr3[1] & 4294967295L);
        iArr3[1] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L) + (iArr3[2] & 4294967295L);
        iArr3[2] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L) + (iArr3[3] & 4294967295L);
        iArr3[3] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L) + (iArr3[4] & 4294967295L);
        iArr3[4] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L) + (iArr3[5] & 4294967295L);
        iArr3[5] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L) + (iArr3[6] & 4294967295L);
        iArr3[6] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[7] & 4294967295L) + (iArr2[7] & 4294967295L) + (iArr3[7] & 4294967295L);
        iArr3[7] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int c(int[] iArr, int i8, int[] iArr2, int i9, int i10) {
        int i11 = i9 + 0;
        long j8 = (i10 & 4294967295L) + (iArr[i8 + 0] & 4294967295L) + (iArr2[i11] & 4294967295L);
        iArr2[i11] = (int) j8;
        int i12 = i9 + 1;
        long j9 = (j8 >>> 32) + (iArr[i8 + 1] & 4294967295L) + (iArr2[i12] & 4294967295L);
        iArr2[i12] = (int) j9;
        int i13 = i9 + 2;
        long j10 = (j9 >>> 32) + (iArr[i8 + 2] & 4294967295L) + (iArr2[i13] & 4294967295L);
        iArr2[i13] = (int) j10;
        int i14 = i9 + 3;
        long j11 = (j10 >>> 32) + (iArr[i8 + 3] & 4294967295L) + (iArr2[i14] & 4294967295L);
        iArr2[i14] = (int) j11;
        int i15 = i9 + 4;
        long j12 = (j11 >>> 32) + (iArr[i8 + 4] & 4294967295L) + (iArr2[i15] & 4294967295L);
        iArr2[i15] = (int) j12;
        int i16 = i9 + 5;
        long j13 = (j12 >>> 32) + (iArr[i8 + 5] & 4294967295L) + (iArr2[i16] & 4294967295L);
        iArr2[i16] = (int) j13;
        int i17 = i9 + 6;
        long j14 = (j13 >>> 32) + (iArr[i8 + 6] & 4294967295L) + (iArr2[i17] & 4294967295L);
        iArr2[i17] = (int) j14;
        int i18 = i9 + 7;
        long j15 = (j14 >>> 32) + (iArr[i8 + 7] & 4294967295L) + (4294967295L & iArr2[i18]);
        iArr2[i18] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int d(int[] iArr, int[] iArr2) {
        long j8 = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + 0;
        iArr2[0] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L);
        iArr2[1] = (int) j9;
        long j10 = (j9 >>> 32) + (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L);
        iArr2[2] = (int) j10;
        long j11 = (j10 >>> 32) + (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L);
        iArr2[3] = (int) j11;
        long j12 = (j11 >>> 32) + (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L);
        iArr2[4] = (int) j12;
        long j13 = (j12 >>> 32) + (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L);
        iArr2[5] = (int) j13;
        long j14 = (j13 >>> 32) + (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L);
        iArr2[6] = (int) j14;
        long j15 = (j14 >>> 32) + (iArr[7] & 4294967295L) + (4294967295L & iArr2[7]);
        iArr2[7] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int e(int[] iArr, int i8, int[] iArr2, int i9) {
        int i10 = i8 + 0;
        int i11 = i9 + 0;
        long j8 = (iArr[i10] & 4294967295L) + (iArr2[i11] & 4294967295L) + 0;
        int i12 = (int) j8;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i8 + 1;
        int i14 = i9 + 1;
        long j9 = (j8 >>> 32) + (iArr[i13] & 4294967295L) + (iArr2[i14] & 4294967295L);
        int i15 = (int) j9;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i8 + 2;
        int i17 = i9 + 2;
        long j10 = (j9 >>> 32) + (iArr[i16] & 4294967295L) + (iArr2[i17] & 4294967295L);
        int i18 = (int) j10;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i8 + 3;
        int i20 = i9 + 3;
        long j11 = (j10 >>> 32) + (iArr[i19] & 4294967295L) + (iArr2[i20] & 4294967295L);
        int i21 = (int) j11;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i8 + 4;
        int i23 = i9 + 4;
        long j12 = (j11 >>> 32) + (iArr[i22] & 4294967295L) + (iArr2[i23] & 4294967295L);
        int i24 = (int) j12;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i8 + 5;
        int i26 = i9 + 5;
        long j13 = (j12 >>> 32) + (iArr[i25] & 4294967295L) + (iArr2[i26] & 4294967295L);
        int i27 = (int) j13;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        int i28 = i8 + 6;
        int i29 = i9 + 6;
        long j14 = (j13 >>> 32) + (iArr[i28] & 4294967295L) + (iArr2[i29] & 4294967295L);
        int i30 = (int) j14;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        int i31 = i8 + 7;
        int i32 = i9 + 7;
        long j15 = (j14 >>> 32) + (iArr[i31] & 4294967295L) + (4294967295L & iArr2[i32]);
        int i33 = (int) j15;
        iArr[i31] = i33;
        iArr2[i32] = i33;
        return (int) (j15 >>> 32);
    }

    public static int[] f() {
        return new int[8];
    }

    public static long[] g() {
        return new long[4];
    }

    public static int[] h() {
        return new int[16];
    }

    public static long[] i() {
        return new long[8];
    }

    public static boolean j(int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        boolean p8 = p(iArr, i8, iArr2, i9);
        if (p8) {
            E(iArr, i8, iArr2, i9, iArr3, i10);
        } else {
            E(iArr2, i9, iArr, i8, iArr3, i10);
        }
        return p8;
    }

    public static boolean k(int[] iArr, int[] iArr2) {
        for (int i8 = 7; i8 >= 0; i8--) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(long[] jArr, long[] jArr2) {
        for (int i8 = 3; i8 >= 0; i8--) {
            if (jArr[i8] != jArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static int[] m(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] f8 = f();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            f8[i8] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return f8;
    }

    public static long[] n(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        long[] g8 = g();
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            i8++;
            g8[i8] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return g8;
    }

    public static int o(int[] iArr, int i8) {
        int i9;
        if (i8 == 0) {
            i9 = iArr[0];
        } else if ((i8 & 255) != i8) {
            return 0;
        } else {
            i9 = iArr[i8 >>> 5] >>> (i8 & 31);
        }
        return i9 & 1;
    }

    public static boolean p(int[] iArr, int i8, int[] iArr2, int i9) {
        for (int i10 = 7; i10 >= 0; i10--) {
            int i11 = iArr[i8 + i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i9 + i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static boolean q(int[] iArr, int[] iArr2) {
        for (int i8 = 7; i8 >= 0; i8--) {
            int i9 = iArr[i8] ^ Integer.MIN_VALUE;
            int i10 = Integer.MIN_VALUE ^ iArr2[i8];
            if (i9 < i10) {
                return false;
            }
            if (i9 > i10) {
                return true;
            }
        }
        return true;
    }

    public static boolean r(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 8; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < 4; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean t(int[] iArr) {
        for (int i8 = 0; i8 < 8; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(long[] jArr) {
        for (int i8 = 0; i8 < 4; i8++) {
            if (jArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void v(int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j8 = iArr2[i9 + 0] & 4294967295L;
        long j9 = iArr2[i9 + 1] & 4294967295L;
        long j10 = iArr2[i9 + 2] & 4294967295L;
        long j11 = iArr2[i9 + 3] & 4294967295L;
        long j12 = iArr2[i9 + 4] & 4294967295L;
        long j13 = iArr2[i9 + 5] & 4294967295L;
        long j14 = iArr2[i9 + 6] & 4294967295L;
        long j15 = iArr2[i9 + 7] & 4294967295L;
        long j16 = iArr[i8 + 0] & 4294967295L;
        long j17 = (j16 * j8) + 0;
        iArr3[i10 + 0] = (int) j17;
        long j18 = (j17 >>> 32) + (j16 * j9);
        iArr3[i10 + 1] = (int) j18;
        long j19 = (j18 >>> 32) + (j16 * j10);
        iArr3[i10 + 2] = (int) j19;
        long j20 = (j19 >>> 32) + (j16 * j11);
        iArr3[i10 + 3] = (int) j20;
        long j21 = (j20 >>> 32) + (j16 * j12);
        iArr3[i10 + 4] = (int) j21;
        long j22 = (j21 >>> 32) + (j16 * j13);
        iArr3[i10 + 5] = (int) j22;
        long j23 = (j22 >>> 32) + (j16 * j14);
        iArr3[i10 + 6] = (int) j23;
        long j24 = (j23 >>> 32) + (j16 * j15);
        iArr3[i10 + 7] = (int) j24;
        iArr3[i10 + 8] = (int) (j24 >>> 32);
        int i11 = 1;
        int i12 = i10;
        int i13 = 1;
        while (i13 < 8) {
            i12 += i11;
            long j25 = iArr[i8 + i13] & 4294967295L;
            int i14 = i12 + 0;
            long j26 = (j25 * j8) + (iArr3[i14] & 4294967295L) + 0;
            iArr3[i14] = (int) j26;
            int i15 = i12 + 1;
            long j27 = (j26 >>> 32) + (j25 * j9) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j27;
            int i16 = i12 + 2;
            long j28 = (j27 >>> 32) + (j25 * j10) + (iArr3[i16] & 4294967295L);
            iArr3[i16] = (int) j28;
            int i17 = i12 + 3;
            long j29 = (j28 >>> 32) + (j25 * j11) + (iArr3[i17] & 4294967295L);
            iArr3[i17] = (int) j29;
            int i18 = i12 + 4;
            long j30 = (j29 >>> 32) + (j25 * j12) + (iArr3[i18] & 4294967295L);
            iArr3[i18] = (int) j30;
            int i19 = i12 + 5;
            long j31 = (j30 >>> 32) + (j25 * j13) + (iArr3[i19] & 4294967295L);
            iArr3[i19] = (int) j31;
            int i20 = i12 + 6;
            long j32 = (j31 >>> 32) + (j25 * j14) + (iArr3[i20] & 4294967295L);
            iArr3[i20] = (int) j32;
            int i21 = i12 + 7;
            long j33 = (j32 >>> 32) + (j25 * j15) + (iArr3[i21] & 4294967295L);
            iArr3[i21] = (int) j33;
            iArr3[i12 + 8] = (int) (j33 >>> 32);
            i13++;
            j10 = j10;
            j15 = j15;
            j11 = j11;
            i11 = 1;
        }
    }

    public static void w(int[] iArr, int[] iArr2, int[] iArr3) {
        long j8 = iArr2[0] & 4294967295L;
        long j9 = iArr2[1] & 4294967295L;
        long j10 = iArr2[2] & 4294967295L;
        long j11 = iArr2[3] & 4294967295L;
        long j12 = iArr2[4] & 4294967295L;
        long j13 = iArr2[5] & 4294967295L;
        long j14 = iArr2[6] & 4294967295L;
        long j15 = iArr2[7] & 4294967295L;
        long j16 = iArr[0] & 4294967295L;
        long j17 = (j16 * j8) + 0;
        iArr3[0] = (int) j17;
        long j18 = (j17 >>> 32) + (j16 * j9);
        iArr3[1] = (int) j18;
        long j19 = (j18 >>> 32) + (j16 * j10);
        iArr3[2] = (int) j19;
        long j20 = (j19 >>> 32) + (j16 * j11);
        iArr3[3] = (int) j20;
        long j21 = (j20 >>> 32) + (j16 * j12);
        iArr3[4] = (int) j21;
        long j22 = (j21 >>> 32) + (j16 * j13);
        iArr3[5] = (int) j22;
        long j23 = (j22 >>> 32) + (j16 * j14);
        iArr3[6] = (int) j23;
        long j24 = (j23 >>> 32) + (j16 * j15);
        iArr3[7] = (int) j24;
        int i8 = (int) (j24 >>> 32);
        iArr3[8] = i8;
        int i9 = 1;
        for (int i10 = 8; i9 < i10; i10 = 8) {
            long j25 = iArr[i9] & 4294967295L;
            int i11 = i9 + 0;
            long j26 = (j25 * j8) + (iArr3[i11] & 4294967295L) + 0;
            iArr3[i11] = (int) j26;
            int i12 = i9 + 1;
            long j27 = (j26 >>> 32) + (j25 * j9) + (iArr3[i12] & 4294967295L);
            iArr3[i12] = (int) j27;
            int i13 = i9 + 2;
            long j28 = (j27 >>> 32) + (j25 * j10) + (iArr3[i13] & 4294967295L);
            iArr3[i13] = (int) j28;
            int i14 = i9 + 3;
            long j29 = (j28 >>> 32) + (j25 * j11) + (iArr3[i14] & 4294967295L);
            iArr3[i14] = (int) j29;
            int i15 = i9 + 4;
            long j30 = (j29 >>> 32) + (j25 * j12) + (iArr3[i15] & 4294967295L);
            iArr3[i15] = (int) j30;
            int i16 = i9 + 5;
            long j31 = (j30 >>> 32) + (j25 * j13) + (iArr3[i16] & 4294967295L);
            iArr3[i16] = (int) j31;
            int i17 = i9 + 6;
            long j32 = (j31 >>> 32) + (j25 * j14) + (iArr3[i17] & 4294967295L);
            iArr3[i17] = (int) j32;
            int i18 = i9 + 7;
            long j33 = (j32 >>> 32) + (j25 * j15) + (iArr3[i18] & 4294967295L);
            iArr3[i18] = (int) j33;
            iArr3[i9 + 8] = (int) (j33 >>> 32);
            i9 = i12;
            j8 = j8;
            j9 = j9;
            j13 = j13;
        }
    }

    public static long x(int i8, int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3, int i11) {
        long j8 = i8 & 4294967295L;
        long j9 = iArr[i9 + 0] & 4294967295L;
        long j10 = (j8 * j9) + (iArr2[i10 + 0] & 4294967295L) + 0;
        iArr3[i11 + 0] = (int) j10;
        long j11 = iArr[i9 + 1] & 4294967295L;
        long j12 = (j10 >>> 32) + (j8 * j11) + j9 + (iArr2[i10 + 1] & 4294967295L);
        iArr3[i11 + 1] = (int) j12;
        long j13 = j12 >>> 32;
        long j14 = iArr[i9 + 2] & 4294967295L;
        long j15 = j13 + (j8 * j14) + j11 + (iArr2[i10 + 2] & 4294967295L);
        iArr3[i11 + 2] = (int) j15;
        long j16 = iArr[i9 + 3] & 4294967295L;
        long j17 = (j15 >>> 32) + (j8 * j16) + j14 + (iArr2[i10 + 3] & 4294967295L);
        iArr3[i11 + 3] = (int) j17;
        long j18 = iArr[i9 + 4] & 4294967295L;
        long j19 = (j17 >>> 32) + (j8 * j18) + j16 + (iArr2[i10 + 4] & 4294967295L);
        iArr3[i11 + 4] = (int) j19;
        long j20 = iArr[i9 + 5] & 4294967295L;
        long j21 = (j19 >>> 32) + (j8 * j20) + j18 + (iArr2[i10 + 5] & 4294967295L);
        iArr3[i11 + 5] = (int) j21;
        long j22 = iArr[i9 + 6] & 4294967295L;
        long j23 = (j21 >>> 32) + (j8 * j22) + j20 + (iArr2[i10 + 6] & 4294967295L);
        iArr3[i11 + 6] = (int) j23;
        long j24 = iArr[i9 + 7] & 4294967295L;
        long j25 = (j23 >>> 32) + (j8 * j24) + j22 + (4294967295L & iArr2[i10 + 7]);
        iArr3[i11 + 7] = (int) j25;
        return (j25 >>> 32) + j24;
    }

    public static int y(int i8, long j8, int[] iArr, int i9) {
        long j9 = i8 & 4294967295L;
        long j10 = j8 & 4294967295L;
        int i10 = i9 + 0;
        long j11 = (j9 * j10) + (iArr[i10] & 4294967295L) + 0;
        iArr[i10] = (int) j11;
        long j12 = j8 >>> 32;
        long j13 = (j9 * j12) + j10;
        int i11 = i9 + 1;
        long j14 = (j11 >>> 32) + j13 + (iArr[i11] & 4294967295L);
        iArr[i11] = (int) j14;
        int i12 = i9 + 2;
        long j15 = (j14 >>> 32) + j12 + (iArr[i12] & 4294967295L);
        iArr[i12] = (int) j15;
        int i13 = i9 + 3;
        long j16 = (j15 >>> 32) + (4294967295L & iArr[i13]);
        iArr[i13] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return m.t(8, iArr, i9, 4);
    }

    public static int z(int i8, int i9, int[] iArr, int i10) {
        long j8 = i9 & 4294967295L;
        int i11 = i10 + 0;
        long j9 = ((i8 & 4294967295L) * j8) + (iArr[i11] & 4294967295L) + 0;
        iArr[i11] = (int) j9;
        int i12 = i10 + 1;
        long j10 = (j9 >>> 32) + j8 + (iArr[i12] & 4294967295L);
        iArr[i12] = (int) j10;
        long j11 = j10 >>> 32;
        int i13 = i10 + 2;
        long j12 = j11 + (iArr[i13] & 4294967295L);
        iArr[i13] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return m.t(8, iArr, i10, 3);
    }
}

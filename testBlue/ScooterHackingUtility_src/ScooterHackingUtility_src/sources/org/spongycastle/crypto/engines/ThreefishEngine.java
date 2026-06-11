package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.TweakableBlockCipherParameters;

/* loaded from: classes.dex */
public class ThreefishEngine implements BlockCipher {
    public static final int BLOCKSIZE_1024 = 1024;
    public static final int BLOCKSIZE_256 = 256;
    public static final int BLOCKSIZE_512 = 512;
    private static final long C_240 = 2004413935125273122L;
    private static final int MAX_ROUNDS = 80;
    private static int[] MOD17 = null;
    private static int[] MOD3 = null;
    private static int[] MOD5 = null;
    private static int[] MOD9 = null;
    private static final int ROUNDS_1024 = 80;
    private static final int ROUNDS_256 = 72;
    private static final int ROUNDS_512 = 72;
    private static final int TWEAK_SIZE_BYTES = 16;
    private static final int TWEAK_SIZE_WORDS = 2;
    private int blocksizeBytes;
    private int blocksizeWords;
    private ThreefishCipher cipher;
    private long[] currentBlock;
    private boolean forEncryption;
    private long[] kw;

    /* renamed from: t  reason: collision with root package name */
    private long[] f9193t;

    /* loaded from: classes.dex */
    private static final class Threefish1024Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0 = 24;
        private static final int ROTATION_0_1 = 13;
        private static final int ROTATION_0_2 = 8;
        private static final int ROTATION_0_3 = 47;
        private static final int ROTATION_0_4 = 8;
        private static final int ROTATION_0_5 = 17;
        private static final int ROTATION_0_6 = 22;
        private static final int ROTATION_0_7 = 37;
        private static final int ROTATION_1_0 = 38;
        private static final int ROTATION_1_1 = 19;
        private static final int ROTATION_1_2 = 10;
        private static final int ROTATION_1_3 = 55;
        private static final int ROTATION_1_4 = 49;
        private static final int ROTATION_1_5 = 18;
        private static final int ROTATION_1_6 = 23;
        private static final int ROTATION_1_7 = 52;
        private static final int ROTATION_2_0 = 33;
        private static final int ROTATION_2_1 = 4;
        private static final int ROTATION_2_2 = 51;
        private static final int ROTATION_2_3 = 13;
        private static final int ROTATION_2_4 = 34;
        private static final int ROTATION_2_5 = 41;
        private static final int ROTATION_2_6 = 59;
        private static final int ROTATION_2_7 = 17;
        private static final int ROTATION_3_0 = 5;
        private static final int ROTATION_3_1 = 20;
        private static final int ROTATION_3_2 = 48;
        private static final int ROTATION_3_3 = 41;
        private static final int ROTATION_3_4 = 47;
        private static final int ROTATION_3_5 = 28;
        private static final int ROTATION_3_6 = 16;
        private static final int ROTATION_3_7 = 25;
        private static final int ROTATION_4_0 = 41;
        private static final int ROTATION_4_1 = 9;
        private static final int ROTATION_4_2 = 37;
        private static final int ROTATION_4_3 = 31;
        private static final int ROTATION_4_4 = 12;
        private static final int ROTATION_4_5 = 47;
        private static final int ROTATION_4_6 = 44;
        private static final int ROTATION_4_7 = 30;
        private static final int ROTATION_5_0 = 16;
        private static final int ROTATION_5_1 = 34;
        private static final int ROTATION_5_2 = 56;
        private static final int ROTATION_5_3 = 51;
        private static final int ROTATION_5_4 = 4;
        private static final int ROTATION_5_5 = 53;
        private static final int ROTATION_5_6 = 42;
        private static final int ROTATION_5_7 = 41;
        private static final int ROTATION_6_0 = 31;
        private static final int ROTATION_6_1 = 44;
        private static final int ROTATION_6_2 = 47;
        private static final int ROTATION_6_3 = 46;
        private static final int ROTATION_6_4 = 19;
        private static final int ROTATION_6_5 = 42;
        private static final int ROTATION_6_6 = 44;
        private static final int ROTATION_6_7 = 25;
        private static final int ROTATION_7_0 = 9;
        private static final int ROTATION_7_1 = 48;
        private static final int ROTATION_7_2 = 35;
        private static final int ROTATION_7_3 = 52;
        private static final int ROTATION_7_4 = 23;
        private static final int ROTATION_7_5 = 31;
        private static final int ROTATION_7_6 = 37;
        private static final int ROTATION_7_7 = 20;

        public Threefish1024Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // org.spongycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f9194t;
            int[] iArr = ThreefishEngine.MOD17;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j8 = jArr[0];
                int i8 = 1;
                long j9 = jArr[1];
                long j10 = jArr[2];
                long j11 = jArr[3];
                long j12 = jArr[4];
                long j13 = jArr[5];
                long j14 = jArr[6];
                long j15 = jArr[7];
                long j16 = jArr[8];
                long j17 = jArr[9];
                long j18 = jArr[10];
                long j19 = jArr[11];
                long j20 = jArr[12];
                long j21 = jArr[13];
                long j22 = jArr[14];
                long j23 = jArr[15];
                int i9 = 19;
                while (i9 >= i8) {
                    int i10 = iArr[i9];
                    int i11 = iArr2[i9];
                    int i12 = i10 + 1;
                    long j24 = j8 - jArr3[i12];
                    int i13 = i10 + 2;
                    long j25 = j9 - jArr3[i13];
                    int i14 = i10 + 3;
                    long j26 = j10 - jArr3[i14];
                    int i15 = i10 + 4;
                    long j27 = j11 - jArr3[i15];
                    int i16 = i10 + 5;
                    long j28 = j12 - jArr3[i16];
                    int i17 = i10 + 6;
                    long j29 = j13 - jArr3[i17];
                    int i18 = i10 + 7;
                    long j30 = j14 - jArr3[i18];
                    int i19 = i10 + 8;
                    long j31 = j15 - jArr3[i19];
                    int i20 = i10 + 9;
                    long j32 = j16 - jArr3[i20];
                    int i21 = i10 + 10;
                    long j33 = j17 - jArr3[i21];
                    int i22 = i10 + 11;
                    long j34 = j18 - jArr3[i22];
                    int i23 = i10 + 12;
                    long j35 = j19 - jArr3[i23];
                    int i24 = i10 + 13;
                    long j36 = j20 - jArr3[i24];
                    int i25 = i10 + 14;
                    int i26 = i11 + 1;
                    long j37 = j21 - (jArr3[i25] + jArr4[i26]);
                    int i27 = i10 + 15;
                    long j38 = j22 - (jArr3[i27] + jArr4[i11 + 2]);
                    long j39 = i9;
                    long xorRotr = ThreefishEngine.xorRotr(j23 - ((jArr3[i10 + 16] + j39) + 1), 9, j24);
                    long j40 = j24 - xorRotr;
                    long xorRotr2 = ThreefishEngine.xorRotr(j35, 48, j26);
                    long j41 = j26 - xorRotr2;
                    long xorRotr3 = ThreefishEngine.xorRotr(j37, 35, j30);
                    long j42 = j30 - xorRotr3;
                    long xorRotr4 = ThreefishEngine.xorRotr(j33, 52, j28);
                    long j43 = j28 - xorRotr4;
                    long xorRotr5 = ThreefishEngine.xorRotr(j25, 23, j38);
                    long j44 = j38 - xorRotr5;
                    long xorRotr6 = ThreefishEngine.xorRotr(j29, 31, j32);
                    long j45 = j32 - xorRotr6;
                    long xorRotr7 = ThreefishEngine.xorRotr(j27, 37, j34);
                    long j46 = j34 - xorRotr7;
                    long xorRotr8 = ThreefishEngine.xorRotr(j31, 20, j36);
                    long j47 = j36 - xorRotr8;
                    long xorRotr9 = ThreefishEngine.xorRotr(xorRotr8, 31, j40);
                    long j48 = j40 - xorRotr9;
                    long xorRotr10 = ThreefishEngine.xorRotr(xorRotr6, 44, j41);
                    long j49 = j41 - xorRotr10;
                    long xorRotr11 = ThreefishEngine.xorRotr(xorRotr7, 47, j43);
                    long j50 = j43 - xorRotr11;
                    long xorRotr12 = ThreefishEngine.xorRotr(xorRotr5, 46, j42);
                    long j51 = j42 - xorRotr12;
                    long xorRotr13 = ThreefishEngine.xorRotr(xorRotr, 19, j47);
                    long j52 = j47 - xorRotr13;
                    long xorRotr14 = ThreefishEngine.xorRotr(xorRotr3, 42, j44);
                    long j53 = j44 - xorRotr14;
                    long xorRotr15 = ThreefishEngine.xorRotr(xorRotr2, 44, j45);
                    long j54 = j45 - xorRotr15;
                    long xorRotr16 = ThreefishEngine.xorRotr(xorRotr4, 25, j46);
                    long j55 = j46 - xorRotr16;
                    long xorRotr17 = ThreefishEngine.xorRotr(xorRotr16, 16, j48);
                    long j56 = j48 - xorRotr17;
                    long xorRotr18 = ThreefishEngine.xorRotr(xorRotr14, 34, j49);
                    long j57 = j49 - xorRotr18;
                    long xorRotr19 = ThreefishEngine.xorRotr(xorRotr15, 56, j51);
                    long j58 = j51 - xorRotr19;
                    long xorRotr20 = ThreefishEngine.xorRotr(xorRotr13, 51, j50);
                    long j59 = j50 - xorRotr20;
                    long xorRotr21 = ThreefishEngine.xorRotr(xorRotr9, 4, j55);
                    long j60 = j55 - xorRotr21;
                    long xorRotr22 = ThreefishEngine.xorRotr(xorRotr11, 53, j52);
                    long j61 = j52 - xorRotr22;
                    long xorRotr23 = ThreefishEngine.xorRotr(xorRotr10, 42, j53);
                    long j62 = j53 - xorRotr23;
                    long xorRotr24 = ThreefishEngine.xorRotr(xorRotr12, 41, j54);
                    long j63 = j54 - xorRotr24;
                    long xorRotr25 = ThreefishEngine.xorRotr(xorRotr24, 41, j56);
                    long xorRotr26 = ThreefishEngine.xorRotr(xorRotr22, 9, j57);
                    long xorRotr27 = ThreefishEngine.xorRotr(xorRotr23, 37, j59);
                    long j64 = j59 - xorRotr27;
                    long xorRotr28 = ThreefishEngine.xorRotr(xorRotr21, 31, j58);
                    long j65 = j58 - xorRotr28;
                    long xorRotr29 = ThreefishEngine.xorRotr(xorRotr17, 12, j63);
                    long j66 = j63 - xorRotr29;
                    long xorRotr30 = ThreefishEngine.xorRotr(xorRotr19, 47, j60);
                    long j67 = j60 - xorRotr30;
                    long xorRotr31 = ThreefishEngine.xorRotr(xorRotr18, 44, j61);
                    long j68 = j61 - xorRotr31;
                    long xorRotr32 = ThreefishEngine.xorRotr(xorRotr20, 30, j62);
                    long j69 = j62 - xorRotr32;
                    long j70 = (j56 - xorRotr25) - jArr3[i10];
                    long j71 = xorRotr25 - jArr3[i12];
                    long j72 = (j57 - xorRotr26) - jArr3[i13];
                    long j73 = xorRotr26 - jArr3[i14];
                    long j74 = j64 - jArr3[i15];
                    long j75 = xorRotr27 - jArr3[i16];
                    long j76 = j65 - jArr3[i17];
                    long j77 = xorRotr28 - jArr3[i18];
                    long j78 = j66 - jArr3[i19];
                    long j79 = xorRotr29 - jArr3[i20];
                    long j80 = j67 - jArr3[i21];
                    long j81 = xorRotr30 - jArr3[i22];
                    long j82 = j68 - jArr3[i23];
                    long j83 = xorRotr31 - (jArr3[i24] + jArr4[i11]);
                    long j84 = j69 - (jArr3[i25] + jArr4[i26]);
                    long xorRotr33 = ThreefishEngine.xorRotr(xorRotr32 - (jArr3[i27] + j39), 5, j70);
                    long j85 = j70 - xorRotr33;
                    long xorRotr34 = ThreefishEngine.xorRotr(j81, 20, j72);
                    long j86 = j72 - xorRotr34;
                    long xorRotr35 = ThreefishEngine.xorRotr(j83, 48, j76);
                    long j87 = j76 - xorRotr35;
                    long xorRotr36 = ThreefishEngine.xorRotr(j79, 41, j74);
                    long j88 = j74 - xorRotr36;
                    long xorRotr37 = ThreefishEngine.xorRotr(j71, 47, j84);
                    long j89 = j84 - xorRotr37;
                    long xorRotr38 = ThreefishEngine.xorRotr(j75, 28, j78);
                    long j90 = j78 - xorRotr38;
                    long xorRotr39 = ThreefishEngine.xorRotr(j73, 16, j80);
                    long j91 = j80 - xorRotr39;
                    long xorRotr40 = ThreefishEngine.xorRotr(j77, 25, j82);
                    long j92 = j82 - xorRotr40;
                    long xorRotr41 = ThreefishEngine.xorRotr(xorRotr40, 33, j85);
                    long j93 = j85 - xorRotr41;
                    long xorRotr42 = ThreefishEngine.xorRotr(xorRotr38, 4, j86);
                    long j94 = j86 - xorRotr42;
                    long xorRotr43 = ThreefishEngine.xorRotr(xorRotr39, 51, j88);
                    long j95 = j88 - xorRotr43;
                    long xorRotr44 = ThreefishEngine.xorRotr(xorRotr37, 13, j87);
                    long j96 = j87 - xorRotr44;
                    long xorRotr45 = ThreefishEngine.xorRotr(xorRotr33, 34, j92);
                    long j97 = j92 - xorRotr45;
                    long xorRotr46 = ThreefishEngine.xorRotr(xorRotr35, 41, j89);
                    long j98 = j89 - xorRotr46;
                    long xorRotr47 = ThreefishEngine.xorRotr(xorRotr34, 59, j90);
                    long j99 = j90 - xorRotr47;
                    long xorRotr48 = ThreefishEngine.xorRotr(xorRotr36, 17, j91);
                    long j100 = j91 - xorRotr48;
                    long xorRotr49 = ThreefishEngine.xorRotr(xorRotr48, 38, j93);
                    long j101 = j93 - xorRotr49;
                    long xorRotr50 = ThreefishEngine.xorRotr(xorRotr46, 19, j94);
                    long j102 = j94 - xorRotr50;
                    long xorRotr51 = ThreefishEngine.xorRotr(xorRotr47, 10, j96);
                    long j103 = j96 - xorRotr51;
                    long xorRotr52 = ThreefishEngine.xorRotr(xorRotr45, 55, j95);
                    long j104 = j95 - xorRotr52;
                    long xorRotr53 = ThreefishEngine.xorRotr(xorRotr41, 49, j100);
                    long j105 = j100 - xorRotr53;
                    long xorRotr54 = ThreefishEngine.xorRotr(xorRotr43, 18, j97);
                    long j106 = j97 - xorRotr54;
                    long xorRotr55 = ThreefishEngine.xorRotr(xorRotr42, 23, j98);
                    long j107 = j98 - xorRotr55;
                    long xorRotr56 = ThreefishEngine.xorRotr(xorRotr44, 52, j99);
                    long j108 = j99 - xorRotr56;
                    long xorRotr57 = ThreefishEngine.xorRotr(xorRotr56, 24, j101);
                    j8 = j101 - xorRotr57;
                    long xorRotr58 = ThreefishEngine.xorRotr(xorRotr54, 13, j102);
                    j10 = j102 - xorRotr58;
                    long xorRotr59 = ThreefishEngine.xorRotr(xorRotr55, 8, j104);
                    j12 = j104 - xorRotr59;
                    long xorRotr60 = ThreefishEngine.xorRotr(xorRotr53, 47, j103);
                    j14 = j103 - xorRotr60;
                    long xorRotr61 = ThreefishEngine.xorRotr(xorRotr49, 8, j108);
                    j16 = j108 - xorRotr61;
                    long xorRotr62 = ThreefishEngine.xorRotr(xorRotr51, 17, j105);
                    j18 = j105 - xorRotr62;
                    j21 = ThreefishEngine.xorRotr(xorRotr50, 22, j106);
                    j20 = j106 - j21;
                    j23 = ThreefishEngine.xorRotr(xorRotr52, 37, j107);
                    j22 = j107 - j23;
                    i9 -= 2;
                    j19 = xorRotr62;
                    iArr = iArr;
                    jArr4 = jArr4;
                    jArr3 = jArr3;
                    j17 = xorRotr61;
                    i8 = 1;
                    j9 = xorRotr57;
                    j11 = xorRotr58;
                    iArr2 = iArr2;
                    j15 = xorRotr60;
                    j13 = xorRotr59;
                }
                long j109 = j8 - jArr3[0];
                long j110 = j9 - jArr3[1];
                long j111 = j10 - jArr3[2];
                long j112 = j11 - jArr3[3];
                long j113 = j12 - jArr3[4];
                long j114 = j13 - jArr3[5];
                long j115 = j14 - jArr3[6];
                long j116 = j15 - jArr3[7];
                long j117 = j16 - jArr3[8];
                long j118 = j17 - jArr3[9];
                long j119 = j18 - jArr3[10];
                long j120 = j20 - jArr3[12];
                long j121 = j21 - (jArr3[13] + jArr4[0]);
                long j122 = j22 - (jArr3[14] + jArr4[1]);
                jArr2[0] = j109;
                jArr2[1] = j110;
                jArr2[2] = j111;
                jArr2[3] = j112;
                jArr2[4] = j113;
                jArr2[5] = j114;
                jArr2[6] = j115;
                jArr2[7] = j116;
                jArr2[8] = j117;
                jArr2[9] = j118;
                jArr2[10] = j119;
                jArr2[11] = j19 - jArr3[11];
                jArr2[12] = j120;
                jArr2[13] = j121;
                jArr2[14] = j122;
                jArr2[15] = j23 - jArr3[15];
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // org.spongycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f9194t;
            int[] iArr = ThreefishEngine.MOD17;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j8 = jArr[0];
                int i8 = 1;
                long j9 = jArr[1];
                long j10 = jArr[2];
                long j11 = jArr[3];
                long j12 = jArr[4];
                long j13 = jArr[5];
                long j14 = jArr[6];
                long j15 = jArr[7];
                long j16 = jArr[8];
                long j17 = jArr[9];
                long j18 = jArr[10];
                long j19 = jArr[11];
                long j20 = jArr[12];
                long j21 = jArr[13];
                long j22 = jArr[14];
                long j23 = jArr[15];
                long j24 = j8 + jArr3[0];
                long j25 = j9 + jArr3[1];
                long j26 = j10 + jArr3[2];
                long j27 = j11 + jArr3[3];
                long j28 = j12 + jArr3[4];
                long j29 = j13 + jArr3[5];
                long j30 = j14 + jArr3[6];
                long j31 = j15 + jArr3[7];
                long j32 = j16 + jArr3[8];
                long j33 = j17 + jArr3[9];
                long j34 = j18 + jArr3[10];
                long j35 = j19 + jArr3[11];
                long j36 = j20 + jArr3[12];
                long j37 = j21 + jArr3[13] + jArr4[0];
                long j38 = j22 + jArr3[14] + jArr4[1];
                long j39 = j23 + jArr3[15];
                while (i8 < 20) {
                    int i9 = iArr[i8];
                    int i10 = iArr2[i8];
                    long j40 = j24 + j25;
                    long rotlXor = ThreefishEngine.rotlXor(j25, 24, j40);
                    long j41 = j26 + j27;
                    long rotlXor2 = ThreefishEngine.rotlXor(j27, 13, j41);
                    long j42 = j28 + j29;
                    long rotlXor3 = ThreefishEngine.rotlXor(j29, 8, j42);
                    long j43 = j30 + j31;
                    long rotlXor4 = ThreefishEngine.rotlXor(j31, 47, j43);
                    long j44 = j32 + j33;
                    long rotlXor5 = ThreefishEngine.rotlXor(j33, 8, j44);
                    long j45 = j34 + j35;
                    long rotlXor6 = ThreefishEngine.rotlXor(j35, 17, j45);
                    long j46 = j36 + j37;
                    long rotlXor7 = ThreefishEngine.rotlXor(j37, 22, j46);
                    long j47 = j38 + j39;
                    long rotlXor8 = ThreefishEngine.rotlXor(j39, 37, j47);
                    long j48 = j40 + rotlXor5;
                    long rotlXor9 = ThreefishEngine.rotlXor(rotlXor5, 38, j48);
                    long j49 = j41 + rotlXor7;
                    long rotlXor10 = ThreefishEngine.rotlXor(rotlXor7, 19, j49);
                    long j50 = j43 + rotlXor6;
                    long rotlXor11 = ThreefishEngine.rotlXor(rotlXor6, 10, j50);
                    long j51 = j42 + rotlXor8;
                    long rotlXor12 = ThreefishEngine.rotlXor(rotlXor8, 55, j51);
                    long j52 = j45 + rotlXor4;
                    long rotlXor13 = ThreefishEngine.rotlXor(rotlXor4, 49, j52);
                    long j53 = j46 + rotlXor2;
                    long rotlXor14 = ThreefishEngine.rotlXor(rotlXor2, 18, j53);
                    long j54 = j47 + rotlXor3;
                    long rotlXor15 = ThreefishEngine.rotlXor(rotlXor3, 23, j54);
                    long j55 = j44 + rotlXor;
                    long rotlXor16 = ThreefishEngine.rotlXor(rotlXor, 52, j55);
                    long j56 = j48 + rotlXor13;
                    long rotlXor17 = ThreefishEngine.rotlXor(rotlXor13, 33, j56);
                    long j57 = j49 + rotlXor15;
                    long rotlXor18 = ThreefishEngine.rotlXor(rotlXor15, 4, j57);
                    long j58 = j51 + rotlXor14;
                    long rotlXor19 = ThreefishEngine.rotlXor(rotlXor14, 51, j58);
                    long j59 = j50 + rotlXor16;
                    long rotlXor20 = ThreefishEngine.rotlXor(rotlXor16, 13, j59);
                    long j60 = j53 + rotlXor12;
                    long rotlXor21 = ThreefishEngine.rotlXor(rotlXor12, 34, j60);
                    long j61 = j54 + rotlXor10;
                    long rotlXor22 = ThreefishEngine.rotlXor(rotlXor10, 41, j61);
                    long j62 = j55 + rotlXor11;
                    long rotlXor23 = ThreefishEngine.rotlXor(rotlXor11, 59, j62);
                    long j63 = j52 + rotlXor9;
                    long rotlXor24 = ThreefishEngine.rotlXor(rotlXor9, 17, j63);
                    long j64 = j56 + rotlXor21;
                    long rotlXor25 = ThreefishEngine.rotlXor(rotlXor21, 5, j64);
                    long j65 = j57 + rotlXor23;
                    long rotlXor26 = ThreefishEngine.rotlXor(rotlXor23, 20, j65);
                    long j66 = j59 + rotlXor22;
                    long rotlXor27 = ThreefishEngine.rotlXor(rotlXor22, 48, j66);
                    long j67 = j58 + rotlXor24;
                    long rotlXor28 = ThreefishEngine.rotlXor(rotlXor24, 41, j67);
                    long j68 = j61 + rotlXor20;
                    long rotlXor29 = ThreefishEngine.rotlXor(rotlXor20, 47, j68);
                    long j69 = j62 + rotlXor18;
                    long rotlXor30 = ThreefishEngine.rotlXor(rotlXor18, 28, j69);
                    long j70 = j63 + rotlXor19;
                    long rotlXor31 = ThreefishEngine.rotlXor(rotlXor19, 16, j70);
                    long j71 = j60 + rotlXor17;
                    long rotlXor32 = ThreefishEngine.rotlXor(rotlXor17, 25, j71);
                    long j72 = j64 + jArr3[i9];
                    int i11 = i9 + 1;
                    long j73 = rotlXor29 + jArr3[i11];
                    int i12 = i9 + 2;
                    long j74 = j65 + jArr3[i12];
                    int i13 = i9 + 3;
                    long j75 = rotlXor31 + jArr3[i13];
                    int i14 = i9 + 4;
                    long j76 = j67 + jArr3[i14];
                    int i15 = i9 + 5;
                    long j77 = rotlXor30 + jArr3[i15];
                    int i16 = i9 + 6;
                    long j78 = j66 + jArr3[i16];
                    int i17 = i9 + 7;
                    long j79 = rotlXor32 + jArr3[i17];
                    int i18 = i9 + 8;
                    long j80 = j69 + jArr3[i18];
                    int i19 = i9 + 9;
                    long j81 = rotlXor28 + jArr3[i19];
                    int i20 = i9 + 10;
                    long j82 = j70 + jArr3[i20];
                    int i21 = i9 + 11;
                    long j83 = rotlXor26 + jArr3[i21];
                    int i22 = i9 + 12;
                    long j84 = j71 + jArr3[i22];
                    int i23 = i9 + 13;
                    long j85 = rotlXor27 + jArr3[i23] + jArr4[i10];
                    int i24 = i9 + 14;
                    int i25 = i10 + 1;
                    long j86 = j68 + jArr3[i24] + jArr4[i25];
                    int i26 = i9 + 15;
                    long j87 = i8;
                    long j88 = rotlXor25 + jArr3[i26] + j87;
                    long j89 = j72 + j73;
                    long rotlXor33 = ThreefishEngine.rotlXor(j73, 41, j89);
                    long j90 = j74 + j75;
                    long rotlXor34 = ThreefishEngine.rotlXor(j75, 9, j90);
                    long j91 = j76 + j77;
                    long rotlXor35 = ThreefishEngine.rotlXor(j77, 37, j91);
                    long j92 = j78 + j79;
                    long rotlXor36 = ThreefishEngine.rotlXor(j79, 31, j92);
                    long j93 = j80 + j81;
                    long rotlXor37 = ThreefishEngine.rotlXor(j81, 12, j93);
                    long j94 = j82 + j83;
                    long rotlXor38 = ThreefishEngine.rotlXor(j83, 47, j94);
                    long j95 = j84 + j85;
                    long rotlXor39 = ThreefishEngine.rotlXor(j85, 44, j95);
                    long j96 = j86 + j88;
                    long rotlXor40 = ThreefishEngine.rotlXor(j88, 30, j96);
                    long j97 = j89 + rotlXor37;
                    long rotlXor41 = ThreefishEngine.rotlXor(rotlXor37, 16, j97);
                    long j98 = j90 + rotlXor39;
                    long rotlXor42 = ThreefishEngine.rotlXor(rotlXor39, 34, j98);
                    long j99 = j92 + rotlXor38;
                    long rotlXor43 = ThreefishEngine.rotlXor(rotlXor38, 56, j99);
                    long j100 = j91 + rotlXor40;
                    long rotlXor44 = ThreefishEngine.rotlXor(rotlXor40, 51, j100);
                    long j101 = j94 + rotlXor36;
                    long rotlXor45 = ThreefishEngine.rotlXor(rotlXor36, 4, j101);
                    long j102 = j95 + rotlXor34;
                    long rotlXor46 = ThreefishEngine.rotlXor(rotlXor34, 53, j102);
                    long j103 = j96 + rotlXor35;
                    long rotlXor47 = ThreefishEngine.rotlXor(rotlXor35, 42, j103);
                    long j104 = j93 + rotlXor33;
                    long rotlXor48 = ThreefishEngine.rotlXor(rotlXor33, 41, j104);
                    long j105 = j97 + rotlXor45;
                    long rotlXor49 = ThreefishEngine.rotlXor(rotlXor45, 31, j105);
                    long j106 = j98 + rotlXor47;
                    long rotlXor50 = ThreefishEngine.rotlXor(rotlXor47, 44, j106);
                    long j107 = j100 + rotlXor46;
                    long rotlXor51 = ThreefishEngine.rotlXor(rotlXor46, 47, j107);
                    long j108 = j99 + rotlXor48;
                    long rotlXor52 = ThreefishEngine.rotlXor(rotlXor48, 46, j108);
                    long j109 = j102 + rotlXor44;
                    long rotlXor53 = ThreefishEngine.rotlXor(rotlXor44, 19, j109);
                    long j110 = j103 + rotlXor42;
                    long rotlXor54 = ThreefishEngine.rotlXor(rotlXor42, 42, j110);
                    long j111 = j104 + rotlXor43;
                    long rotlXor55 = ThreefishEngine.rotlXor(rotlXor43, 44, j111);
                    long j112 = j101 + rotlXor41;
                    long rotlXor56 = ThreefishEngine.rotlXor(rotlXor41, 25, j112);
                    long j113 = j105 + rotlXor53;
                    long rotlXor57 = ThreefishEngine.rotlXor(rotlXor53, 9, j113);
                    long j114 = j106 + rotlXor55;
                    long rotlXor58 = ThreefishEngine.rotlXor(rotlXor55, 48, j114);
                    long j115 = j108 + rotlXor54;
                    long rotlXor59 = ThreefishEngine.rotlXor(rotlXor54, 35, j115);
                    long j116 = j107 + rotlXor56;
                    long rotlXor60 = ThreefishEngine.rotlXor(rotlXor56, 52, j116);
                    long j117 = j110 + rotlXor52;
                    long rotlXor61 = ThreefishEngine.rotlXor(rotlXor52, 23, j117);
                    long j118 = j111 + rotlXor50;
                    long rotlXor62 = ThreefishEngine.rotlXor(rotlXor50, 31, j118);
                    long j119 = j112 + rotlXor51;
                    long rotlXor63 = ThreefishEngine.rotlXor(rotlXor51, 37, j119);
                    long j120 = j109 + rotlXor49;
                    long rotlXor64 = ThreefishEngine.rotlXor(rotlXor49, 20, j120);
                    j24 = j113 + jArr3[i11];
                    j25 = rotlXor61 + jArr3[i12];
                    j26 = j114 + jArr3[i13];
                    j27 = rotlXor63 + jArr3[i14];
                    j28 = j116 + jArr3[i15];
                    j29 = rotlXor62 + jArr3[i16];
                    j30 = j115 + jArr3[i17];
                    j31 = rotlXor64 + jArr3[i18];
                    j32 = j118 + jArr3[i19];
                    j33 = rotlXor60 + jArr3[i20];
                    j34 = j119 + jArr3[i21];
                    j35 = rotlXor58 + jArr3[i22];
                    j36 = j120 + jArr3[i23];
                    j37 = rotlXor59 + jArr3[i24] + jArr4[i25];
                    j38 = j117 + jArr3[i26] + jArr4[i10 + 2];
                    j39 = rotlXor57 + jArr3[i9 + 16] + j87 + 1;
                    i8 += 2;
                    iArr2 = iArr2;
                    iArr = iArr;
                    jArr4 = jArr4;
                    jArr3 = jArr3;
                }
                jArr2[0] = j24;
                jArr2[1] = j25;
                jArr2[2] = j26;
                jArr2[3] = j27;
                jArr2[4] = j28;
                jArr2[5] = j29;
                jArr2[6] = j30;
                jArr2[7] = j31;
                jArr2[8] = j32;
                jArr2[9] = j33;
                jArr2[10] = j34;
                jArr2[11] = j35;
                jArr2[12] = j36;
                jArr2[13] = j37;
                jArr2[14] = j38;
                jArr2[15] = j39;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class Threefish256Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0 = 14;
        private static final int ROTATION_0_1 = 16;
        private static final int ROTATION_1_0 = 52;
        private static final int ROTATION_1_1 = 57;
        private static final int ROTATION_2_0 = 23;
        private static final int ROTATION_2_1 = 40;
        private static final int ROTATION_3_0 = 5;
        private static final int ROTATION_3_1 = 37;
        private static final int ROTATION_4_0 = 25;
        private static final int ROTATION_4_1 = 33;
        private static final int ROTATION_5_0 = 46;
        private static final int ROTATION_5_1 = 12;
        private static final int ROTATION_6_0 = 58;
        private static final int ROTATION_6_1 = 22;
        private static final int ROTATION_7_0 = 32;
        private static final int ROTATION_7_1 = 32;

        public Threefish256Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // org.spongycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f9194t;
            int[] iArr = ThreefishEngine.MOD5;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j8 = jArr[0];
                long j9 = jArr[1];
                long j10 = jArr[2];
                long j11 = jArr[3];
                int i8 = 17;
                for (int i9 = 1; i8 >= i9; i9 = 1) {
                    int i10 = iArr[i8];
                    int i11 = iArr2[i8];
                    int i12 = i10 + 1;
                    long j12 = j8 - jArr3[i12];
                    int i13 = i10 + 2;
                    int i14 = i11 + 1;
                    long j13 = j9 - (jArr3[i13] + jArr4[i14]);
                    int i15 = i10 + 3;
                    long j14 = j10 - (jArr3[i15] + jArr4[i11 + 2]);
                    long j15 = i8;
                    long xorRotr = ThreefishEngine.xorRotr(j11 - ((jArr3[i10 + 4] + j15) + 1), 32, j12);
                    long j16 = j12 - xorRotr;
                    long xorRotr2 = ThreefishEngine.xorRotr(j13, 32, j14);
                    long j17 = j14 - xorRotr2;
                    long xorRotr3 = ThreefishEngine.xorRotr(xorRotr2, 58, j16);
                    long j18 = j16 - xorRotr3;
                    long xorRotr4 = ThreefishEngine.xorRotr(xorRotr, 22, j17);
                    long j19 = j17 - xorRotr4;
                    long xorRotr5 = ThreefishEngine.xorRotr(xorRotr4, 46, j18);
                    long j20 = j18 - xorRotr5;
                    long xorRotr6 = ThreefishEngine.xorRotr(xorRotr3, 12, j19);
                    long j21 = j19 - xorRotr6;
                    long xorRotr7 = ThreefishEngine.xorRotr(xorRotr6, 25, j20);
                    long xorRotr8 = ThreefishEngine.xorRotr(xorRotr5, 33, j21);
                    long j22 = (j20 - xorRotr7) - jArr3[i10];
                    long j23 = xorRotr7 - (jArr3[i12] + jArr4[i11]);
                    long j24 = (j21 - xorRotr8) - (jArr3[i13] + jArr4[i14]);
                    long xorRotr9 = ThreefishEngine.xorRotr(xorRotr8 - (jArr3[i15] + j15), 5, j22);
                    long j25 = j22 - xorRotr9;
                    long xorRotr10 = ThreefishEngine.xorRotr(j23, 37, j24);
                    long j26 = j24 - xorRotr10;
                    long xorRotr11 = ThreefishEngine.xorRotr(xorRotr10, 23, j25);
                    long j27 = j25 - xorRotr11;
                    long xorRotr12 = ThreefishEngine.xorRotr(xorRotr9, 40, j26);
                    long j28 = j26 - xorRotr12;
                    long xorRotr13 = ThreefishEngine.xorRotr(xorRotr12, 52, j27);
                    long j29 = j27 - xorRotr13;
                    long xorRotr14 = ThreefishEngine.xorRotr(xorRotr11, 57, j28);
                    long j30 = j28 - xorRotr14;
                    long xorRotr15 = ThreefishEngine.xorRotr(xorRotr14, 14, j29);
                    j8 = j29 - xorRotr15;
                    j11 = ThreefishEngine.xorRotr(xorRotr13, 16, j30);
                    j10 = j30 - j11;
                    i8 -= 2;
                    j9 = xorRotr15;
                    iArr = iArr;
                    iArr2 = iArr2;
                }
                long j31 = j9 - (jArr3[1] + jArr4[0]);
                long j32 = j10 - (jArr3[2] + jArr4[1]);
                jArr2[0] = j8 - jArr3[0];
                jArr2[1] = j31;
                jArr2[2] = j32;
                jArr2[3] = j11 - jArr3[3];
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // org.spongycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f9194t;
            int[] iArr = ThreefishEngine.MOD5;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j8 = jArr[0];
                long j9 = jArr[1];
                long j10 = jArr[2];
                long j11 = jArr[3];
                long j12 = j8 + jArr3[0];
                long j13 = j9 + jArr3[1] + jArr4[0];
                long j14 = j10 + jArr3[2] + jArr4[1];
                long j15 = j11 + jArr3[3];
                int i8 = 1;
                while (i8 < 18) {
                    int i9 = iArr[i8];
                    int i10 = iArr2[i8];
                    long j16 = j12 + j13;
                    long rotlXor = ThreefishEngine.rotlXor(j13, 14, j16);
                    long j17 = j14 + j15;
                    long rotlXor2 = ThreefishEngine.rotlXor(j15, 16, j17);
                    long j18 = j16 + rotlXor2;
                    long rotlXor3 = ThreefishEngine.rotlXor(rotlXor2, 52, j18);
                    long j19 = j17 + rotlXor;
                    long rotlXor4 = ThreefishEngine.rotlXor(rotlXor, 57, j19);
                    long j20 = j18 + rotlXor4;
                    long rotlXor5 = ThreefishEngine.rotlXor(rotlXor4, 23, j20);
                    long j21 = j19 + rotlXor3;
                    long rotlXor6 = ThreefishEngine.rotlXor(rotlXor3, 40, j21);
                    long j22 = j20 + rotlXor6;
                    long rotlXor7 = ThreefishEngine.rotlXor(rotlXor6, 5, j22);
                    long j23 = j21 + rotlXor5;
                    long rotlXor8 = ThreefishEngine.rotlXor(rotlXor5, 37, j23);
                    long j24 = j22 + jArr3[i9];
                    int i11 = i9 + 1;
                    long j25 = rotlXor8 + jArr3[i11] + jArr4[i10];
                    int i12 = i9 + 2;
                    int i13 = i10 + 1;
                    long j26 = j23 + jArr3[i12] + jArr4[i13];
                    int i14 = i9 + 3;
                    long j27 = i8;
                    long j28 = rotlXor7 + jArr3[i14] + j27;
                    long j29 = j24 + j25;
                    long rotlXor9 = ThreefishEngine.rotlXor(j25, 25, j29);
                    long j30 = j26 + j28;
                    long rotlXor10 = ThreefishEngine.rotlXor(j28, 33, j30);
                    long j31 = j29 + rotlXor10;
                    long rotlXor11 = ThreefishEngine.rotlXor(rotlXor10, 46, j31);
                    long j32 = j30 + rotlXor9;
                    long rotlXor12 = ThreefishEngine.rotlXor(rotlXor9, 12, j32);
                    long j33 = j31 + rotlXor12;
                    long rotlXor13 = ThreefishEngine.rotlXor(rotlXor12, 58, j33);
                    long j34 = j32 + rotlXor11;
                    long rotlXor14 = ThreefishEngine.rotlXor(rotlXor11, 22, j34);
                    long j35 = j33 + rotlXor14;
                    long rotlXor15 = ThreefishEngine.rotlXor(rotlXor14, 32, j35);
                    long j36 = j34 + rotlXor13;
                    long rotlXor16 = ThreefishEngine.rotlXor(rotlXor13, 32, j36);
                    j12 = j35 + jArr3[i11];
                    j13 = rotlXor16 + jArr3[i12] + jArr4[i13];
                    j14 = j36 + jArr3[i14] + jArr4[i10 + 2];
                    j15 = rotlXor15 + jArr3[i9 + 4] + j27 + 1;
                    i8 += 2;
                    iArr = iArr;
                    iArr2 = iArr2;
                }
                jArr2[0] = j12;
                jArr2[1] = j13;
                jArr2[2] = j14;
                jArr2[3] = j15;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class Threefish512Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0 = 46;
        private static final int ROTATION_0_1 = 36;
        private static final int ROTATION_0_2 = 19;
        private static final int ROTATION_0_3 = 37;
        private static final int ROTATION_1_0 = 33;
        private static final int ROTATION_1_1 = 27;
        private static final int ROTATION_1_2 = 14;
        private static final int ROTATION_1_3 = 42;
        private static final int ROTATION_2_0 = 17;
        private static final int ROTATION_2_1 = 49;
        private static final int ROTATION_2_2 = 36;
        private static final int ROTATION_2_3 = 39;
        private static final int ROTATION_3_0 = 44;
        private static final int ROTATION_3_1 = 9;
        private static final int ROTATION_3_2 = 54;
        private static final int ROTATION_3_3 = 56;
        private static final int ROTATION_4_0 = 39;
        private static final int ROTATION_4_1 = 30;
        private static final int ROTATION_4_2 = 34;
        private static final int ROTATION_4_3 = 24;
        private static final int ROTATION_5_0 = 13;
        private static final int ROTATION_5_1 = 50;
        private static final int ROTATION_5_2 = 10;
        private static final int ROTATION_5_3 = 17;
        private static final int ROTATION_6_0 = 25;
        private static final int ROTATION_6_1 = 29;
        private static final int ROTATION_6_2 = 39;
        private static final int ROTATION_6_3 = 43;
        private static final int ROTATION_7_0 = 8;
        private static final int ROTATION_7_1 = 35;
        private static final int ROTATION_7_2 = 56;
        private static final int ROTATION_7_3 = 22;

        protected Threefish512Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // org.spongycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f9194t;
            int[] iArr = ThreefishEngine.MOD9;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j8 = jArr[0];
                int i8 = 1;
                long j9 = jArr[1];
                long j10 = jArr[2];
                long j11 = jArr[3];
                long j12 = jArr[4];
                long j13 = jArr[5];
                long j14 = jArr[6];
                long j15 = jArr[7];
                int i9 = 17;
                while (i9 >= i8) {
                    int i10 = iArr[i9];
                    int i11 = iArr2[i9];
                    int i12 = i10 + 1;
                    long j16 = j8 - jArr3[i12];
                    int i13 = i10 + 2;
                    long j17 = j9 - jArr3[i13];
                    int i14 = i10 + 3;
                    long j18 = j10 - jArr3[i14];
                    int i15 = i10 + 4;
                    long j19 = j11 - jArr3[i15];
                    int i16 = i10 + 5;
                    long j20 = j12 - jArr3[i16];
                    int i17 = i10 + 6;
                    int i18 = i11 + 1;
                    long j21 = j13 - (jArr3[i17] + jArr4[i18]);
                    int i19 = i10 + 7;
                    long j22 = j14 - (jArr3[i19] + jArr4[i11 + 2]);
                    long j23 = i9;
                    long xorRotr = ThreefishEngine.xorRotr(j17, 8, j22);
                    long j24 = j22 - xorRotr;
                    long xorRotr2 = ThreefishEngine.xorRotr(j15 - ((jArr3[i10 + 8] + j23) + 1), 35, j16);
                    long j25 = j16 - xorRotr2;
                    long xorRotr3 = ThreefishEngine.xorRotr(j21, 56, j18);
                    long j26 = j18 - xorRotr3;
                    long xorRotr4 = ThreefishEngine.xorRotr(j19, 22, j20);
                    long j27 = j20 - xorRotr4;
                    long xorRotr5 = ThreefishEngine.xorRotr(xorRotr, 25, j27);
                    long j28 = j27 - xorRotr5;
                    long xorRotr6 = ThreefishEngine.xorRotr(xorRotr4, 29, j24);
                    long j29 = j24 - xorRotr6;
                    long xorRotr7 = ThreefishEngine.xorRotr(xorRotr3, 39, j25);
                    long j30 = j25 - xorRotr7;
                    long xorRotr8 = ThreefishEngine.xorRotr(xorRotr2, 43, j26);
                    long j31 = j26 - xorRotr8;
                    long xorRotr9 = ThreefishEngine.xorRotr(xorRotr5, 13, j31);
                    long j32 = j31 - xorRotr9;
                    long xorRotr10 = ThreefishEngine.xorRotr(xorRotr8, 50, j28);
                    long j33 = j28 - xorRotr10;
                    long xorRotr11 = ThreefishEngine.xorRotr(xorRotr7, 10, j29);
                    long j34 = j29 - xorRotr11;
                    long xorRotr12 = ThreefishEngine.xorRotr(xorRotr6, 17, j30);
                    long j35 = j30 - xorRotr12;
                    long xorRotr13 = ThreefishEngine.xorRotr(xorRotr9, 39, j35);
                    long xorRotr14 = ThreefishEngine.xorRotr(xorRotr12, 30, j32);
                    long xorRotr15 = ThreefishEngine.xorRotr(xorRotr11, 34, j33);
                    long j36 = j33 - xorRotr15;
                    long xorRotr16 = ThreefishEngine.xorRotr(xorRotr10, 24, j34);
                    long j37 = (j35 - xorRotr13) - jArr3[i10];
                    long j38 = xorRotr13 - jArr3[i12];
                    long j39 = (j32 - xorRotr14) - jArr3[i13];
                    long j40 = xorRotr14 - jArr3[i14];
                    long j41 = j36 - jArr3[i15];
                    long j42 = xorRotr15 - (jArr3[i16] + jArr4[i11]);
                    long j43 = (j34 - xorRotr16) - (jArr3[i17] + jArr4[i18]);
                    long xorRotr17 = ThreefishEngine.xorRotr(j38, 44, j43);
                    long j44 = j43 - xorRotr17;
                    long xorRotr18 = ThreefishEngine.xorRotr(xorRotr16 - (jArr3[i19] + j23), 9, j37);
                    long j45 = j37 - xorRotr18;
                    long xorRotr19 = ThreefishEngine.xorRotr(j42, 54, j39);
                    long j46 = j39 - xorRotr19;
                    long xorRotr20 = ThreefishEngine.xorRotr(j40, 56, j41);
                    long j47 = j41 - xorRotr20;
                    long xorRotr21 = ThreefishEngine.xorRotr(xorRotr17, 17, j47);
                    long j48 = j47 - xorRotr21;
                    long xorRotr22 = ThreefishEngine.xorRotr(xorRotr20, 49, j44);
                    long j49 = j44 - xorRotr22;
                    long xorRotr23 = ThreefishEngine.xorRotr(xorRotr19, 36, j45);
                    long j50 = j45 - xorRotr23;
                    long xorRotr24 = ThreefishEngine.xorRotr(xorRotr18, 39, j46);
                    long j51 = j46 - xorRotr24;
                    long xorRotr25 = ThreefishEngine.xorRotr(xorRotr21, 33, j51);
                    long j52 = j51 - xorRotr25;
                    long xorRotr26 = ThreefishEngine.xorRotr(xorRotr24, 27, j48);
                    long j53 = j48 - xorRotr26;
                    long xorRotr27 = ThreefishEngine.xorRotr(xorRotr23, 14, j49);
                    long j54 = j49 - xorRotr27;
                    long xorRotr28 = ThreefishEngine.xorRotr(xorRotr22, 42, j50);
                    long j55 = j50 - xorRotr28;
                    long xorRotr29 = ThreefishEngine.xorRotr(xorRotr25, 46, j55);
                    j8 = j55 - xorRotr29;
                    j11 = ThreefishEngine.xorRotr(xorRotr28, 36, j52);
                    j10 = j52 - j11;
                    long xorRotr30 = ThreefishEngine.xorRotr(xorRotr27, 19, j53);
                    j12 = j53 - xorRotr30;
                    j15 = ThreefishEngine.xorRotr(xorRotr26, 37, j54);
                    j14 = j54 - j15;
                    i9 -= 2;
                    j9 = xorRotr29;
                    j13 = xorRotr30;
                    iArr2 = iArr2;
                    jArr3 = jArr3;
                    i8 = 1;
                    jArr4 = jArr4;
                    iArr = iArr;
                }
                long j56 = j8 - jArr3[0];
                long j57 = j9 - jArr3[1];
                long j58 = j10 - jArr3[2];
                long j59 = j11 - jArr3[3];
                long j60 = j12 - jArr3[4];
                long j61 = j14 - (jArr3[6] + jArr4[1]);
                jArr2[0] = j56;
                jArr2[1] = j57;
                jArr2[2] = j58;
                jArr2[3] = j59;
                jArr2[4] = j60;
                jArr2[5] = j13 - (jArr3[5] + jArr4[0]);
                jArr2[6] = j61;
                jArr2[7] = j15 - jArr3[7];
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // org.spongycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f9194t;
            int[] iArr = ThreefishEngine.MOD9;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j8 = jArr[0];
                long j9 = jArr[1];
                long j10 = jArr[2];
                long j11 = jArr[3];
                long j12 = jArr[4];
                long j13 = jArr[5];
                long j14 = jArr[6];
                long j15 = jArr[7];
                long j16 = j8 + jArr3[0];
                long j17 = j9 + jArr3[1];
                long j18 = j10 + jArr3[2];
                long j19 = j11 + jArr3[3];
                long j20 = j12 + jArr3[4];
                long j21 = j13 + jArr3[5] + jArr4[0];
                long j22 = j14 + jArr3[6] + jArr4[1];
                long j23 = j15 + jArr3[7];
                int i8 = 1;
                while (i8 < 18) {
                    int i9 = iArr[i8];
                    int i10 = iArr2[i8];
                    long j24 = j16 + j17;
                    long rotlXor = ThreefishEngine.rotlXor(j17, 46, j24);
                    long j25 = j18 + j19;
                    long rotlXor2 = ThreefishEngine.rotlXor(j19, 36, j25);
                    long j26 = j20 + j21;
                    long rotlXor3 = ThreefishEngine.rotlXor(j21, 19, j26);
                    long j27 = j22 + j23;
                    long rotlXor4 = ThreefishEngine.rotlXor(j23, 37, j27);
                    long j28 = j25 + rotlXor;
                    long rotlXor5 = ThreefishEngine.rotlXor(rotlXor, 33, j28);
                    long j29 = j26 + rotlXor4;
                    long rotlXor6 = ThreefishEngine.rotlXor(rotlXor4, 27, j29);
                    long j30 = j27 + rotlXor3;
                    long rotlXor7 = ThreefishEngine.rotlXor(rotlXor3, 14, j30);
                    long j31 = j24 + rotlXor2;
                    long rotlXor8 = ThreefishEngine.rotlXor(rotlXor2, 42, j31);
                    long j32 = j29 + rotlXor5;
                    long rotlXor9 = ThreefishEngine.rotlXor(rotlXor5, 17, j32);
                    long j33 = j30 + rotlXor8;
                    long rotlXor10 = ThreefishEngine.rotlXor(rotlXor8, 49, j33);
                    long j34 = j31 + rotlXor7;
                    long rotlXor11 = ThreefishEngine.rotlXor(rotlXor7, 36, j34);
                    long j35 = j28 + rotlXor6;
                    long rotlXor12 = ThreefishEngine.rotlXor(rotlXor6, 39, j35);
                    long j36 = j33 + rotlXor9;
                    long rotlXor13 = ThreefishEngine.rotlXor(rotlXor9, 44, j36);
                    long j37 = j34 + rotlXor12;
                    long rotlXor14 = ThreefishEngine.rotlXor(rotlXor12, 9, j37);
                    long j38 = j35 + rotlXor11;
                    long rotlXor15 = ThreefishEngine.rotlXor(rotlXor11, 54, j38);
                    long j39 = j32 + rotlXor10;
                    long rotlXor16 = ThreefishEngine.rotlXor(rotlXor10, 56, j39);
                    long j40 = j37 + jArr3[i9];
                    int i11 = i9 + 1;
                    long j41 = rotlXor13 + jArr3[i11];
                    int i12 = i9 + 2;
                    long j42 = j38 + jArr3[i12];
                    int i13 = i9 + 3;
                    long j43 = rotlXor16 + jArr3[i13];
                    int i14 = i9 + 4;
                    long j44 = j39 + jArr3[i14];
                    int i15 = i9 + 5;
                    long j45 = rotlXor15 + jArr3[i15] + jArr4[i10];
                    int i16 = i9 + 6;
                    int i17 = i10 + 1;
                    long j46 = j36 + jArr3[i16] + jArr4[i17];
                    int i18 = i9 + 7;
                    long j47 = i8;
                    long j48 = rotlXor14 + jArr3[i18] + j47;
                    long j49 = j40 + j41;
                    long rotlXor17 = ThreefishEngine.rotlXor(j41, 39, j49);
                    long j50 = j42 + j43;
                    long rotlXor18 = ThreefishEngine.rotlXor(j43, 30, j50);
                    long j51 = j44 + j45;
                    long rotlXor19 = ThreefishEngine.rotlXor(j45, 34, j51);
                    long j52 = j46 + j48;
                    long rotlXor20 = ThreefishEngine.rotlXor(j48, 24, j52);
                    long j53 = j50 + rotlXor17;
                    long rotlXor21 = ThreefishEngine.rotlXor(rotlXor17, 13, j53);
                    long j54 = j51 + rotlXor20;
                    long rotlXor22 = ThreefishEngine.rotlXor(rotlXor20, 50, j54);
                    long j55 = j52 + rotlXor19;
                    long rotlXor23 = ThreefishEngine.rotlXor(rotlXor19, 10, j55);
                    long j56 = j49 + rotlXor18;
                    long rotlXor24 = ThreefishEngine.rotlXor(rotlXor18, 17, j56);
                    long j57 = j54 + rotlXor21;
                    long rotlXor25 = ThreefishEngine.rotlXor(rotlXor21, 25, j57);
                    long j58 = j55 + rotlXor24;
                    long rotlXor26 = ThreefishEngine.rotlXor(rotlXor24, 29, j58);
                    long j59 = j56 + rotlXor23;
                    long rotlXor27 = ThreefishEngine.rotlXor(rotlXor23, 39, j59);
                    long j60 = j53 + rotlXor22;
                    long rotlXor28 = ThreefishEngine.rotlXor(rotlXor22, 43, j60);
                    long j61 = j58 + rotlXor25;
                    long rotlXor29 = ThreefishEngine.rotlXor(rotlXor25, 8, j61);
                    long j62 = j59 + rotlXor28;
                    long rotlXor30 = ThreefishEngine.rotlXor(rotlXor28, 35, j62);
                    long j63 = j60 + rotlXor27;
                    long rotlXor31 = ThreefishEngine.rotlXor(rotlXor27, 56, j63);
                    long j64 = j57 + rotlXor26;
                    long rotlXor32 = ThreefishEngine.rotlXor(rotlXor26, 22, j64);
                    j16 = j62 + jArr3[i11];
                    j17 = rotlXor29 + jArr3[i12];
                    j18 = j63 + jArr3[i13];
                    j19 = rotlXor32 + jArr3[i14];
                    j20 = j64 + jArr3[i15];
                    j21 = rotlXor31 + jArr3[i16] + jArr4[i17];
                    j22 = j61 + jArr3[i18] + jArr4[i10 + 2];
                    j23 = rotlXor30 + jArr3[i9 + 8] + j47 + 1;
                    i8 += 2;
                    iArr = iArr;
                    iArr2 = iArr2;
                    jArr3 = jArr3;
                }
                jArr2[0] = j16;
                jArr2[1] = j17;
                jArr2[2] = j18;
                jArr2[3] = j19;
                jArr2[4] = j20;
                jArr2[5] = j21;
                jArr2[6] = j22;
                jArr2[7] = j23;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class ThreefishCipher {
        protected final long[] kw;

        /* renamed from: t  reason: collision with root package name */
        protected final long[] f9194t;

        protected ThreefishCipher(long[] jArr, long[] jArr2) {
            this.kw = jArr;
            this.f9194t = jArr2;
        }

        abstract void decryptBlock(long[] jArr, long[] jArr2);

        abstract void encryptBlock(long[] jArr, long[] jArr2);
    }

    static {
        int[] iArr = new int[80];
        MOD9 = iArr;
        MOD17 = new int[iArr.length];
        MOD5 = new int[iArr.length];
        MOD3 = new int[iArr.length];
        int i8 = 0;
        while (true) {
            int[] iArr2 = MOD9;
            if (i8 < iArr2.length) {
                MOD17[i8] = i8 % 17;
                iArr2[i8] = i8 % 9;
                MOD5[i8] = i8 % 5;
                MOD3[i8] = i8 % 3;
                i8++;
            } else {
                return;
            }
        }
    }

    public ThreefishEngine(int i8) {
        ThreefishCipher threefishCipher;
        long[] jArr = new long[5];
        this.f9193t = jArr;
        int i9 = i8 / 8;
        this.blocksizeBytes = i9;
        int i10 = i9 / 8;
        this.blocksizeWords = i10;
        this.currentBlock = new long[i10];
        long[] jArr2 = new long[(i10 * 2) + 1];
        this.kw = jArr2;
        if (i8 == 256) {
            threefishCipher = new Threefish256Cipher(jArr2, jArr);
        } else if (i8 == 512) {
            threefishCipher = new Threefish512Cipher(jArr2, jArr);
        } else if (i8 == 1024) {
            threefishCipher = new Threefish1024Cipher(jArr2, jArr);
        } else {
            throw new IllegalArgumentException("Invalid blocksize - Threefish is defined with block size of 256, 512, or 1024 bits");
        }
        this.cipher = threefishCipher;
    }

    public static long bytesToWord(byte[] bArr, int i8) {
        if (i8 + 8 <= bArr.length) {
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            int i11 = i10 + 1;
            int i12 = i11 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            return ((bArr[i14 + 1] & 255) << 56) | (bArr[i8] & 255) | ((bArr[i9] & 255) << 8) | ((bArr[i10] & 255) << 16) | ((bArr[i11] & 255) << 24) | ((bArr[i12] & 255) << 32) | ((bArr[i13] & 255) << 40) | ((bArr[i14] & 255) << 48);
        }
        throw new IllegalArgumentException();
    }

    static long rotlXor(long j8, int i8, long j9) {
        return ((j8 >>> (-i8)) | (j8 << i8)) ^ j9;
    }

    private void setKey(long[] jArr) {
        if (jArr.length == this.blocksizeWords) {
            long j8 = C_240;
            int i8 = 0;
            while (true) {
                int i9 = this.blocksizeWords;
                if (i8 < i9) {
                    long[] jArr2 = this.kw;
                    jArr2[i8] = jArr[i8];
                    j8 ^= jArr2[i8];
                    i8++;
                } else {
                    long[] jArr3 = this.kw;
                    jArr3[i9] = j8;
                    System.arraycopy(jArr3, 0, jArr3, i9 + 1, i9);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Threefish key must be same size as block (" + this.blocksizeWords + " words)");
        }
    }

    private void setTweak(long[] jArr) {
        if (jArr.length == 2) {
            long[] jArr2 = this.f9193t;
            jArr2[0] = jArr[0];
            jArr2[1] = jArr[1];
            jArr2[2] = jArr2[0] ^ jArr2[1];
            jArr2[3] = jArr2[0];
            jArr2[4] = jArr2[1];
            return;
        }
        throw new IllegalArgumentException("Tweak must be 2 words.");
    }

    public static void wordToBytes(long j8, byte[] bArr, int i8) {
        if (i8 + 8 <= bArr.length) {
            int i9 = i8 + 1;
            bArr[i8] = (byte) j8;
            int i10 = i9 + 1;
            bArr[i9] = (byte) (j8 >> 8);
            int i11 = i10 + 1;
            bArr[i10] = (byte) (j8 >> 16);
            int i12 = i11 + 1;
            bArr[i11] = (byte) (j8 >> 24);
            int i13 = i12 + 1;
            bArr[i12] = (byte) (j8 >> 32);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (j8 >> 40);
            bArr[i14] = (byte) (j8 >> 48);
            bArr[i14 + 1] = (byte) (j8 >> 56);
            return;
        }
        throw new IllegalArgumentException();
    }

    static long xorRotr(long j8, int i8, long j9) {
        long j10 = j8 ^ j9;
        return (j10 << (-i8)) | (j10 >>> i8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Threefish-" + (this.blocksizeBytes * 8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.blocksizeBytes;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        byte[] bArr;
        byte[] bArr2;
        long[] jArr;
        long[] jArr2 = null;
        if (cipherParameters instanceof TweakableBlockCipherParameters) {
            TweakableBlockCipherParameters tweakableBlockCipherParameters = (TweakableBlockCipherParameters) cipherParameters;
            bArr2 = tweakableBlockCipherParameters.getKey().getKey();
            bArr = tweakableBlockCipherParameters.getTweak();
        } else if (cipherParameters instanceof KeyParameter) {
            bArr2 = ((KeyParameter) cipherParameters).getKey();
            bArr = null;
        } else {
            throw new IllegalArgumentException("Invalid parameter passed to Threefish init - " + cipherParameters.getClass().getName());
        }
        if (bArr2 == null) {
            jArr = null;
        } else if (bArr2.length == this.blocksizeBytes) {
            int i8 = this.blocksizeWords;
            jArr = new long[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                jArr[i9] = bytesToWord(bArr2, i9 * 8);
            }
        } else {
            throw new IllegalArgumentException("Threefish key must be same size as block (" + this.blocksizeBytes + " bytes)");
        }
        if (bArr != null) {
            if (bArr.length == 16) {
                jArr2 = new long[]{bytesToWord(bArr, 0), bytesToWord(bArr, 8)};
            } else {
                throw new IllegalArgumentException("Threefish tweak must be 16 bytes");
            }
        }
        init(z7, jArr, jArr2);
    }

    public void init(boolean z7, long[] jArr, long[] jArr2) {
        this.forEncryption = z7;
        if (jArr != null) {
            setKey(jArr);
        }
        if (jArr2 != null) {
            setTweak(jArr2);
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int i10 = this.blocksizeBytes;
        if (i8 + i10 > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        } else if (i10 + i9 <= bArr2.length) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.blocksizeBytes; i12 += 8) {
                this.currentBlock[i12 >> 3] = bytesToWord(bArr, i8 + i12);
            }
            long[] jArr = this.currentBlock;
            processBlock(jArr, jArr);
            while (true) {
                int i13 = this.blocksizeBytes;
                if (i11 >= i13) {
                    return i13;
                }
                wordToBytes(this.currentBlock[i11 >> 3], bArr2, i9 + i11);
                i11 += 8;
            }
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public int processBlock(long[] jArr, long[] jArr2) {
        long[] jArr3 = this.kw;
        int i8 = this.blocksizeWords;
        if (jArr3[i8] == 0) {
            throw new IllegalStateException("Threefish engine not initialised");
        } else if (jArr.length != i8) {
            throw new DataLengthException("Input buffer too short");
        } else if (jArr2.length == i8) {
            if (this.forEncryption) {
                this.cipher.encryptBlock(jArr, jArr2);
            } else {
                this.cipher.decryptBlock(jArr, jArr2);
            }
            return this.blocksizeWords;
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}

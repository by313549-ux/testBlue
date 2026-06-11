package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.crypto.signers.PSSSigner;
import v6.a;
import v6.e;
import v6.g;

/* loaded from: classes.dex */
public class DSTU7564Digest implements ExtendedDigest, e {
    private static final int BITS_IN_BYTE = 8;
    private static final int NB_1024 = 16;
    private static final int NB_512 = 8;
    private static final int NR_1024 = 14;
    private static final int NR_512 = 10;
    private static final int REDUCTIONAL_POLYNOMIAL = 285;
    private static final int ROWS = 8;
    private static final int STATE_BYTES_SIZE_1024 = 128;
    private static final int STATE_BYTES_SIZE_512 = 64;
    private static final byte[][] mds_matrix = {new byte[]{1, 1, 5, 1, 8, 6, 7, 4}, new byte[]{4, 1, 1, 5, 1, 8, 6, 7}, new byte[]{7, 4, 1, 1, 5, 1, 8, 6}, new byte[]{6, 7, 4, 1, 1, 5, 1, 8}, new byte[]{8, 6, 7, 4, 1, 1, 5, 1}, new byte[]{1, 8, 6, 7, 4, 1, 1, 5}, new byte[]{5, 1, 8, 6, 7, 4, 1, 1}, new byte[]{1, 5, 1, 8, 6, 7, 4, 1}};
    private static final byte[][] sBoxes = {new byte[]{-88, 67, 95, 6, 107, 117, 108, 89, 113, -33, -121, -107, 23, -16, -40, 9, 109, -13, 29, -53, -55, 77, 44, -81, 121, -32, -105, -3, 111, 75, 69, 57, 62, -35, -93, 79, -76, -74, -102, 14, 31, -65, 21, -31, 73, -46, -109, -58, -110, 114, -98, 97, -47, 99, -6, -18, -12, 25, -43, -83, 88, -92, -69, -95, -36, -14, -125, 55, 66, -28, 122, 50, -100, -52, -85, 74, -113, 110, 4, 39, 46, -25, -30, 90, -106, 22, 35, 43, -62, 101, 102, 15, PSSSigner.TRAILER_IMPLICIT, -87, 71, 65, 52, 72, -4, -73, 106, -120, -91, 83, -122, -7, 91, -37, 56, 123, -61, 30, 34, 51, 36, 40, 54, -57, -78, 59, -114, 119, -70, -11, 20, -97, 8, 85, -101, 76, -2, 96, 92, -38, 24, 70, -51, 125, 33, -80, 63, 27, -119, -1, -21, -124, 105, 58, -99, -41, -45, 112, 103, 64, -75, -34, 93, 48, -111, -79, 120, 17, 1, -27, 0, 104, -104, -96, -59, 2, -90, 116, 45, 11, -94, 118, -77, -66, -50, -67, -82, -23, -118, 49, 28, -20, -15, -103, -108, -86, -10, 38, 47, -17, -24, -116, 53, 3, -44, Byte.MAX_VALUE, -5, 5, -63, 94, -112, 32, 61, -126, -9, -22, 10, 13, 126, -8, 80, 26, -60, 7, 87, -72, 60, 98, -29, -56, -84, 82, 100, 16, -48, -39, 19, 12, 18, 41, 81, -71, -49, -42, 115, -115, -127, 84, -64, -19, 78, 68, -89, 42, -123, 37, -26, -54, 124, -117, 86, Byte.MIN_VALUE}, new byte[]{-50, -69, -21, -110, -22, -53, 19, -63, -23, 58, -42, -78, -46, -112, 23, -8, 66, 21, 86, -76, 101, 28, -120, 67, -59, 92, 54, -70, -11, 87, 103, -115, 49, -10, 100, 88, -98, -12, 34, -86, 117, 15, 2, -79, -33, 109, 115, 77, 124, 38, 46, -9, 8, 93, 68, 62, -97, 20, -56, -82, 84, 16, -40, PSSSigner.TRAILER_IMPLICIT, 26, 107, 105, -13, -67, 51, -85, -6, -47, -101, 104, 78, 22, -107, -111, -18, 76, 99, -114, 91, -52, 60, 25, -95, -127, 73, 123, -39, 111, 55, 96, -54, -25, 43, 72, -3, -106, 69, -4, 65, 18, 13, 121, -27, -119, -116, -29, 32, 48, -36, -73, 108, 74, -75, 63, -105, -44, 98, 45, 6, -92, -91, -125, 95, 42, -38, -55, 0, 126, -94, 85, -65, 17, -43, -100, -49, 14, 10, 61, 81, 125, -109, 27, -2, -60, 71, 9, -122, 11, -113, -99, 106, 7, -71, -80, -104, 24, 50, 113, 75, -17, 59, 112, -96, -28, 64, -1, -61, -87, -26, 120, -7, -117, 70, Byte.MIN_VALUE, 30, 56, -31, -72, -88, -32, 12, 35, 118, 29, 37, 36, 5, -15, 110, -108, 40, -102, -124, -24, -93, 79, 119, -45, -123, -30, 82, -14, -126, 80, 122, 47, 116, 83, -77, 97, -81, 57, 53, -34, -51, 31, -103, -84, -83, 114, 44, -35, -48, -121, -66, 94, -90, -20, 4, -58, 3, 52, -5, -37, 89, -74, -62, 1, -16, 90, -19, -89, 102, 33, Byte.MAX_VALUE, -118, 39, -57, -64, 41, -41}, new byte[]{-109, -39, -102, -75, -104, 34, 69, -4, -70, 106, -33, 2, -97, -36, 81, 89, 74, 23, 43, -62, -108, -12, -69, -93, 98, -28, 113, -44, -51, 112, 22, -31, 73, 60, -64, -40, 92, -101, -83, -123, 83, -95, 122, -56, 45, -32, -47, 114, -90, 44, -60, -29, 118, 120, -73, -76, 9, 59, 14, 65, 76, -34, -78, -112, 37, -91, -41, 3, 17, 0, -61, 46, -110, -17, 78, 18, -99, 125, -53, 53, 16, -43, 79, -98, 77, -87, 85, -58, -48, 123, 24, -105, -45, 54, -26, 72, 86, -127, -113, 119, -52, -100, -71, -30, -84, -72, 47, 21, -92, 124, -38, 56, 30, 11, 5, -42, 20, 110, 108, 126, 102, -3, -79, -27, 96, -81, 94, 51, -121, -55, -16, 93, 109, 63, -120, -115, -57, -9, 29, -23, -20, -19, Byte.MIN_VALUE, 41, 39, -49, -103, -88, 80, 15, 55, 36, 40, 48, -107, -46, 62, 91, 64, -125, -77, 105, 87, 31, 7, 28, -118, PSSSigner.TRAILER_IMPLICIT, 32, -21, -50, -114, -85, -18, 49, -94, 115, -7, -54, 58, 26, -5, 13, -63, -2, -6, -14, 111, -67, -106, -35, 67, 82, -74, 8, -13, -82, -66, 25, -119, 50, 38, -80, -22, 75, 100, -124, -126, 107, -11, 121, -65, 1, 95, 117, 99, 27, 35, 61, 104, 42, 101, -24, -111, -10, -1, 19, 88, -15, 71, 10, Byte.MAX_VALUE, -59, -89, -25, 97, 90, 6, 70, 68, 66, 4, -96, -37, 57, -122, 84, -86, -116, 52, 33, -117, -8, 12, 116, 103}, new byte[]{104, -115, -54, 77, 115, 75, 78, 42, -44, 82, 38, -77, 84, 30, 25, 31, 34, 3, 70, 61, 45, 74, 83, -125, 19, -118, -73, -43, 37, 121, -11, -67, 88, 47, 13, 2, -19, 81, -98, 17, -14, 62, 85, 94, -47, 22, 60, 102, 112, 93, -13, 69, 64, -52, -24, -108, 86, 8, -50, 26, 58, -46, -31, -33, -75, 56, 110, 14, -27, -12, -7, -122, -23, 79, -42, -123, 35, -49, 50, -103, 49, 20, -82, -18, -56, 72, -45, 48, -95, -110, 65, -79, 24, -60, 44, 113, 114, 68, 21, -3, 55, -66, 95, -86, -101, -120, -40, -85, -119, -100, -6, 96, -22, PSSSigner.TRAILER_IMPLICIT, 98, 12, 36, -90, -88, -20, 103, 32, -37, 124, 40, -35, -84, 91, 52, 126, 16, -15, 123, -113, 99, -96, 5, -102, 67, 119, 33, -65, 39, 9, -61, -97, -74, -41, 41, -62, -21, -64, -92, -117, -116, 29, -5, -1, -63, -78, -105, 46, -8, 101, -10, 117, 7, 4, 73, 51, -28, -39, -71, -48, 66, -57, 108, -112, 0, -114, 111, 80, 1, -59, -38, 71, 63, -51, 105, -94, -30, 122, -89, -58, -109, 15, 10, 6, -26, 43, -106, -93, 28, -81, 106, 18, -124, 57, -25, -80, -126, -9, -2, -99, -121, 92, -127, 53, -34, -76, -91, -4, Byte.MIN_VALUE, -17, -53, -69, 107, 118, -70, 90, 125, 120, 11, -107, -29, -83, 116, -104, 59, 54, 100, 109, -36, -16, 89, -87, 76, 23, Byte.MAX_VALUE, -111, -72, -55, 87, 27, -32, 97}};
    private int blockSize;
    private byte[] buf;
    private int bufOff;
    private int columns;
    private int hashSize;
    private long inputLength;
    private byte[] mixColumnsResult;
    private byte[] padded;
    private int rounds;
    private byte[][] state;
    private byte[] tempBuffer;
    private long[] tempLongBuffer;
    private byte[][] tempState1;
    private byte[][] tempState2;

    public DSTU7564Digest(int i8) {
        byte[][] bArr;
        if (i8 == 256 || i8 == 384 || i8 == 512) {
            this.hashSize = i8 / 8;
            if (i8 > 256) {
                this.blockSize = STATE_BYTES_SIZE_1024;
                this.columns = 16;
                this.rounds = 14;
                this.state = new byte[STATE_BYTES_SIZE_1024];
            } else {
                this.blockSize = 64;
                this.columns = 8;
                this.rounds = 10;
                this.state = new byte[64];
            }
            int i9 = 0;
            while (true) {
                bArr = this.state;
                if (i9 >= bArr.length) {
                    break;
                }
                bArr[i9] = new byte[this.columns];
                i9++;
            }
            bArr[0][0] = (byte) bArr.length;
            this.padded = null;
            this.tempState1 = new byte[STATE_BYTES_SIZE_1024];
            this.tempState2 = new byte[STATE_BYTES_SIZE_1024];
            for (int i10 = 0; i10 < this.state.length; i10++) {
                this.tempState1[i10] = new byte[8];
                this.tempState2[i10] = new byte[8];
            }
            this.tempBuffer = new byte[16];
            this.mixColumnsResult = new byte[8];
            this.tempLongBuffer = new long[this.columns];
            this.buf = new byte[this.blockSize];
            return;
        }
        throw new IllegalArgumentException("Hash size is not recommended. Use 256/384/512 instead");
    }

    public DSTU7564Digest(DSTU7564Digest dSTU7564Digest) {
        copyIn(dSTU7564Digest);
    }

    private void P() {
        for (int i8 = 0; i8 < this.rounds; i8++) {
            for (int i9 = 0; i9 < this.columns; i9++) {
                byte[] bArr = this.tempState1[i9];
                bArr[0] = (byte) (bArr[0] ^ ((byte) ((i9 * 16) ^ i8)));
            }
            for (int i10 = 0; i10 < 8; i10++) {
                for (int i11 = 0; i11 < this.columns; i11++) {
                    byte[][] bArr2 = this.tempState1;
                    bArr2[i11][i10] = sBoxes[i10 % 4][bArr2[i11][i10] & 255];
                }
            }
            int i12 = -1;
            int i13 = 0;
            while (i13 < 8) {
                i12 = (i13 == 7 && this.columns == 16) ? 11 : i12 + 1;
                int i14 = 0;
                while (true) {
                    int i15 = this.columns;
                    if (i14 >= i15) {
                        break;
                    }
                    this.tempBuffer[(i14 + i12) % i15] = this.tempState1[i14][i13];
                    i14++;
                }
                for (int i16 = 0; i16 < this.columns; i16++) {
                    this.tempState1[i16][i13] = this.tempBuffer[i16];
                }
                i13++;
            }
            for (int i17 = 0; i17 < this.columns; i17++) {
                a.s(this.mixColumnsResult, (byte) 0);
                for (int i18 = 7; i18 >= 0; i18--) {
                    byte b8 = 0;
                    for (int i19 = 7; i19 >= 0; i19--) {
                        b8 = (byte) (b8 ^ multiplyGF(this.tempState1[i17][i19], mds_matrix[i18][i19]));
                    }
                    this.mixColumnsResult[i18] = b8;
                }
                for (int i20 = 0; i20 < 8; i20++) {
                    this.tempState1[i17][i20] = this.mixColumnsResult[i20];
                }
            }
        }
    }

    private void Q() {
        for (int i8 = 0; i8 < this.rounds; i8++) {
            for (int i9 = 0; i9 < this.columns; i9++) {
                this.tempLongBuffer[i9] = g.m(this.tempState2[i9], 0);
                long[] jArr = this.tempLongBuffer;
                jArr[i9] = jArr[i9] + (67818912035696883L ^ (((((this.columns - i9) - 1) * 16) ^ i8) << 56));
                g.r(jArr[i9], this.tempState2[i9], 0);
            }
            for (int i10 = 0; i10 < 8; i10++) {
                for (int i11 = 0; i11 < this.columns; i11++) {
                    byte[][] bArr = this.tempState2;
                    bArr[i11][i10] = sBoxes[i10 % 4][bArr[i11][i10] & 255];
                }
            }
            int i12 = -1;
            int i13 = 0;
            while (i13 < 8) {
                i12 = (i13 == 7 && this.columns == 16) ? 11 : i12 + 1;
                int i14 = 0;
                while (true) {
                    int i15 = this.columns;
                    if (i14 >= i15) {
                        break;
                    }
                    this.tempBuffer[(i14 + i12) % i15] = this.tempState2[i14][i13];
                    i14++;
                }
                for (int i16 = 0; i16 < this.columns; i16++) {
                    this.tempState2[i16][i13] = this.tempBuffer[i16];
                }
                i13++;
            }
            for (int i17 = 0; i17 < this.columns; i17++) {
                a.s(this.mixColumnsResult, (byte) 0);
                for (int i18 = 7; i18 >= 0; i18--) {
                    byte b8 = 0;
                    for (int i19 = 7; i19 >= 0; i19--) {
                        b8 = (byte) (b8 ^ multiplyGF(this.tempState2[i17][i19], mds_matrix[i18][i19]));
                    }
                    this.mixColumnsResult[i18] = b8;
                }
                for (int i20 = 0; i20 < 8; i20++) {
                    this.tempState2[i17][i20] = this.mixColumnsResult[i20];
                }
            }
        }
    }

    private void copyIn(DSTU7564Digest dSTU7564Digest) {
        this.hashSize = dSTU7564Digest.hashSize;
        this.blockSize = dSTU7564Digest.blockSize;
        this.columns = dSTU7564Digest.columns;
        this.rounds = dSTU7564Digest.rounds;
        this.padded = a.e(dSTU7564Digest.padded);
        this.state = a.k(dSTU7564Digest.state);
        this.tempState1 = a.k(dSTU7564Digest.tempState1);
        this.tempState2 = a.k(dSTU7564Digest.tempState2);
        this.tempBuffer = a.e(dSTU7564Digest.tempBuffer);
        this.mixColumnsResult = a.e(dSTU7564Digest.mixColumnsResult);
        this.tempLongBuffer = a.h(dSTU7564Digest.tempLongBuffer);
        this.inputLength = dSTU7564Digest.inputLength;
        this.bufOff = dSTU7564Digest.bufOff;
        this.buf = a.e(dSTU7564Digest.buf);
    }

    private byte multiplyGF(byte b8, byte b9) {
        byte b10 = 0;
        for (int i8 = 0; i8 < 8; i8++) {
            if ((b9 & 1) == 1) {
                b10 = (byte) (b10 ^ b8);
            }
            byte b11 = (byte) (b8 & Byte.MIN_VALUE);
            b8 = (byte) (b8 << 1);
            if (b11 == Byte.MIN_VALUE) {
                b8 = (byte) (b8 ^ 285);
            }
            b9 = (byte) (b9 >> 1);
        }
        return b10;
    }

    private byte[] pad(byte[] bArr, int i8, int i9) {
        int i10 = this.blockSize;
        if (i10 - i9 < 13) {
            i10 *= 2;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        bArr2[i9] = Byte.MIN_VALUE;
        g.r(this.inputLength * 8, bArr2, bArr2.length - 12);
        return bArr2;
    }

    private void processBlock(byte[] bArr, int i8) {
        for (int i9 = 0; i9 < this.state.length; i9++) {
            a.s(this.tempState1[i9], (byte) 0);
            a.s(this.tempState2[i9], (byte) 0);
        }
        for (int i10 = 0; i10 < 8; i10++) {
            for (int i11 = 0; i11 < this.columns; i11++) {
                int i12 = (i11 * 8) + i10 + i8;
                this.tempState1[i11][i10] = (byte) (this.state[i11][i10] ^ bArr[i12]);
                this.tempState2[i11][i10] = bArr[i12];
            }
        }
        P();
        Q();
        for (int i13 = 0; i13 < 8; i13++) {
            for (int i14 = 0; i14 < this.columns; i14++) {
                byte[] bArr2 = this.state[i14];
                bArr2[i13] = (byte) (bArr2[i13] ^ ((byte) (this.tempState1[i14][i13] ^ this.tempState2[i14][i13])));
            }
        }
    }

    @Override // v6.e
    public e copy() {
        return new DSTU7564Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        byte[] pad = pad(this.buf, 0, this.bufOff);
        this.padded = pad;
        int length = pad.length;
        int i9 = 0;
        while (length != 0) {
            processBlock(this.padded, i9);
            int i10 = this.blockSize;
            i9 += i10;
            length -= i10;
        }
        byte[][] bArr2 = new byte[STATE_BYTES_SIZE_1024];
        int i11 = 0;
        while (true) {
            byte[][] bArr3 = this.state;
            if (i11 >= bArr3.length) {
                break;
            }
            bArr2[i11] = new byte[8];
            System.arraycopy(bArr3[i11], 0, bArr2[i11], 0, 8);
            i11++;
        }
        for (int i12 = 0; i12 < this.rounds; i12++) {
            for (int i13 = 0; i13 < this.columns; i13++) {
                byte[] bArr4 = bArr2[i13];
                bArr4[0] = (byte) (bArr4[0] ^ ((byte) ((i13 * 16) ^ i12)));
            }
            for (int i14 = 0; i14 < 8; i14++) {
                for (int i15 = 0; i15 < this.columns; i15++) {
                    bArr2[i15][i14] = sBoxes[i14 % 4][bArr2[i15][i14] & 255];
                }
            }
            int i16 = -1;
            int i17 = 0;
            while (i17 < 8) {
                i16 = (i17 == 7 && this.columns == 16) ? 11 : i16 + 1;
                int i18 = 0;
                while (true) {
                    int i19 = this.columns;
                    if (i18 >= i19) {
                        break;
                    }
                    this.tempBuffer[(i18 + i16) % i19] = bArr2[i18][i17];
                    i18++;
                }
                for (int i20 = 0; i20 < this.columns; i20++) {
                    bArr2[i20][i17] = this.tempBuffer[i20];
                }
                i17++;
            }
            for (int i21 = 0; i21 < this.columns; i21++) {
                a.s(this.mixColumnsResult, (byte) 0);
                for (int i22 = 7; i22 >= 0; i22--) {
                    byte b8 = 0;
                    for (int i23 = 7; i23 >= 0; i23--) {
                        b8 = (byte) (b8 ^ multiplyGF(bArr2[i21][i23], mds_matrix[i22][i23]));
                    }
                    this.mixColumnsResult[i22] = b8;
                }
                for (int i24 = 0; i24 < 8; i24++) {
                    bArr2[i21][i24] = this.mixColumnsResult[i24];
                }
            }
        }
        for (int i25 = 0; i25 < 8; i25++) {
            for (int i26 = 0; i26 < this.columns; i26++) {
                byte[] bArr5 = this.state[i26];
                bArr5[i25] = (byte) (bArr5[i25] ^ bArr2[i26][i25]);
            }
        }
        int i27 = this.columns * 8;
        byte[] bArr6 = new byte[i27];
        int i28 = 0;
        for (int i29 = 0; i29 < this.columns; i29++) {
            for (int i30 = 0; i30 < 8; i30++) {
                bArr6[i28] = this.state[i29][i30];
                i28++;
            }
        }
        int i31 = this.hashSize;
        System.arraycopy(bArr6, i27 - i31, bArr, i8, i31);
        reset();
        return this.hashSize;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "DSTU7564";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.blockSize;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.hashSize;
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        byte[][] bArr;
        int i8 = 0;
        while (true) {
            bArr = this.state;
            if (i8 >= bArr.length) {
                break;
            }
            bArr[i8] = new byte[this.columns];
            i8++;
        }
        bArr[0][0] = (byte) bArr.length;
        this.inputLength = 0L;
        this.bufOff = 0;
        a.s(this.buf, (byte) 0);
        byte[] bArr2 = this.padded;
        if (bArr2 != null) {
            a.s(bArr2, (byte) 0);
        }
    }

    @Override // v6.e
    public void reset(e eVar) {
        copyIn((DSTU7564Digest) eVar);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        byte[] bArr = this.buf;
        int i8 = this.bufOff;
        int i9 = i8 + 1;
        this.bufOff = i9;
        bArr[i8] = b8;
        if (i9 == this.blockSize) {
            processBlock(bArr, 0);
            this.bufOff = 0;
        }
        this.inputLength++;
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        while (this.bufOff != 0 && i9 > 0) {
            i8++;
            update(bArr[i8]);
            i9--;
        }
        if (i9 > 0) {
            while (i9 > this.blockSize) {
                processBlock(bArr, i8);
                int i10 = this.blockSize;
                i8 += i10;
                this.inputLength += i10;
                i9 -= i10;
            }
            while (i9 > 0) {
                i8++;
                update(bArr[i8]);
                i9--;
            }
        }
    }
}

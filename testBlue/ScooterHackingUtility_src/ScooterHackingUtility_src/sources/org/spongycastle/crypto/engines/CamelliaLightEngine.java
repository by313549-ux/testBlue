package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.signers.PSSSigner;

/* loaded from: classes.dex */
public class CamelliaLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int MASK8 = 255;
    private boolean _keyis128;
    private boolean initialized;
    private static final int[] SIGMA = {-1600231809, 1003262091, -1233459112, 1286239154, -957401297, -380665154, 1426019237, -237801700, 283453434, -563598051, -1336506174, -1276722691};
    private static final byte[] SBOX1 = {112, -126, 44, -20, -77, 39, -64, -27, -28, -123, 87, 53, -22, 12, -82, 65, 35, -17, 107, -109, 69, 25, -91, 33, -19, 14, 79, 78, 29, 101, -110, -67, -122, -72, -81, -113, 124, -21, 31, -50, 62, 48, -36, 95, 94, -59, 11, 26, -90, -31, 57, -54, -43, 71, 93, 61, -39, 1, 90, -42, 81, 86, 108, 77, -117, 13, -102, 102, -5, -52, -80, 45, 116, 18, 43, 32, -16, -79, -124, -103, -33, 76, -53, -62, 52, 126, 118, 5, 109, -73, -87, 49, -47, 23, 4, -41, 20, 88, 58, 97, -34, 27, 17, 28, 50, 15, -100, 22, 83, 24, -14, 34, -2, 68, -49, -78, -61, -75, 122, -111, 36, 8, -24, -88, 96, -4, 105, 80, -86, -48, -96, 125, -95, -119, 98, -105, 84, 91, 30, -107, -32, -1, 100, -46, 16, -60, 0, 72, -93, -9, 117, -37, -118, 3, -26, -38, 9, 63, -35, -108, -121, 92, -125, 2, -51, 74, -112, 51, 115, 103, -10, -13, -99, Byte.MAX_VALUE, -65, -30, 82, -101, -40, 38, -56, 55, -58, 59, -127, -106, 111, 75, 19, -66, 99, 46, -23, 121, -89, -116, -97, 110, PSSSigner.TRAILER_IMPLICIT, -114, 41, -11, -7, -74, 47, -3, -76, 89, 120, -104, 6, 106, -25, 70, 113, -70, -44, 37, -85, 66, -120, -94, -115, -6, 114, 7, -71, 85, -8, -18, -84, 10, 54, 73, 42, 104, 60, 56, -15, -92, 64, 40, -45, 123, -69, -55, 67, -63, 21, -29, -83, -12, 119, -57, Byte.MIN_VALUE, -98};
    private int[] subkey = new int[96];
    private int[] kw = new int[8];
    private int[] ke = new int[12];
    private int[] state = new int[4];

    private int bytes2int(byte[] bArr, int i8) {
        int i9 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            i9 = (i9 << 8) + (bArr[i10 + i8] & 255);
        }
        return i9;
    }

    private void camelliaF2(int[] iArr, int[] iArr2, int i8) {
        int i9 = iArr[0] ^ iArr2[i8 + 0];
        int sbox4 = sbox4(i9 & MASK8) | (sbox3((i9 >>> 8) & MASK8) << 8) | (sbox2((i9 >>> 16) & MASK8) << 16);
        byte[] bArr = SBOX1;
        int i10 = iArr[1] ^ iArr2[i8 + 1];
        int leftRotate = leftRotate((sbox2((i10 >>> 24) & MASK8) << 24) | (bArr[i10 & MASK8] & 255) | (sbox4((i10 >>> 8) & MASK8) << 8) | (sbox3((i10 >>> 16) & MASK8) << 16), 8);
        int i11 = (((bArr[(i9 >>> 24) & MASK8] & 255) << 24) | sbox4) ^ leftRotate;
        int leftRotate2 = leftRotate(leftRotate, 8) ^ i11;
        int rightRotate = rightRotate(i11, 8) ^ leftRotate2;
        iArr[2] = (leftRotate(leftRotate2, 16) ^ rightRotate) ^ iArr[2];
        iArr[3] = leftRotate(rightRotate, 8) ^ iArr[3];
        int i12 = iArr[2] ^ iArr2[i8 + 2];
        int sbox42 = ((bArr[(i12 >>> 24) & MASK8] & 255) << 24) | sbox4(i12 & MASK8) | (sbox3((i12 >>> 8) & MASK8) << 8) | (sbox2((i12 >>> 16) & MASK8) << 16);
        int i13 = iArr2[i8 + 3] ^ iArr[3];
        int leftRotate3 = leftRotate((sbox2((i13 >>> 24) & MASK8) << 24) | (bArr[i13 & MASK8] & 255) | (sbox4((i13 >>> 8) & MASK8) << 8) | (sbox3((i13 >>> 16) & MASK8) << 16), 8);
        int i14 = sbox42 ^ leftRotate3;
        int leftRotate4 = leftRotate(leftRotate3, 8) ^ i14;
        int rightRotate2 = rightRotate(i14, 8) ^ leftRotate4;
        iArr[0] = (leftRotate(leftRotate4, 16) ^ rightRotate2) ^ iArr[0];
        iArr[1] = iArr[1] ^ leftRotate(rightRotate2, 8);
    }

    private void camelliaFLs(int[] iArr, int[] iArr2, int i8) {
        iArr[1] = iArr[1] ^ leftRotate(iArr[0] & iArr2[i8 + 0], 1);
        iArr[0] = iArr[0] ^ (iArr2[i8 + 1] | iArr[1]);
        iArr[2] = iArr[2] ^ (iArr2[i8 + 3] | iArr[3]);
        iArr[3] = leftRotate(iArr2[i8 + 2] & iArr[2], 1) ^ iArr[3];
    }

    private static void decroldq(int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        int i11 = i10 + 2;
        int i12 = i9 + 0;
        int i13 = i9 + 1;
        int i14 = 32 - i8;
        iArr2[i11] = (iArr[i12] << i8) | (iArr[i13] >>> i14);
        int i15 = i10 + 3;
        int i16 = i9 + 2;
        iArr2[i15] = (iArr[i13] << i8) | (iArr[i16] >>> i14);
        int i17 = i10 + 0;
        int i18 = i9 + 3;
        iArr2[i17] = (iArr[i16] << i8) | (iArr[i18] >>> i14);
        int i19 = i10 + 1;
        iArr2[i19] = (iArr[i18] << i8) | (iArr[i12] >>> i14);
        iArr[i12] = iArr2[i11];
        iArr[i13] = iArr2[i15];
        iArr[i16] = iArr2[i17];
        iArr[i18] = iArr2[i19];
    }

    private static void decroldqo32(int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        int i11 = i10 + 2;
        int i12 = i9 + 1;
        int i13 = i8 - 32;
        int i14 = i9 + 2;
        int i15 = 64 - i8;
        iArr2[i11] = (iArr[i12] << i13) | (iArr[i14] >>> i15);
        int i16 = i10 + 3;
        int i17 = i9 + 3;
        iArr2[i16] = (iArr[i14] << i13) | (iArr[i17] >>> i15);
        int i18 = i10 + 0;
        int i19 = i9 + 0;
        iArr2[i18] = (iArr[i17] << i13) | (iArr[i19] >>> i15);
        int i20 = i10 + 1;
        iArr2[i20] = (iArr[i12] >>> i15) | (iArr[i19] << i13);
        iArr[i19] = iArr2[i11];
        iArr[i12] = iArr2[i16];
        iArr[i14] = iArr2[i18];
        iArr[i17] = iArr2[i20];
    }

    private void int2bytes(int i8, byte[] bArr, int i9) {
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[(3 - i10) + i9] = (byte) i8;
            i8 >>>= 8;
        }
    }

    private byte lRot8(byte b8, int i8) {
        return (byte) (((b8 & MASK8) >>> (8 - i8)) | (b8 << i8));
    }

    private static int leftRotate(int i8, int i9) {
        return (i8 << i9) + (i8 >>> (32 - i9));
    }

    private int processBlock128(byte[] bArr, int i8, byte[] bArr2, int i9) {
        for (int i10 = 0; i10 < 4; i10++) {
            this.state[i10] = bytes2int(bArr, (i10 * 4) + i8);
            int[] iArr = this.state;
            iArr[i10] = iArr[i10] ^ this.kw[i10];
        }
        camelliaF2(this.state, this.subkey, 0);
        camelliaF2(this.state, this.subkey, 4);
        camelliaF2(this.state, this.subkey, 8);
        camelliaFLs(this.state, this.ke, 0);
        camelliaF2(this.state, this.subkey, 12);
        camelliaF2(this.state, this.subkey, 16);
        camelliaF2(this.state, this.subkey, 20);
        camelliaFLs(this.state, this.ke, 4);
        camelliaF2(this.state, this.subkey, 24);
        camelliaF2(this.state, this.subkey, 28);
        camelliaF2(this.state, this.subkey, 32);
        int[] iArr2 = this.state;
        int i11 = iArr2[2];
        int[] iArr3 = this.kw;
        iArr2[2] = iArr3[4] ^ i11;
        iArr2[3] = iArr2[3] ^ iArr3[5];
        iArr2[0] = iArr2[0] ^ iArr3[6];
        iArr2[1] = iArr3[7] ^ iArr2[1];
        int2bytes(iArr2[2], bArr2, i9);
        int2bytes(this.state[3], bArr2, i9 + 4);
        int2bytes(this.state[0], bArr2, i9 + 8);
        int2bytes(this.state[1], bArr2, i9 + 12);
        return 16;
    }

    private int processBlock192or256(byte[] bArr, int i8, byte[] bArr2, int i9) {
        for (int i10 = 0; i10 < 4; i10++) {
            this.state[i10] = bytes2int(bArr, (i10 * 4) + i8);
            int[] iArr = this.state;
            iArr[i10] = iArr[i10] ^ this.kw[i10];
        }
        camelliaF2(this.state, this.subkey, 0);
        camelliaF2(this.state, this.subkey, 4);
        camelliaF2(this.state, this.subkey, 8);
        camelliaFLs(this.state, this.ke, 0);
        camelliaF2(this.state, this.subkey, 12);
        camelliaF2(this.state, this.subkey, 16);
        camelliaF2(this.state, this.subkey, 20);
        camelliaFLs(this.state, this.ke, 4);
        camelliaF2(this.state, this.subkey, 24);
        camelliaF2(this.state, this.subkey, 28);
        camelliaF2(this.state, this.subkey, 32);
        camelliaFLs(this.state, this.ke, 8);
        camelliaF2(this.state, this.subkey, 36);
        camelliaF2(this.state, this.subkey, 40);
        camelliaF2(this.state, this.subkey, 44);
        int[] iArr2 = this.state;
        int i11 = iArr2[2];
        int[] iArr3 = this.kw;
        iArr2[2] = i11 ^ iArr3[4];
        iArr2[3] = iArr2[3] ^ iArr3[5];
        iArr2[0] = iArr2[0] ^ iArr3[6];
        iArr2[1] = iArr3[7] ^ iArr2[1];
        int2bytes(iArr2[2], bArr2, i9);
        int2bytes(this.state[3], bArr2, i9 + 4);
        int2bytes(this.state[0], bArr2, i9 + 8);
        int2bytes(this.state[1], bArr2, i9 + 12);
        return 16;
    }

    private static int rightRotate(int i8, int i9) {
        return (i8 >>> i9) + (i8 << (32 - i9));
    }

    private static void roldq(int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        int i11 = i10 + 0;
        int i12 = i9 + 0;
        int i13 = i9 + 1;
        int i14 = 32 - i8;
        iArr2[i11] = (iArr[i12] << i8) | (iArr[i13] >>> i14);
        int i15 = i10 + 1;
        int i16 = i9 + 2;
        iArr2[i15] = (iArr[i13] << i8) | (iArr[i16] >>> i14);
        int i17 = i10 + 2;
        int i18 = i9 + 3;
        iArr2[i17] = (iArr[i16] << i8) | (iArr[i18] >>> i14);
        int i19 = i10 + 3;
        iArr2[i19] = (iArr[i18] << i8) | (iArr[i12] >>> i14);
        iArr[i12] = iArr2[i11];
        iArr[i13] = iArr2[i15];
        iArr[i16] = iArr2[i17];
        iArr[i18] = iArr2[i19];
    }

    private static void roldqo32(int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        int i11 = i10 + 0;
        int i12 = i9 + 1;
        int i13 = i8 - 32;
        int i14 = i9 + 2;
        int i15 = 64 - i8;
        iArr2[i11] = (iArr[i12] << i13) | (iArr[i14] >>> i15);
        int i16 = i10 + 1;
        int i17 = i9 + 3;
        iArr2[i16] = (iArr[i14] << i13) | (iArr[i17] >>> i15);
        int i18 = i10 + 2;
        int i19 = i9 + 0;
        iArr2[i18] = (iArr[i17] << i13) | (iArr[i19] >>> i15);
        int i20 = i10 + 3;
        iArr2[i20] = (iArr[i12] >>> i15) | (iArr[i19] << i13);
        iArr[i19] = iArr2[i11];
        iArr[i12] = iArr2[i16];
        iArr[i14] = iArr2[i18];
        iArr[i17] = iArr2[i20];
    }

    private int sbox2(int i8) {
        return lRot8(SBOX1[i8], 1) & 255;
    }

    private int sbox3(int i8) {
        return lRot8(SBOX1[i8], 7) & 255;
    }

    private int sbox4(int i8) {
        return SBOX1[lRot8((byte) i8, 1) & 255] & 255;
    }

    private void setKey(boolean z7, byte[] bArr) {
        int[] iArr = new int[8];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        int length = bArr.length;
        if (length != 16) {
            if (length == 24) {
                iArr[0] = bytes2int(bArr, 0);
                iArr[1] = bytes2int(bArr, 4);
                iArr[2] = bytes2int(bArr, 8);
                iArr[3] = bytes2int(bArr, 12);
                iArr[4] = bytes2int(bArr, 16);
                iArr[5] = bytes2int(bArr, 20);
                iArr[6] = ~iArr[4];
                iArr[7] = ~iArr[5];
            } else if (length == 32) {
                iArr[0] = bytes2int(bArr, 0);
                iArr[1] = bytes2int(bArr, 4);
                iArr[2] = bytes2int(bArr, 8);
                iArr[3] = bytes2int(bArr, 12);
                iArr[4] = bytes2int(bArr, 16);
                iArr[5] = bytes2int(bArr, 20);
                iArr[6] = bytes2int(bArr, 24);
                iArr[7] = bytes2int(bArr, 28);
            } else {
                throw new IllegalArgumentException("key sizes are only 16/24/32 bytes.");
            }
            this._keyis128 = false;
        } else {
            this._keyis128 = true;
            iArr[0] = bytes2int(bArr, 0);
            iArr[1] = bytes2int(bArr, 4);
            iArr[2] = bytes2int(bArr, 8);
            iArr[3] = bytes2int(bArr, 12);
            iArr[7] = 0;
            iArr[6] = 0;
            iArr[5] = 0;
            iArr[4] = 0;
        }
        for (int i8 = 0; i8 < 4; i8++) {
            iArr2[i8] = iArr[i8] ^ iArr[i8 + 4];
        }
        camelliaF2(iArr2, SIGMA, 0);
        for (int i9 = 0; i9 < 4; i9++) {
            iArr2[i9] = iArr2[i9] ^ iArr[i9];
        }
        camelliaF2(iArr2, SIGMA, 4);
        if (this._keyis128) {
            int[] iArr5 = this.kw;
            if (z7) {
                iArr5[0] = iArr[0];
                iArr5[1] = iArr[1];
                iArr5[2] = iArr[2];
                iArr5[3] = iArr[3];
                roldq(15, iArr, 0, this.subkey, 4);
                roldq(30, iArr, 0, this.subkey, 12);
                roldq(15, iArr, 0, iArr4, 0);
                int[] iArr6 = this.subkey;
                iArr6[18] = iArr4[2];
                iArr6[19] = iArr4[3];
                roldq(17, iArr, 0, this.ke, 4);
                roldq(17, iArr, 0, this.subkey, 24);
                roldq(17, iArr, 0, this.subkey, 32);
                int[] iArr7 = this.subkey;
                iArr7[0] = iArr2[0];
                iArr7[1] = iArr2[1];
                iArr7[2] = iArr2[2];
                iArr7[3] = iArr2[3];
                roldq(15, iArr2, 0, iArr7, 8);
                roldq(15, iArr2, 0, this.ke, 0);
                roldq(15, iArr2, 0, iArr4, 0);
                int[] iArr8 = this.subkey;
                iArr8[16] = iArr4[0];
                iArr8[17] = iArr4[1];
                roldq(15, iArr2, 0, iArr8, 20);
                roldqo32(34, iArr2, 0, this.subkey, 28);
                roldq(17, iArr2, 0, this.kw, 4);
                return;
            }
            iArr5[4] = iArr[0];
            iArr5[5] = iArr[1];
            iArr5[6] = iArr[2];
            iArr5[7] = iArr[3];
            decroldq(15, iArr, 0, this.subkey, 28);
            decroldq(30, iArr, 0, this.subkey, 20);
            decroldq(15, iArr, 0, iArr4, 0);
            int[] iArr9 = this.subkey;
            iArr9[16] = iArr4[0];
            iArr9[17] = iArr4[1];
            decroldq(17, iArr, 0, this.ke, 0);
            decroldq(17, iArr, 0, this.subkey, 8);
            decroldq(17, iArr, 0, this.subkey, 0);
            int[] iArr10 = this.subkey;
            iArr10[34] = iArr2[0];
            iArr10[35] = iArr2[1];
            iArr10[32] = iArr2[2];
            iArr10[33] = iArr2[3];
            decroldq(15, iArr2, 0, iArr10, 24);
            decroldq(15, iArr2, 0, this.ke, 4);
            decroldq(15, iArr2, 0, iArr4, 0);
            int[] iArr11 = this.subkey;
            iArr11[18] = iArr4[2];
            iArr11[19] = iArr4[3];
            decroldq(15, iArr2, 0, iArr11, 12);
            decroldqo32(34, iArr2, 0, this.subkey, 4);
            roldq(17, iArr2, 0, this.kw, 0);
            return;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            iArr3[i10] = iArr2[i10] ^ iArr[i10 + 4];
        }
        camelliaF2(iArr3, SIGMA, 8);
        int[] iArr12 = this.kw;
        if (z7) {
            iArr12[0] = iArr[0];
            iArr12[1] = iArr[1];
            iArr12[2] = iArr[2];
            iArr12[3] = iArr[3];
            roldqo32(45, iArr, 0, this.subkey, 16);
            roldq(15, iArr, 0, this.ke, 4);
            roldq(17, iArr, 0, this.subkey, 32);
            roldqo32(34, iArr, 0, this.subkey, 44);
            roldq(15, iArr, 4, this.subkey, 4);
            roldq(15, iArr, 4, this.ke, 0);
            roldq(30, iArr, 4, this.subkey, 24);
            roldqo32(34, iArr, 4, this.subkey, 36);
            roldq(15, iArr2, 0, this.subkey, 8);
            roldq(30, iArr2, 0, this.subkey, 20);
            int[] iArr13 = this.ke;
            iArr13[8] = iArr2[1];
            iArr13[9] = iArr2[2];
            iArr13[10] = iArr2[3];
            iArr13[11] = iArr2[0];
            roldqo32(49, iArr2, 0, this.subkey, 40);
            int[] iArr14 = this.subkey;
            iArr14[0] = iArr3[0];
            iArr14[1] = iArr3[1];
            iArr14[2] = iArr3[2];
            iArr14[3] = iArr3[3];
            roldq(30, iArr3, 0, iArr14, 12);
            roldq(30, iArr3, 0, this.subkey, 28);
            roldqo32(51, iArr3, 0, this.kw, 4);
            return;
        }
        iArr12[4] = iArr[0];
        iArr12[5] = iArr[1];
        iArr12[6] = iArr[2];
        iArr12[7] = iArr[3];
        decroldqo32(45, iArr, 0, this.subkey, 28);
        decroldq(15, iArr, 0, this.ke, 4);
        decroldq(17, iArr, 0, this.subkey, 12);
        decroldqo32(34, iArr, 0, this.subkey, 0);
        decroldq(15, iArr, 4, this.subkey, 40);
        decroldq(15, iArr, 4, this.ke, 8);
        decroldq(30, iArr, 4, this.subkey, 20);
        decroldqo32(34, iArr, 4, this.subkey, 8);
        decroldq(15, iArr2, 0, this.subkey, 36);
        decroldq(30, iArr2, 0, this.subkey, 24);
        int[] iArr15 = this.ke;
        iArr15[2] = iArr2[1];
        iArr15[3] = iArr2[2];
        iArr15[0] = iArr2[3];
        iArr15[1] = iArr2[0];
        decroldqo32(49, iArr2, 0, this.subkey, 4);
        int[] iArr16 = this.subkey;
        iArr16[46] = iArr3[0];
        iArr16[47] = iArr3[1];
        iArr16[44] = iArr3[2];
        iArr16[45] = iArr3[3];
        decroldq(30, iArr3, 0, iArr16, 32);
        decroldq(30, iArr3, 0, this.subkey, 16);
        roldqo32(51, iArr3, 0, this.kw, 0);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Camellia";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            setKey(z7, ((KeyParameter) cipherParameters).getKey());
            this.initialized = true;
            return;
        }
        throw new IllegalArgumentException("only simple KeyParameter expected.");
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (!this.initialized) {
            throw new IllegalStateException("Camellia is not initialized");
        } else if (i8 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 16 <= bArr2.length) {
            return this._keyis128 ? processBlock128(bArr, i8, bArr2, i9) : processBlock192or256(bArr, i8, bArr2, i9);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}

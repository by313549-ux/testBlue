package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public class Shacal2Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 32;
    private static final int[] K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    private static final int ROUNDS = 64;
    private boolean forEncryption = false;
    private int[] workingKey = null;

    private void byteBlockToInts(byte[] bArr, int[] iArr, int i8, int i9) {
        while (i9 < 8) {
            int i10 = i8 + 1;
            int i11 = i10 + 1;
            int i12 = ((bArr[i8] & 255) << 24) | ((bArr[i10] & 255) << 16);
            int i13 = i11 + 1;
            int i14 = i12 | ((bArr[i11] & 255) << 8);
            i8 = i13 + 1;
            iArr[i9] = i14 | (bArr[i13] & 255);
            i9++;
        }
    }

    private void bytes2ints(byte[] bArr, int[] iArr, int i8, int i9) {
        while (i9 < bArr.length / 4) {
            int i10 = i8 + 1;
            int i11 = i10 + 1;
            int i12 = ((bArr[i8] & 255) << 24) | ((bArr[i10] & 255) << 16);
            int i13 = i11 + 1;
            int i14 = i12 | ((bArr[i11] & 255) << 8);
            i8 = i13 + 1;
            iArr[i9] = i14 | (bArr[i13] & 255);
            i9++;
        }
    }

    private void decryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int[] iArr = new int[8];
        byteBlockToInts(bArr, iArr, i8, 0);
        for (int i10 = 63; i10 > -1; i10--) {
            int i11 = (iArr[0] - ((((iArr[1] >>> 2) | (iArr[1] << (-2))) ^ ((iArr[1] >>> 13) | (iArr[1] << (-13)))) ^ ((iArr[1] >>> 22) | (iArr[1] << (-22))))) - (((iArr[1] & iArr[2]) ^ (iArr[1] & iArr[3])) ^ (iArr[2] & iArr[3]));
            iArr[0] = iArr[1];
            iArr[1] = iArr[2];
            iArr[2] = iArr[3];
            iArr[3] = iArr[4] - i11;
            iArr[4] = iArr[5];
            iArr[5] = iArr[6];
            iArr[6] = iArr[7];
            iArr[7] = (((i11 - K[i10]) - this.workingKey[i10]) - ((((iArr[4] >>> 6) | (iArr[4] << (-6))) ^ ((iArr[4] >>> 11) | (iArr[4] << (-11)))) ^ ((iArr[4] >>> 25) | (iArr[4] << (-25))))) - (((~iArr[4]) & iArr[6]) ^ (iArr[5] & iArr[4]));
        }
        ints2bytes(iArr, bArr2, i9);
    }

    private void encryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int[] iArr = new int[8];
        byteBlockToInts(bArr, iArr, i8, 0);
        for (int i10 = 0; i10 < 64; i10++) {
            int i11 = ((((iArr[4] >>> 6) | (iArr[4] << (-6))) ^ ((iArr[4] >>> 11) | (iArr[4] << (-11)))) ^ ((iArr[4] >>> 25) | (iArr[4] << (-25)))) + ((iArr[4] & iArr[5]) ^ ((~iArr[4]) & iArr[6])) + iArr[7] + K[i10] + this.workingKey[i10];
            iArr[7] = iArr[6];
            iArr[6] = iArr[5];
            iArr[5] = iArr[4];
            iArr[4] = iArr[3] + i11;
            iArr[3] = iArr[2];
            iArr[2] = iArr[1];
            iArr[1] = iArr[0];
            iArr[0] = i11 + ((((iArr[0] >>> 2) | (iArr[0] << (-2))) ^ ((iArr[0] >>> 13) | (iArr[0] << (-13)))) ^ ((iArr[0] >>> 22) | (iArr[0] << (-22)))) + ((iArr[2] & iArr[3]) ^ ((iArr[0] & iArr[2]) ^ (iArr[0] & iArr[3])));
        }
        ints2bytes(iArr, bArr2, i9);
    }

    private void ints2bytes(int[] iArr, byte[] bArr, int i8) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = i8 + 1;
            bArr[i8] = (byte) (iArr[i9] >>> 24);
            int i11 = i10 + 1;
            bArr[i10] = (byte) (iArr[i9] >>> 16);
            int i12 = i11 + 1;
            bArr[i11] = (byte) (iArr[i9] >>> 8);
            i8 = i12 + 1;
            bArr[i12] = (byte) iArr[i9];
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Shacal2";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 32;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.forEncryption = z7;
            this.workingKey = new int[64];
            setKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("only simple KeyParameter expected.");
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (this.workingKey == null) {
            throw new IllegalStateException("Shacal2 not initialised");
        } else if (i8 + 32 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 32 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.forEncryption) {
            encryptBlock(bArr, i8, bArr2, i9);
            return 32;
        } else {
            decryptBlock(bArr, i8, bArr2, i9);
            return 32;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }

    public void setKey(byte[] bArr) {
        if (bArr.length != 0 && bArr.length <= 64) {
            if (bArr.length >= 16 && bArr.length % 8 == 0) {
                bytes2ints(bArr, this.workingKey, 0, 0);
                for (int i8 = 16; i8 < 64; i8++) {
                    int[] iArr = this.workingKey;
                    int i9 = i8 - 2;
                    int i10 = i8 - 15;
                    iArr[i8] = ((iArr[i9] >>> 10) ^ (((iArr[i9] >>> 17) | (iArr[i9] << (-17))) ^ ((iArr[i9] >>> 19) | (iArr[i9] << (-19))))) + iArr[i8 - 7] + ((iArr[i10] >>> 3) ^ (((iArr[i10] >>> 7) | (iArr[i10] << (-7))) ^ ((iArr[i10] >>> 18) | (iArr[i10] << (-18))))) + iArr[i8 - 16];
                }
                return;
            }
        }
        throw new IllegalArgumentException("Shacal2-key must be 16 - 64 bytes and multiple of 8");
    }
}

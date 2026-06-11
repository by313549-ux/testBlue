package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.MaxBytesExceededException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.SkippingStreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.g;
import v6.i;

/* loaded from: classes.dex */
public class Salsa20Engine implements SkippingStreamCipher {
    public static final int DEFAULT_ROUNDS = 20;
    private static final int STATE_SIZE = 16;
    private static final int[] TAU_SIGMA = g.l(i.e("expand 16-byte kexpand 32-byte k"), 0, 8);
    protected static final byte[] sigma = i.e("expand 32-byte k");
    protected static final byte[] tau = i.e("expand 16-byte k");
    private int cW0;
    private int cW1;
    private int cW2;
    protected int[] engineState;
    private int index;
    private boolean initialised;
    private byte[] keyStream;
    protected int rounds;

    /* renamed from: x  reason: collision with root package name */
    protected int[] f9192x;

    public Salsa20Engine() {
        this(20);
    }

    public Salsa20Engine(int i8) {
        this.index = 0;
        this.engineState = new int[16];
        this.f9192x = new int[16];
        this.keyStream = new byte[64];
        this.initialised = false;
        if (i8 <= 0 || (i8 & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i8;
    }

    private boolean limitExceeded() {
        int i8 = this.cW0 + 1;
        this.cW0 = i8;
        if (i8 == 0) {
            int i9 = this.cW1 + 1;
            this.cW1 = i9;
            if (i9 == 0) {
                int i10 = this.cW2 + 1;
                this.cW2 = i10;
                return (i10 & 32) != 0;
            }
        }
        return false;
    }

    private boolean limitExceeded(int i8) {
        int i9 = this.cW0 + i8;
        this.cW0 = i9;
        if (i9 >= i8 || i9 < 0) {
            return false;
        }
        int i10 = this.cW1 + 1;
        this.cW1 = i10;
        if (i10 != 0) {
            return false;
        }
        int i11 = this.cW2 + 1;
        this.cW2 = i11;
        return (i11 & 32) != 0;
    }

    private void resetLimitCounter() {
        this.cW0 = 0;
        this.cW1 = 0;
        this.cW2 = 0;
    }

    /* INFO: Access modifiers changed from: protected */
    public static int rotl(int i8, int i9) {
        return (i8 >>> (-i9)) | (i8 << i9);
    }

    public static void salsaCore(int i8, int[] iArr, int[] iArr2) {
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        } else if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        } else if (i8 % 2 == 0) {
            int i9 = iArr[0];
            int i10 = iArr[1];
            int i11 = iArr[2];
            int i12 = iArr[3];
            int i13 = iArr[4];
            int i14 = iArr[5];
            int i15 = iArr[6];
            int i16 = 7;
            int i17 = iArr[7];
            int i18 = iArr[8];
            int i19 = 9;
            int i20 = iArr[9];
            int i21 = iArr[10];
            int i22 = iArr[11];
            int i23 = iArr[12];
            int i24 = 13;
            int i25 = iArr[13];
            int i26 = iArr[14];
            int i27 = iArr[15];
            int i28 = i8;
            while (i28 > 0) {
                int rotl = rotl(i9 + i23, i16) ^ i13;
                int rotl2 = i18 ^ rotl(rotl + i9, i19);
                int rotl3 = i23 ^ rotl(rotl2 + rotl, i24);
                int rotl4 = rotl(rotl3 + rotl2, 18) ^ i9;
                int rotl5 = i20 ^ rotl(i14 + i10, i16);
                int rotl6 = i25 ^ rotl(rotl5 + i14, i19);
                int rotl7 = i10 ^ rotl(rotl6 + rotl5, i24);
                int rotl8 = rotl(rotl7 + rotl6, 18) ^ i14;
                int rotl9 = i26 ^ rotl(i21 + i15, 7);
                int rotl10 = i11 ^ rotl(rotl9 + i21, 9);
                int rotl11 = i15 ^ rotl(rotl10 + rotl9, 13);
                int rotl12 = i21 ^ rotl(rotl11 + rotl10, 18);
                int rotl13 = i12 ^ rotl(i27 + i22, 7);
                int rotl14 = i17 ^ rotl(rotl13 + i27, 9);
                int rotl15 = i22 ^ rotl(rotl14 + rotl13, 13);
                int rotl16 = i27 ^ rotl(rotl15 + rotl14, 18);
                i10 = rotl7 ^ rotl(rotl4 + rotl13, 7);
                i11 = rotl10 ^ rotl(i10 + rotl4, 9);
                int rotl17 = rotl13 ^ rotl(i11 + i10, 13);
                i9 = rotl4 ^ rotl(rotl17 + i11, 18);
                i15 = rotl11 ^ rotl(rotl8 + rotl, 7);
                i17 = rotl14 ^ rotl(i15 + rotl8, 9);
                int rotl18 = rotl(i17 + i15, 13) ^ rotl;
                i14 = rotl8 ^ rotl(rotl18 + i17, 18);
                i22 = rotl15 ^ rotl(rotl12 + rotl5, 7);
                int rotl19 = rotl(i22 + rotl12, 9) ^ rotl2;
                i20 = rotl5 ^ rotl(rotl19 + i22, 13);
                i21 = rotl12 ^ rotl(i20 + rotl19, 18);
                i23 = rotl3 ^ rotl(rotl16 + rotl9, 7);
                i25 = rotl6 ^ rotl(i23 + rotl16, 9);
                i26 = rotl9 ^ rotl(i25 + i23, 13);
                i27 = rotl16 ^ rotl(i26 + i25, 18);
                i28 -= 2;
                i12 = rotl17;
                i18 = rotl19;
                i13 = rotl18;
                i24 = 13;
                i19 = 9;
                i16 = 7;
            }
            iArr2[0] = i9 + iArr[0];
            iArr2[1] = i10 + iArr[1];
            iArr2[2] = i11 + iArr[2];
            iArr2[3] = i12 + iArr[3];
            iArr2[4] = i13 + iArr[4];
            iArr2[5] = i14 + iArr[5];
            iArr2[6] = i15 + iArr[6];
            iArr2[7] = i17 + iArr[7];
            iArr2[8] = i18 + iArr[8];
            iArr2[9] = i20 + iArr[9];
            iArr2[10] = i21 + iArr[10];
            iArr2[11] = i22 + iArr[11];
            iArr2[12] = i23 + iArr[12];
            iArr2[13] = i25 + iArr[13];
            iArr2[14] = i26 + iArr[14];
            iArr2[15] = i27 + iArr[15];
        } else {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
    }

    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i8 = iArr[8] + 1;
        iArr[8] = i8;
        if (i8 == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    protected void advanceCounter(long j8) {
        int i8 = (int) (j8 >>> 32);
        int i9 = (int) j8;
        if (i8 > 0) {
            int[] iArr = this.engineState;
            iArr[9] = iArr[9] + i8;
        }
        int[] iArr2 = this.engineState;
        int i10 = iArr2[8];
        iArr2[8] = iArr2[8] + i9;
        if (i10 != 0 && iArr2[8] < i10) {
            iArr2[9] = iArr2[9] + 1;
        }
    }

    protected void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.f9192x);
        g.i(this.f9192x, bArr, 0);
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        if (this.rounds == 20) {
            return "Salsa20";
        }
        return "Salsa20/" + this.rounds;
    }

    protected long getCounter() {
        int[] iArr = this.engineState;
        return (iArr[9] << 32) | (iArr[8] & 4294967295L);
    }

    protected int getNonceSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long getPosition() {
        return (getCounter() * 64) + this.index;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            if (iv == null || iv.length != getNonceSize()) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires exactly " + getNonceSize() + " bytes of IV");
            }
            CipherParameters parameters = parametersWithIV.getParameters();
            if (parameters == null) {
                if (this.initialised) {
                    setKey(null, iv);
                } else {
                    throw new IllegalStateException(getAlgorithmName() + " KeyParameter can not be null for first initialisation");
                }
            } else if (parameters instanceof KeyParameter) {
                setKey(((KeyParameter) parameters).getKey(), iv);
            } else {
                throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            reset();
            this.initialised = true;
            return;
        }
        throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must include an IV");
    }

    /* INFO: Access modifiers changed from: protected */
    public void packTauOrSigma(int i8, int[] iArr, int i9) {
        int i10 = (i8 - 16) / 4;
        int[] iArr2 = TAU_SIGMA;
        iArr[i9] = iArr2[i10];
        iArr[i9 + 1] = iArr2[i10 + 1];
        iArr[i9 + 2] = iArr2[i10 + 2];
        iArr[i9 + 3] = iArr2[i10 + 3];
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (!this.initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i10 + i9 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (!limitExceeded(i9)) {
            for (int i11 = 0; i11 < i9; i11++) {
                byte[] bArr3 = this.keyStream;
                int i12 = this.index;
                bArr2[i11 + i10] = (byte) (bArr3[i12] ^ bArr[i11 + i8]);
                int i13 = (i12 + 1) & 63;
                this.index = i13;
                if (i13 == 0) {
                    advanceCounter();
                    generateKeyStream(this.keyStream);
                }
            }
            return i9;
        } else {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        this.index = 0;
        resetLimitCounter();
        resetCounter();
        generateKeyStream(this.keyStream);
    }

    protected void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    protected void retreatCounter() {
        int[] iArr = this.engineState;
        if (iArr[8] == 0 && iArr[9] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i8 = iArr[8] - 1;
        iArr[8] = i8;
        if (i8 == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    protected void retreatCounter(long j8) {
        int i8 = (int) (j8 >>> 32);
        int i9 = (int) j8;
        if (i8 != 0) {
            int[] iArr = this.engineState;
            if ((iArr[9] & 4294967295L) >= (i8 & 4294967295L)) {
                iArr[9] = iArr[9] - i8;
            } else {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        int[] iArr2 = this.engineState;
        if ((iArr2[8] & 4294967295L) >= (4294967295L & i9)) {
            iArr2[8] = iArr2[8] - i9;
        } else if (iArr2[9] != 0) {
            iArr2[9] = iArr2[9] - 1;
            iArr2[8] = iArr2[8] - i9;
        } else {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b8) {
        if (!limitExceeded()) {
            byte[] bArr = this.keyStream;
            int i8 = this.index;
            byte b9 = (byte) (b8 ^ bArr[i8]);
            int i9 = (i8 + 1) & 63;
            this.index = i9;
            if (i9 == 0) {
                advanceCounter();
                generateKeyStream(this.keyStream);
            }
            return b9;
        }
        throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long seekTo(long j8) {
        reset();
        return skip(j8);
    }

    /* INFO: Access modifiers changed from: protected */
    public void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length == 16 || bArr.length == 32) {
                int length = (bArr.length - 16) / 4;
                int[] iArr = this.engineState;
                int[] iArr2 = TAU_SIGMA;
                iArr[0] = iArr2[length];
                iArr[5] = iArr2[length + 1];
                iArr[10] = iArr2[length + 2];
                iArr[15] = iArr2[length + 3];
                g.k(bArr, 0, iArr, 1, 4);
                g.k(bArr, bArr.length - 16, this.engineState, 11, 4);
            } else {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
        }
        g.k(bArr2, 0, this.engineState, 6, 2);
    }

    @Override // org.spongycastle.crypto.SkippingCipher
    public long skip(long j8) {
        long j9;
        if (j8 >= 0) {
            if (j8 >= 64) {
                long j10 = j8 / 64;
                advanceCounter(j10);
                j9 = j8 - (j10 * 64);
            } else {
                j9 = j8;
            }
            int i8 = this.index;
            int i9 = (((int) j9) + i8) & 63;
            this.index = i9;
            if (i9 < i8) {
                advanceCounter();
            }
        } else {
            long j11 = -j8;
            if (j11 >= 64) {
                long j12 = j11 / 64;
                retreatCounter(j12);
                j11 -= j12 * 64;
            }
            for (long j13 = 0; j13 < j11; j13++) {
                if (this.index == 0) {
                    retreatCounter();
                }
                this.index = (this.index - 1) & 63;
            }
        }
        generateKeyStream(this.keyStream);
        return j8;
    }
}

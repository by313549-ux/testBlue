package org.spongycastle.crypto.engines;

import v6.g;

/* loaded from: classes.dex */
public class ChaChaEngine extends Salsa20Engine {
    public ChaChaEngine() {
    }

    public ChaChaEngine(int i8) {
        super(i8);
    }

    public static void chachaCore(int i8, int[] iArr, int[] iArr2) {
        int i9 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        } else if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        } else if (i8 % 2 == 0) {
            char c8 = 0;
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            int i14 = iArr[4];
            int i15 = iArr[5];
            int i16 = iArr[6];
            int i17 = 7;
            int i18 = iArr[7];
            int i19 = 8;
            int i20 = iArr[8];
            int i21 = iArr[9];
            int i22 = iArr[10];
            int i23 = iArr[11];
            int i24 = 12;
            int i25 = iArr[12];
            int i26 = iArr[13];
            int i27 = iArr[14];
            int i28 = iArr[15];
            int i29 = i8;
            while (i29 > 0) {
                int i30 = i10 + i14;
                int rotl = Salsa20Engine.rotl(i25 ^ i30, i9);
                int i31 = i20 + rotl;
                int rotl2 = Salsa20Engine.rotl(i14 ^ i31, i24);
                int i32 = i30 + rotl2;
                int rotl3 = Salsa20Engine.rotl(rotl ^ i32, i19);
                int i33 = i31 + rotl3;
                int rotl4 = Salsa20Engine.rotl(rotl2 ^ i33, i17);
                int i34 = i11 + i15;
                int rotl5 = Salsa20Engine.rotl(i26 ^ i34, i9);
                int i35 = i21 + rotl5;
                int rotl6 = Salsa20Engine.rotl(i15 ^ i35, i24);
                int i36 = i34 + rotl6;
                int rotl7 = Salsa20Engine.rotl(rotl5 ^ i36, i19);
                int i37 = i35 + rotl7;
                int rotl8 = Salsa20Engine.rotl(rotl6 ^ i37, i17);
                int i38 = i12 + i16;
                int rotl9 = Salsa20Engine.rotl(i27 ^ i38, i9);
                int i39 = i22 + rotl9;
                int rotl10 = Salsa20Engine.rotl(i16 ^ i39, i24);
                int i40 = i38 + rotl10;
                int rotl11 = Salsa20Engine.rotl(rotl9 ^ i40, i19);
                int i41 = i39 + rotl11;
                int rotl12 = Salsa20Engine.rotl(rotl10 ^ i41, i17);
                int i42 = i13 + i18;
                int rotl13 = Salsa20Engine.rotl(i28 ^ i42, 16);
                int i43 = i23 + rotl13;
                int rotl14 = Salsa20Engine.rotl(i18 ^ i43, i24);
                int i44 = i42 + rotl14;
                int rotl15 = Salsa20Engine.rotl(rotl13 ^ i44, 8);
                int i45 = i43 + rotl15;
                int rotl16 = Salsa20Engine.rotl(rotl14 ^ i45, 7);
                int i46 = i32 + rotl8;
                int rotl17 = Salsa20Engine.rotl(rotl15 ^ i46, 16);
                int i47 = i41 + rotl17;
                int rotl18 = Salsa20Engine.rotl(rotl8 ^ i47, 12);
                i10 = i46 + rotl18;
                i28 = Salsa20Engine.rotl(rotl17 ^ i10, 8);
                i22 = i47 + i28;
                i15 = Salsa20Engine.rotl(rotl18 ^ i22, 7);
                int i48 = i36 + rotl12;
                int rotl19 = Salsa20Engine.rotl(rotl3 ^ i48, 16);
                int i49 = i45 + rotl19;
                int rotl20 = Salsa20Engine.rotl(rotl12 ^ i49, 12);
                i11 = i48 + rotl20;
                i25 = Salsa20Engine.rotl(rotl19 ^ i11, 8);
                i23 = i49 + i25;
                i16 = Salsa20Engine.rotl(rotl20 ^ i23, 7);
                int i50 = i40 + rotl16;
                int rotl21 = Salsa20Engine.rotl(rotl7 ^ i50, 16);
                int i51 = i33 + rotl21;
                int rotl22 = Salsa20Engine.rotl(rotl16 ^ i51, 12);
                i12 = i50 + rotl22;
                i26 = Salsa20Engine.rotl(rotl21 ^ i12, 8);
                i20 = i51 + i26;
                i18 = Salsa20Engine.rotl(rotl22 ^ i20, 7);
                int i52 = i44 + rotl4;
                i9 = 16;
                int rotl23 = Salsa20Engine.rotl(rotl11 ^ i52, 16);
                int i53 = i37 + rotl23;
                int rotl24 = Salsa20Engine.rotl(rotl4 ^ i53, 12);
                i13 = i52 + rotl24;
                i27 = Salsa20Engine.rotl(rotl23 ^ i13, 8);
                i21 = i53 + i27;
                i14 = Salsa20Engine.rotl(rotl24 ^ i21, 7);
                i29 -= 2;
                c8 = 0;
                i24 = 12;
                i19 = 8;
                i17 = 7;
            }
            iArr2[c8] = i10 + iArr[c8];
            iArr2[1] = i11 + iArr[1];
            iArr2[2] = i12 + iArr[2];
            iArr2[3] = i13 + iArr[3];
            iArr2[4] = i14 + iArr[4];
            iArr2[5] = i15 + iArr[5];
            iArr2[6] = i16 + iArr[6];
            iArr2[7] = i18 + iArr[7];
            iArr2[8] = i20 + iArr[8];
            iArr2[9] = i21 + iArr[9];
            iArr2[10] = i22 + iArr[10];
            iArr2[11] = i23 + iArr[11];
            iArr2[12] = i25 + iArr[12];
            iArr2[13] = i26 + iArr[13];
            iArr2[14] = i27 + iArr[14];
            iArr2[15] = i28 + iArr[15];
        } else {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i8 = iArr[12] + 1;
        iArr[12] = i8;
        if (i8 == 0) {
            iArr[13] = iArr[13] + 1;
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter(long j8) {
        int i8 = (int) (j8 >>> 32);
        int i9 = (int) j8;
        if (i8 > 0) {
            int[] iArr = this.engineState;
            iArr[13] = iArr[13] + i8;
        }
        int[] iArr2 = this.engineState;
        int i10 = iArr2[12];
        iArr2[12] = iArr2[12] + i9;
        if (i10 != 0 && iArr2[12] < i10) {
            iArr2[13] = iArr2[13] + 1;
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void generateKeyStream(byte[] bArr) {
        chachaCore(this.rounds, this.engineState, this.f9192x);
        g.i(this.f9192x, bArr, 0);
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine, org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "ChaCha" + this.rounds;
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected long getCounter() {
        int[] iArr = this.engineState;
        return (iArr[13] << 32) | (iArr[12] & 4294967295L);
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void resetCounter() {
        int[] iArr = this.engineState;
        iArr[13] = 0;
        iArr[12] = 0;
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter() {
        int[] iArr = this.engineState;
        if (iArr[12] == 0 && iArr[13] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i8 = iArr[12] - 1;
        iArr[12] = i8;
        if (i8 == -1) {
            iArr[13] = iArr[13] - 1;
        }
    }

    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter(long j8) {
        int i8 = (int) (j8 >>> 32);
        int i9 = (int) j8;
        if (i8 != 0) {
            int[] iArr = this.engineState;
            if ((iArr[13] & 4294967295L) >= (i8 & 4294967295L)) {
                iArr[13] = iArr[13] - i8;
            } else {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        int[] iArr2 = this.engineState;
        if ((iArr2[12] & 4294967295L) >= (4294967295L & i9)) {
            iArr2[12] = iArr2[12] - i9;
        } else if (iArr2[13] != 0) {
            iArr2[13] = iArr2[13] - 1;
            iArr2[12] = iArr2[12] - i9;
        } else {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.crypto.engines.Salsa20Engine
    public void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length == 16 || bArr.length == 32) {
                packTauOrSigma(bArr.length, this.engineState, 0);
                g.k(bArr, 0, this.engineState, 4, 4);
                g.k(bArr, bArr.length - 16, this.engineState, 8, 4);
            } else {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
        }
        g.k(bArr2, 0, this.engineState, 14, 2);
    }
}

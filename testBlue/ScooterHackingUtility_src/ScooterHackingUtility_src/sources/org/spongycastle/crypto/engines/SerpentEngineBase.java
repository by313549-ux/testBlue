package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* loaded from: classes.dex */
public abstract class SerpentEngineBase implements BlockCipher {
    protected static final int BLOCK_SIZE = 16;
    static final int PHI = -1640531527;
    static final int ROUNDS = 32;
    protected int X0;
    protected int X1;
    protected int X2;
    protected int X3;
    protected boolean encrypting;
    protected int[] wKey;

    /* INFO: Access modifiers changed from: protected */
    public static int rotateLeft(int i8, int i9) {
        return (i8 >>> (-i9)) | (i8 << i9);
    }

    protected static int rotateRight(int i8, int i9) {
        return (i8 << (-i9)) | (i8 >>> i9);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void LT() {
        int rotateLeft = rotateLeft(this.X0, 13);
        int rotateLeft2 = rotateLeft(this.X2, 3);
        this.X1 = rotateLeft((this.X1 ^ rotateLeft) ^ rotateLeft2, 1);
        int rotateLeft3 = rotateLeft((this.X3 ^ rotateLeft2) ^ (rotateLeft << 3), 7);
        this.X3 = rotateLeft3;
        this.X0 = rotateLeft((rotateLeft ^ this.X1) ^ rotateLeft3, 5);
        this.X2 = rotateLeft((this.X3 ^ rotateLeft2) ^ (this.X1 << 7), 22);
    }

    protected abstract void decryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9);

    protected abstract void encryptBlock(byte[] bArr, int i8, byte[] bArr2, int i9);

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Serpent";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib0(int i8, int i9, int i10, int i11) {
        int i12 = ~i8;
        int i13 = i9 ^ i8;
        int i14 = (i12 | i13) ^ i11;
        int i15 = i10 ^ i14;
        int i16 = i13 ^ i15;
        this.X2 = i16;
        int i17 = (i13 & i11) ^ i12;
        int i18 = (i16 & i17) ^ i14;
        this.X1 = i18;
        int i19 = (i8 & i14) ^ (i18 | i15);
        this.X3 = i19;
        this.X0 = i19 ^ (i17 ^ i15);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib1(int i8, int i9, int i10, int i11) {
        int i12 = i11 ^ i9;
        int i13 = i8 ^ (i9 & i12);
        int i14 = i12 ^ i13;
        int i15 = i10 ^ i14;
        this.X3 = i15;
        int i16 = i9 ^ (i12 & i13);
        int i17 = i13 ^ (i15 | i16);
        this.X1 = i17;
        int i18 = ~i17;
        int i19 = i16 ^ i15;
        this.X0 = i18 ^ i19;
        this.X2 = (i18 | i19) ^ i14;
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib2(int i8, int i9, int i10, int i11) {
        int i12 = i9 ^ i11;
        int i13 = ~i12;
        int i14 = i8 ^ i10;
        int i15 = i10 ^ i12;
        int i16 = (i9 & i15) ^ i14;
        this.X0 = i16;
        int i17 = (((i8 | i13) ^ i11) | i14) ^ i12;
        this.X3 = i17;
        int i18 = ~i15;
        int i19 = i17 | i16;
        this.X1 = i18 ^ i19;
        this.X2 = (i19 ^ i14) ^ (i11 & i18);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib3(int i8, int i9, int i10, int i11) {
        int i12 = i8 | i9;
        int i13 = i9 ^ i10;
        int i14 = i8 ^ (i9 & i13);
        int i15 = i10 ^ i14;
        int i16 = i11 | i14;
        int i17 = i13 ^ i16;
        this.X0 = i17;
        int i18 = (i16 | i13) ^ i11;
        this.X2 = i15 ^ i18;
        int i19 = i12 ^ i18;
        int i20 = i14 ^ (i17 & i19);
        this.X3 = i20;
        this.X1 = i20 ^ (i19 ^ i17);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib4(int i8, int i9, int i10, int i11) {
        int i12 = i9 ^ ((i10 | i11) & i8);
        int i13 = i10 ^ (i8 & i12);
        int i14 = i11 ^ i13;
        this.X1 = i14;
        int i15 = ~i8;
        int i16 = (i13 & i14) ^ i12;
        this.X3 = i16;
        int i17 = i11 ^ (i14 | i15);
        this.X0 = i16 ^ i17;
        this.X2 = (i15 ^ i14) ^ (i12 & i17);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib5(int i8, int i9, int i10, int i11) {
        int i12 = ~i10;
        int i13 = (i9 & i12) ^ i11;
        int i14 = i8 & i13;
        int i15 = (i9 ^ i12) ^ i14;
        this.X3 = i15;
        int i16 = i15 | i9;
        this.X1 = i13 ^ (i8 & i16);
        int i17 = i11 | i8;
        this.X0 = (i12 ^ i16) ^ i17;
        this.X2 = ((i8 ^ i10) | i14) ^ (i9 & i17);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib6(int i8, int i9, int i10, int i11) {
        int i12 = ~i8;
        int i13 = i8 ^ i9;
        int i14 = i10 ^ i13;
        int i15 = (i10 | i12) ^ i11;
        this.X1 = i14 ^ i15;
        int i16 = i13 ^ (i14 & i15);
        int i17 = i15 ^ (i9 | i16);
        this.X3 = i17;
        int i18 = i9 | i17;
        this.X0 = i16 ^ i18;
        this.X2 = (i11 & i12) ^ (i18 ^ i14);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void ib7(int i8, int i9, int i10, int i11) {
        int i12 = (i8 & i9) | i10;
        int i13 = (i8 | i9) & i11;
        int i14 = i12 ^ i13;
        this.X3 = i14;
        int i15 = i9 ^ i13;
        int i16 = ((i14 ^ (~i11)) | i15) ^ i8;
        this.X1 = i16;
        int i17 = (i15 ^ i10) ^ (i11 | i16);
        this.X0 = i17;
        this.X2 = ((i8 & i14) ^ i17) ^ (i12 ^ i16);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.encrypting = z7;
            this.wKey = makeWorkingKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to " + getAlgorithmName() + " init - " + cipherParameters.getClass().getName());
    }

    /* INFO: Access modifiers changed from: protected */
    public final void inverseLT() {
        int rotateRight = (rotateRight(this.X2, 22) ^ this.X3) ^ (this.X1 << 7);
        int rotateRight2 = rotateRight(this.X0, 5) ^ this.X1;
        int i8 = this.X3;
        int i9 = rotateRight2 ^ i8;
        int rotateRight3 = rotateRight(i8, 7);
        int rotateRight4 = rotateRight(this.X1, 1);
        this.X3 = (rotateRight3 ^ rotateRight) ^ (i9 << 3);
        this.X1 = (rotateRight4 ^ i9) ^ rotateRight;
        this.X2 = rotateRight(rotateRight, 3);
        this.X0 = rotateRight(i9, 13);
    }

    protected abstract int[] makeWorkingKey(byte[] bArr);

    @Override // org.spongycastle.crypto.BlockCipher
    public final int processBlock(byte[] bArr, int i8, byte[] bArr2, int i9) {
        if (this.wKey == null) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i9 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.encrypting) {
            encryptBlock(bArr, i8, bArr2, i9);
            return 16;
        } else {
            decryptBlock(bArr, i8, bArr2, i9);
            return 16;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb0(int i8, int i9, int i10, int i11) {
        int i12 = i8 ^ i11;
        int i13 = i10 ^ i12;
        int i14 = i9 ^ i13;
        int i15 = (i11 & i8) ^ i14;
        this.X3 = i15;
        int i16 = i8 ^ (i9 & i12);
        this.X2 = (i10 | i16) ^ i14;
        int i17 = (i13 ^ i16) & i15;
        this.X1 = (~i13) ^ i17;
        this.X0 = (~i16) ^ i17;
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb1(int i8, int i9, int i10, int i11) {
        int i12 = (~i8) ^ i9;
        int i13 = (i8 | i12) ^ i10;
        int i14 = i11 ^ i13;
        this.X2 = i14;
        int i15 = i9 ^ (i11 | i12);
        int i16 = i14 ^ i12;
        int i17 = (i13 & i15) ^ i16;
        this.X3 = i17;
        int i18 = i15 ^ i13;
        this.X1 = i17 ^ i18;
        this.X0 = i13 ^ (i18 & i16);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb2(int i8, int i9, int i10, int i11) {
        int i12 = ~i8;
        int i13 = i9 ^ i11;
        int i14 = (i10 & i12) ^ i13;
        this.X0 = i14;
        int i15 = i10 ^ i12;
        int i16 = i9 & (i10 ^ i14);
        int i17 = i15 ^ i16;
        this.X3 = i17;
        int i18 = i8 ^ ((i16 | i11) & (i14 | i15));
        this.X2 = i18;
        this.X1 = (i18 ^ (i11 | i12)) ^ (i13 ^ i17);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb3(int i8, int i9, int i10, int i11) {
        int i12 = i8 ^ i9;
        int i13 = i8 & i10;
        int i14 = i8 | i11;
        int i15 = i10 ^ i11;
        int i16 = i13 | (i12 & i14);
        int i17 = i15 ^ i16;
        this.X2 = i17;
        int i18 = (i14 ^ i9) ^ i16;
        int i19 = i12 ^ (i15 & i18);
        this.X0 = i19;
        int i20 = i19 & i17;
        this.X1 = i18 ^ i20;
        this.X3 = (i9 | i11) ^ (i15 ^ i20);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb4(int i8, int i9, int i10, int i11) {
        int i12 = i8 ^ i11;
        int i13 = i10 ^ (i11 & i12);
        int i14 = i9 | i13;
        this.X3 = i12 ^ i14;
        int i15 = ~i9;
        int i16 = (i12 | i15) ^ i13;
        this.X0 = i16;
        int i17 = i15 ^ i12;
        int i18 = (i14 & i17) ^ (i16 & i8);
        this.X2 = i18;
        this.X1 = (i8 ^ i13) ^ (i17 & i18);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb5(int i8, int i9, int i10, int i11) {
        int i12 = ~i8;
        int i13 = i8 ^ i9;
        int i14 = i8 ^ i11;
        int i15 = (i10 ^ i12) ^ (i13 | i14);
        this.X0 = i15;
        int i16 = i11 & i15;
        int i17 = (i13 ^ i15) ^ i16;
        this.X1 = i17;
        int i18 = i14 ^ (i15 | i12);
        this.X2 = (i13 | i16) ^ i18;
        this.X3 = (i18 & i17) ^ (i9 ^ i16);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb6(int i8, int i9, int i10, int i11) {
        int i12 = ~i8;
        int i13 = i8 ^ i11;
        int i14 = i9 ^ i13;
        int i15 = i10 ^ (i12 | i13);
        int i16 = i9 ^ i15;
        this.X1 = i16;
        int i17 = (i13 | i16) ^ i11;
        int i18 = (i15 & i17) ^ i14;
        this.X2 = i18;
        int i19 = i17 ^ i15;
        this.X0 = i18 ^ i19;
        this.X3 = (i19 & i14) ^ (~i15);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void sb7(int i8, int i9, int i10, int i11) {
        int i12 = i9 ^ i10;
        int i13 = (i10 & i12) ^ i11;
        int i14 = i8 ^ i13;
        int i15 = i9 ^ ((i11 | i12) & i14);
        this.X1 = i15;
        int i16 = (i8 & i14) ^ i12;
        this.X3 = i16;
        int i17 = (i15 | i13) ^ i14;
        int i18 = i13 ^ (i16 & i17);
        this.X2 = i18;
        this.X0 = (i16 & i18) ^ (~i17);
    }
}

package org.spongycastle.crypto.modes;

import h5.a;
import h5.b;
import h5.c;
import h5.d;
import h5.e;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.AEADParameters;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.g;

/* loaded from: classes.dex */
public class GCMBlockCipher implements AEADBlockCipher {
    private static final int BLOCK_SIZE = 16;
    private byte[] H;
    private byte[] J0;
    private byte[] S;
    private byte[] S_at;
    private byte[] S_atPre;
    private byte[] atBlock;
    private int atBlockPos;
    private long atLength;
    private long atLengthPre;
    private int blocksRemaining;
    private byte[] bufBlock;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] counter;
    private a exp;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private boolean initialised;
    private byte[] lastKey;
    private byte[] macBlock;
    private int macSize;
    private b multiplier;
    private byte[] nonce;
    private long totalLength;

    public GCMBlockCipher(BlockCipher blockCipher) {
        this(blockCipher, null);
    }

    public GCMBlockCipher(BlockCipher blockCipher, b bVar) {
        if (blockCipher.getBlockSize() == 16) {
            bVar = bVar == null ? new e() : bVar;
            this.cipher = blockCipher;
            this.multiplier = bVar;
            return;
        }
        throw new IllegalArgumentException("cipher required with a block size of 16.");
    }

    private void checkStatus() {
        if (this.initialised) {
            return;
        }
        if (this.forEncryption) {
            throw new IllegalStateException("GCM cipher cannot be reused for encryption");
        }
        throw new IllegalStateException("GCM cipher needs to be initialised");
    }

    private void gCTRBlock(byte[] bArr, byte[] bArr2, int i8) {
        byte[] nextCounterBlock = getNextCounterBlock();
        c.l(nextCounterBlock, bArr);
        System.arraycopy(nextCounterBlock, 0, bArr2, i8, 16);
        byte[] bArr3 = this.S;
        if (this.forEncryption) {
            bArr = nextCounterBlock;
        }
        gHASHBlock(bArr3, bArr);
        this.totalLength += 16;
    }

    private void gCTRPartial(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        byte[] nextCounterBlock = getNextCounterBlock();
        c.m(nextCounterBlock, bArr, i8, i9);
        System.arraycopy(nextCounterBlock, 0, bArr2, i10, i9);
        byte[] bArr3 = this.S;
        if (this.forEncryption) {
            bArr = nextCounterBlock;
        }
        gHASHPartial(bArr3, bArr, 0, i9);
        this.totalLength += i9;
    }

    private void gHASH(byte[] bArr, byte[] bArr2, int i8) {
        for (int i9 = 0; i9 < i8; i9 += 16) {
            gHASHPartial(bArr, bArr2, i9, Math.min(i8 - i9, 16));
        }
    }

    private void gHASHBlock(byte[] bArr, byte[] bArr2) {
        c.l(bArr, bArr2);
        this.multiplier.b(bArr);
    }

    private void gHASHPartial(byte[] bArr, byte[] bArr2, int i8, int i9) {
        c.m(bArr, bArr2, i8, i9);
        this.multiplier.b(bArr);
    }

    private byte[] getNextCounterBlock() {
        int i8 = this.blocksRemaining;
        if (i8 != 0) {
            this.blocksRemaining = i8 - 1;
            byte[] bArr = this.counter;
            int i9 = (bArr[15] & 255) + 1;
            bArr[15] = (byte) i9;
            int i10 = (i9 >>> 8) + (bArr[14] & 255);
            bArr[14] = (byte) i10;
            int i11 = (i10 >>> 8) + (bArr[13] & 255);
            bArr[13] = (byte) i11;
            bArr[12] = (byte) ((i11 >>> 8) + (bArr[12] & 255));
            byte[] bArr2 = new byte[16];
            this.cipher.processBlock(bArr, 0, bArr2, 0);
            return bArr2;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }

    private void initCipher() {
        if (this.atLength > 0) {
            System.arraycopy(this.S_at, 0, this.S_atPre, 0, 16);
            this.atLengthPre = this.atLength;
        }
        int i8 = this.atBlockPos;
        if (i8 > 0) {
            gHASHPartial(this.S_atPre, this.atBlock, 0, i8);
            this.atLengthPre += this.atBlockPos;
        }
        if (this.atLengthPre > 0) {
            System.arraycopy(this.S_atPre, 0, this.S, 0, 16);
        }
    }

    private void outputBlock(byte[] bArr, int i8) {
        if (bArr.length >= i8 + 16) {
            if (this.totalLength == 0) {
                initCipher();
            }
            gCTRBlock(this.bufBlock, bArr, i8);
            if (this.forEncryption) {
                this.bufOff = 0;
                return;
            }
            byte[] bArr2 = this.bufBlock;
            System.arraycopy(bArr2, 16, bArr2, 0, this.macSize);
            this.bufOff = this.macSize;
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    private void reset(boolean z7) {
        this.cipher.reset();
        this.S = new byte[16];
        this.S_at = new byte[16];
        this.S_atPre = new byte[16];
        this.atBlock = new byte[16];
        this.atBlockPos = 0;
        this.atLength = 0L;
        this.atLengthPre = 0L;
        this.counter = v6.a.e(this.J0);
        this.blocksRemaining = -2;
        this.bufOff = 0;
        this.totalLength = 0L;
        byte[] bArr = this.bufBlock;
        if (bArr != null) {
            v6.a.s(bArr, (byte) 0);
        }
        if (z7) {
            this.macBlock = null;
        }
        if (this.forEncryption) {
            this.initialised = false;
            return;
        }
        byte[] bArr2 = this.initialAssociatedText;
        if (bArr2 != null) {
            processAADBytes(bArr2, 0, bArr2.length);
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int doFinal(byte[] bArr, int i8) {
        checkStatus();
        if (this.totalLength == 0) {
            initCipher();
        }
        int i9 = this.bufOff;
        if (!this.forEncryption) {
            int i10 = this.macSize;
            if (i9 >= i10) {
                i9 -= i10;
                if (bArr.length < i8 + i9) {
                    throw new OutputLengthException("Output buffer too short");
                }
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        } else if (bArr.length < i8 + i9 + this.macSize) {
            throw new OutputLengthException("Output buffer too short");
        }
        if (i9 > 0) {
            gCTRPartial(this.bufBlock, 0, i9, bArr, i8);
        }
        long j8 = this.atLength;
        int i11 = this.atBlockPos;
        long j9 = j8 + i11;
        this.atLength = j9;
        if (j9 > this.atLengthPre) {
            if (i11 > 0) {
                gHASHPartial(this.S_at, this.atBlock, 0, i11);
            }
            if (this.atLengthPre > 0) {
                c.l(this.S_at, this.S_atPre);
            }
            long j10 = ((this.totalLength * 8) + 127) >>> 7;
            byte[] bArr2 = new byte[16];
            if (this.exp == null) {
                d dVar = new d();
                this.exp = dVar;
                dVar.a(this.H);
            }
            this.exp.b(j10, bArr2);
            c.e(this.S_at, bArr2);
            c.l(this.S, this.S_at);
        }
        byte[] bArr3 = new byte[16];
        g.p(this.atLength * 8, bArr3, 0);
        g.p(this.totalLength * 8, bArr3, 8);
        gHASHBlock(this.S, bArr3);
        byte[] bArr4 = new byte[16];
        this.cipher.processBlock(this.J0, 0, bArr4, 0);
        c.l(bArr4, this.S);
        int i12 = this.macSize;
        byte[] bArr5 = new byte[i12];
        this.macBlock = bArr5;
        System.arraycopy(bArr4, 0, bArr5, 0, i12);
        if (this.forEncryption) {
            System.arraycopy(this.macBlock, 0, bArr, i8 + this.bufOff, this.macSize);
            i9 += this.macSize;
        } else {
            int i13 = this.macSize;
            byte[] bArr6 = new byte[i13];
            System.arraycopy(this.bufBlock, i9, bArr6, 0, i13);
            if (!v6.a.p(this.macBlock, bArr6)) {
                throw new InvalidCipherTextException("mac check in GCM failed");
            }
        }
        reset(false);
        return i9;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/GCM";
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public byte[] getMac() {
        byte[] bArr = this.macBlock;
        return bArr == null ? new byte[this.macSize] : v6.a.e(bArr);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getOutputSize(int i8) {
        int i9 = i8 + this.bufOff;
        if (this.forEncryption) {
            return i9 + this.macSize;
        }
        int i10 = this.macSize;
        if (i9 < i10) {
            return 0;
        }
        return i9 - i10;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int getUpdateOutputSize(int i8) {
        int i9 = i8 + this.bufOff;
        if (!this.forEncryption) {
            int i10 = this.macSize;
            if (i9 < i10) {
                return 0;
            }
            i9 -= i10;
        }
        return i9 - (i9 % 16);
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        KeyParameter keyParameter;
        byte[] bArr;
        byte[] bArr2;
        this.forEncryption = z7;
        this.macBlock = null;
        this.initialised = true;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            bArr = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            int macSize = aEADParameters.getMacSize();
            if (macSize < 32 || macSize > 128 || macSize % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + macSize);
            }
            this.macSize = macSize / 8;
            keyParameter = aEADParameters.getKey();
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            bArr = parametersWithIV.getIV();
            this.initialAssociatedText = null;
            this.macSize = 16;
            keyParameter = (KeyParameter) parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to GCM");
        }
        this.bufBlock = new byte[z7 ? 16 : this.macSize + 16];
        if (bArr == null || bArr.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        if (z7 && (bArr2 = this.nonce) != null && v6.a.a(bArr2, bArr)) {
            if (keyParameter != null) {
                byte[] bArr3 = this.lastKey;
                if (bArr3 != null && v6.a.a(bArr3, keyParameter.getKey())) {
                    throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
                }
            } else {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
        }
        this.nonce = bArr;
        if (keyParameter != null) {
            this.lastKey = keyParameter.getKey();
        }
        if (keyParameter != null) {
            this.cipher.init(true, keyParameter);
            byte[] bArr4 = new byte[16];
            this.H = bArr4;
            this.cipher.processBlock(bArr4, 0, bArr4, 0);
            this.multiplier.a(this.H);
            this.exp = null;
        } else if (this.H == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        byte[] bArr5 = new byte[16];
        this.J0 = bArr5;
        byte[] bArr6 = this.nonce;
        if (bArr6.length == 12) {
            System.arraycopy(bArr6, 0, bArr5, 0, bArr6.length);
            this.J0[15] = 1;
        } else {
            gHASH(bArr5, bArr6, bArr6.length);
            byte[] bArr7 = new byte[16];
            g.p(this.nonce.length * 8, bArr7, 8);
            gHASHBlock(this.J0, bArr7);
        }
        this.S = new byte[16];
        this.S_at = new byte[16];
        this.S_atPre = new byte[16];
        this.atBlock = new byte[16];
        this.atBlockPos = 0;
        this.atLength = 0L;
        this.atLengthPre = 0L;
        this.counter = v6.a.e(this.J0);
        this.blocksRemaining = -2;
        this.bufOff = 0;
        this.totalLength = 0L;
        byte[] bArr8 = this.initialAssociatedText;
        if (bArr8 != null) {
            processAADBytes(bArr8, 0, bArr8.length);
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void processAADByte(byte b8) {
        checkStatus();
        byte[] bArr = this.atBlock;
        int i8 = this.atBlockPos;
        bArr[i8] = b8;
        int i9 = i8 + 1;
        this.atBlockPos = i9;
        if (i9 == 16) {
            gHASHBlock(this.S_at, bArr);
            this.atBlockPos = 0;
            this.atLength += 16;
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void processAADBytes(byte[] bArr, int i8, int i9) {
        checkStatus();
        for (int i10 = 0; i10 < i9; i10++) {
            byte[] bArr2 = this.atBlock;
            int i11 = this.atBlockPos;
            bArr2[i11] = bArr[i8 + i10];
            int i12 = i11 + 1;
            this.atBlockPos = i12;
            if (i12 == 16) {
                gHASHBlock(this.S_at, bArr2);
                this.atBlockPos = 0;
                this.atLength += 16;
            }
        }
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int processByte(byte b8, byte[] bArr, int i8) {
        checkStatus();
        byte[] bArr2 = this.bufBlock;
        int i9 = this.bufOff;
        bArr2[i9] = b8;
        int i10 = i9 + 1;
        this.bufOff = i10;
        if (i10 != bArr2.length) {
            return 0;
        }
        outputBlock(bArr, i8);
        return 16;
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        checkStatus();
        if (bArr.length >= i8 + i9) {
            int i11 = 0;
            for (int i12 = 0; i12 < i9; i12++) {
                byte[] bArr3 = this.bufBlock;
                int i13 = this.bufOff;
                bArr3[i13] = bArr[i8 + i12];
                int i14 = i13 + 1;
                this.bufOff = i14;
                if (i14 == bArr3.length) {
                    outputBlock(bArr2, i10 + i11);
                    i11 += 16;
                }
            }
            return i11;
        }
        throw new DataLengthException("Input buffer too short");
    }

    @Override // org.spongycastle.crypto.modes.AEADBlockCipher
    public void reset() {
        reset(true);
    }
}

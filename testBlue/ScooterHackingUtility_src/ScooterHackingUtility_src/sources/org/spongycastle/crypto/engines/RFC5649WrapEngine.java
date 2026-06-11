package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.Wrapper;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.crypto.params.ParametersWithRandom;
import v6.a;
import v6.g;

/* loaded from: classes.dex */
public class RFC5649WrapEngine implements Wrapper {
    private BlockCipher engine;
    private byte[] extractedAIV = null;
    private boolean forWrapping;
    private byte[] highOrderIV;
    private KeyParameter param;
    private byte[] preIV;

    public RFC5649WrapEngine(BlockCipher blockCipher) {
        byte[] bArr = {-90, 89, 89, -90};
        this.highOrderIV = bArr;
        this.preIV = bArr;
        this.engine = blockCipher;
    }

    private byte[] padPlaintext(byte[] bArr) {
        int length = bArr.length;
        int i8 = (8 - (length % 8)) % 8;
        byte[] bArr2 = new byte[length + i8];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        if (i8 != 0) {
            System.arraycopy(new byte[i8], 0, bArr2, length, i8);
        }
        return bArr2;
    }

    private byte[] rfc3394UnwrapNoIvCheck(byte[] bArr, int i8, int i9) {
        int i10 = i9 - 8;
        byte[] bArr2 = new byte[i10];
        byte[] bArr3 = new byte[8];
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, i8, bArr3, 0, 8);
        System.arraycopy(bArr, i8 + 8, bArr2, 0, i10);
        this.engine.init(false, this.param);
        int i11 = (i9 / 8) - 1;
        for (int i12 = 5; i12 >= 0; i12--) {
            for (int i13 = i11; i13 >= 1; i13--) {
                System.arraycopy(bArr3, 0, bArr4, 0, 8);
                int i14 = (i13 - 1) * 8;
                System.arraycopy(bArr2, i14, bArr4, 8, 8);
                int i15 = (i11 * i12) + i13;
                int i16 = 1;
                while (i15 != 0) {
                    int i17 = 8 - i16;
                    bArr4[i17] = (byte) (((byte) i15) ^ bArr4[i17]);
                    i15 >>>= 8;
                    i16++;
                }
                this.engine.processBlock(bArr4, 0, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr3, 0, 8);
                System.arraycopy(bArr4, 8, bArr2, i14, 8);
            }
        }
        this.extractedAIV = bArr3;
        return bArr2;
    }

    @Override // org.spongycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return this.engine.getAlgorithmName();
    }

    @Override // org.spongycastle.crypto.Wrapper
    public void init(boolean z7, CipherParameters cipherParameters) {
        this.forWrapping = z7;
        if (cipherParameters instanceof ParametersWithRandom) {
            cipherParameters = ((ParametersWithRandom) cipherParameters).getParameters();
        }
        if (cipherParameters instanceof KeyParameter) {
            this.param = (KeyParameter) cipherParameters;
            this.preIV = this.highOrderIV;
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.preIV = parametersWithIV.getIV();
            this.param = (KeyParameter) parametersWithIV.getParameters();
            if (this.preIV.length != 4) {
                throw new IllegalArgumentException("IV length not equal to 4");
            }
        }
    }

    @Override // org.spongycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i8, int i9) {
        byte[] bArr2;
        if (!this.forWrapping) {
            int i10 = i9 / 8;
            if (i10 * 8 != i9) {
                throw new InvalidCipherTextException("unwrap data must be a multiple of 8 bytes");
            } else if (i10 != 1) {
                byte[] bArr3 = new byte[i9];
                System.arraycopy(bArr, i8, bArr3, 0, i9);
                byte[] bArr4 = new byte[i9];
                if (i10 == 2) {
                    this.engine.init(false, this.param);
                    int i11 = 0;
                    while (i11 < i9) {
                        this.engine.processBlock(bArr3, i11, bArr4, i11);
                        i11 += this.engine.getBlockSize();
                    }
                    byte[] bArr5 = new byte[8];
                    this.extractedAIV = bArr5;
                    System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
                    byte[] bArr6 = this.extractedAIV;
                    int length = i9 - bArr6.length;
                    bArr2 = new byte[length];
                    System.arraycopy(bArr4, bArr6.length, bArr2, 0, length);
                } else {
                    bArr2 = rfc3394UnwrapNoIvCheck(bArr, i8, i9);
                }
                byte[] bArr7 = new byte[4];
                byte[] bArr8 = new byte[4];
                System.arraycopy(this.extractedAIV, 0, bArr7, 0, 4);
                System.arraycopy(this.extractedAIV, 4, bArr8, 0, 4);
                int a8 = g.a(bArr8, 0);
                boolean p8 = a.p(bArr7, this.preIV);
                int length2 = bArr2.length;
                if (a8 <= length2 - 8) {
                    p8 = false;
                }
                if (a8 > length2) {
                    p8 = false;
                }
                int i12 = length2 - a8;
                if (i12 >= bArr2.length) {
                    i12 = bArr2.length;
                    p8 = false;
                }
                byte[] bArr9 = new byte[i12];
                System.arraycopy(bArr2, bArr2.length - i12, bArr9, 0, i12);
                if (!a.p(bArr9, new byte[i12])) {
                    p8 = false;
                }
                if (p8) {
                    byte[] bArr10 = new byte[a8];
                    System.arraycopy(bArr2, 0, bArr10, 0, a8);
                    return bArr10;
                }
                throw new InvalidCipherTextException("checksum failed");
            } else {
                throw new InvalidCipherTextException("unwrap data must be at least 16 bytes");
            }
        } else {
            throw new IllegalStateException("not set for unwrapping");
        }
    }

    @Override // org.spongycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i8, int i9) {
        if (this.forWrapping) {
            byte[] bArr2 = new byte[8];
            byte[] f8 = g.f(i9);
            byte[] bArr3 = this.preIV;
            int i10 = 0;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            System.arraycopy(f8, 0, bArr2, this.preIV.length, f8.length);
            byte[] bArr4 = new byte[i9];
            System.arraycopy(bArr, i8, bArr4, 0, i9);
            byte[] padPlaintext = padPlaintext(bArr4);
            if (padPlaintext.length == 8) {
                int length = padPlaintext.length + 8;
                byte[] bArr5 = new byte[length];
                System.arraycopy(bArr2, 0, bArr5, 0, 8);
                System.arraycopy(padPlaintext, 0, bArr5, 8, padPlaintext.length);
                this.engine.init(true, this.param);
                while (i10 < length) {
                    this.engine.processBlock(bArr5, i10, bArr5, i10);
                    i10 += this.engine.getBlockSize();
                }
                return bArr5;
            }
            RFC3394WrapEngine rFC3394WrapEngine = new RFC3394WrapEngine(this.engine);
            rFC3394WrapEngine.init(true, new ParametersWithIV(this.param, bArr2));
            return rFC3394WrapEngine.wrap(padPlaintext, 0, padPlaintext.length);
        }
        throw new IllegalStateException("not set for wrapping");
    }
}

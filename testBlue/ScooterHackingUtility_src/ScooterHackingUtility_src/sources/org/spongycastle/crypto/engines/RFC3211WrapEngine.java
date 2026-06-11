package org.spongycastle.crypto.engines;

import java.security.SecureRandom;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.Wrapper;
import org.spongycastle.crypto.modes.CBCBlockCipher;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.crypto.params.ParametersWithRandom;

/* loaded from: classes.dex */
public class RFC3211WrapEngine implements Wrapper {
    private CBCBlockCipher engine;
    private boolean forWrapping;
    private ParametersWithIV param;
    private SecureRandom rand;

    public RFC3211WrapEngine(BlockCipher blockCipher) {
        this.engine = new CBCBlockCipher(blockCipher);
    }

    @Override // org.spongycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return this.engine.getUnderlyingCipher().getAlgorithmName() + "/RFC3211Wrap";
    }

    @Override // org.spongycastle.crypto.Wrapper
    public void init(boolean z7, CipherParameters cipherParameters) {
        this.forWrapping = z7;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.rand = parametersWithRandom.getRandom();
            this.param = (ParametersWithIV) parametersWithRandom.getParameters();
            return;
        }
        if (z7) {
            this.rand = new SecureRandom();
        }
        this.param = (ParametersWithIV) cipherParameters;
    }

    @Override // org.spongycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i8, int i9) {
        if (!this.forWrapping) {
            int blockSize = this.engine.getBlockSize();
            if (i9 >= blockSize * 2) {
                byte[] bArr2 = new byte[i9];
                byte[] bArr3 = new byte[blockSize];
                int i10 = 0;
                System.arraycopy(bArr, i8, bArr2, 0, i9);
                System.arraycopy(bArr, i8, bArr3, 0, blockSize);
                this.engine.init(false, new ParametersWithIV(this.param.getParameters(), bArr3));
                for (int i11 = blockSize; i11 < i9; i11 += blockSize) {
                    this.engine.processBlock(bArr2, i11, bArr2, i11);
                }
                System.arraycopy(bArr2, i9 - blockSize, bArr3, 0, blockSize);
                this.engine.init(false, new ParametersWithIV(this.param.getParameters(), bArr3));
                this.engine.processBlock(bArr2, 0, bArr2, 0);
                this.engine.init(false, this.param);
                for (int i12 = 0; i12 < i9; i12 += blockSize) {
                    this.engine.processBlock(bArr2, i12, bArr2, i12);
                }
                if ((bArr2[0] & 255) <= i9 - 4) {
                    byte[] bArr4 = new byte[bArr2[0] & 255];
                    System.arraycopy(bArr2, 4, bArr4, 0, bArr2[0]);
                    int i13 = 0;
                    while (i10 != 3) {
                        int i14 = i10 + 1;
                        i13 |= ((byte) (~bArr2[i14])) ^ bArr4[i10];
                        i10 = i14;
                    }
                    if (i13 == 0) {
                        return bArr4;
                    }
                    throw new InvalidCipherTextException("wrapped key fails checksum");
                }
                throw new InvalidCipherTextException("wrapped key corrupted");
            }
            throw new InvalidCipherTextException("input too short");
        }
        throw new IllegalStateException("not set for unwrapping");
    }

    @Override // org.spongycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i8, int i9) {
        if (this.forWrapping) {
            this.engine.init(true, this.param);
            int blockSize = this.engine.getBlockSize();
            int i10 = i9 + 4;
            int i11 = blockSize * 2;
            if (i10 >= i11) {
                i11 = i10 % blockSize == 0 ? i10 : ((i10 / blockSize) + 1) * blockSize;
            }
            byte[] bArr2 = new byte[i11];
            bArr2[0] = (byte) i9;
            bArr2[1] = (byte) (~bArr[i8]);
            bArr2[2] = (byte) (~bArr[i8 + 1]);
            bArr2[3] = (byte) (~bArr[i8 + 2]);
            System.arraycopy(bArr, i8, bArr2, 4, i9);
            int length = bArr2.length - i10;
            byte[] bArr3 = new byte[length];
            this.rand.nextBytes(bArr3);
            System.arraycopy(bArr3, 0, bArr2, i10, length);
            for (int i12 = 0; i12 < bArr2.length; i12 += blockSize) {
                this.engine.processBlock(bArr2, i12, bArr2, i12);
            }
            for (int i13 = 0; i13 < bArr2.length; i13 += blockSize) {
                this.engine.processBlock(bArr2, i13, bArr2, i13);
            }
            return bArr2;
        }
        throw new IllegalStateException("not set for wrapping");
    }
}

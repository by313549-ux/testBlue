package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Wrapper;
import org.spongycastle.crypto.macs.GOST28147Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.crypto.params.ParametersWithRandom;
import org.spongycastle.crypto.params.ParametersWithSBox;
import org.spongycastle.crypto.params.ParametersWithUKM;
import v6.a;

/* loaded from: classes.dex */
public class GOST28147WrapEngine implements Wrapper {
    private GOST28147Engine cipher = new GOST28147Engine();
    private GOST28147Mac mac = new GOST28147Mac();

    @Override // org.spongycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return "GOST28147Wrap";
    }

    @Override // org.spongycastle.crypto.Wrapper
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithRandom) {
            cipherParameters = ((ParametersWithRandom) cipherParameters).getParameters();
        }
        ParametersWithUKM parametersWithUKM = (ParametersWithUKM) cipherParameters;
        this.cipher.init(z7, parametersWithUKM.getParameters());
        this.mac.init(new ParametersWithIV((KeyParameter) (parametersWithUKM.getParameters() instanceof ParametersWithSBox ? ((ParametersWithSBox) parametersWithUKM.getParameters()).getParameters() : parametersWithUKM.getParameters()), parametersWithUKM.getUKM()));
    }

    @Override // org.spongycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i8, int i9) {
        int macSize = i9 - this.mac.getMacSize();
        byte[] bArr2 = new byte[macSize];
        this.cipher.processBlock(bArr, i8, bArr2, 0);
        this.cipher.processBlock(bArr, i8 + 8, bArr2, 8);
        this.cipher.processBlock(bArr, i8 + 16, bArr2, 16);
        this.cipher.processBlock(bArr, i8 + 24, bArr2, 24);
        byte[] bArr3 = new byte[this.mac.getMacSize()];
        this.mac.update(bArr2, 0, macSize);
        this.mac.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[this.mac.getMacSize()];
        System.arraycopy(bArr, (i8 + i9) - 4, bArr4, 0, this.mac.getMacSize());
        if (a.p(bArr3, bArr4)) {
            return bArr2;
        }
        throw new IllegalStateException("mac mismatch");
    }

    @Override // org.spongycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i8, int i9) {
        this.mac.update(bArr, i8, i9);
        byte[] bArr2 = new byte[this.mac.getMacSize() + i9];
        this.cipher.processBlock(bArr, i8, bArr2, 0);
        this.cipher.processBlock(bArr, i8 + 8, bArr2, 8);
        this.cipher.processBlock(bArr, i8 + 16, bArr2, 16);
        this.cipher.processBlock(bArr, i8 + 24, bArr2, 24);
        this.mac.doFinal(bArr2, i9);
        return bArr2;
    }
}

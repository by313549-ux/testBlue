package org.spongycastle.crypto.ec;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import z5.f;
import z5.g;
import z5.i;

/* loaded from: classes.dex */
public class ECFixedTransform implements ECPairFactorTransform {

    /* renamed from: k  reason: collision with root package name */
    private BigInteger f9160k;
    private ECPublicKeyParameters key;

    public ECFixedTransform(BigInteger bigInteger) {
        this.f9160k = bigInteger;
    }

    protected f createBasePointMultiplier() {
        return new i();
    }

    @Override // org.spongycastle.crypto.ec.ECPairFactorTransform
    public BigInteger getTransformValue() {
        return this.f9160k;
    }

    @Override // org.spongycastle.crypto.ec.ECPairTransform
    public void init(CipherParameters cipherParameters) {
        if (cipherParameters instanceof ECPublicKeyParameters) {
            this.key = (ECPublicKeyParameters) cipherParameters;
            return;
        }
        throw new IllegalArgumentException("ECPublicKeyParameters are required for fixed transform.");
    }

    @Override // org.spongycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair) {
        ECPublicKeyParameters eCPublicKeyParameters = this.key;
        if (eCPublicKeyParameters != null) {
            ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
            BigInteger n8 = parameters.getN();
            f createBasePointMultiplier = createBasePointMultiplier();
            BigInteger mod = this.f9160k.mod(n8);
            g[] gVarArr = {createBasePointMultiplier.a(parameters.getG(), mod).a(eCPair.getX()), this.key.getQ().w(mod).a(eCPair.getY())};
            parameters.getCurve().A(gVarArr);
            return new ECPair(gVarArr[0], gVarArr[1]);
        }
        throw new IllegalStateException("ECFixedTransform not initialised");
    }
}

package i5;

import java.io.InputStream;
import java.math.BigInteger;
import org.spongycastle.crypto.KeyParser;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.DHParameters;
import org.spongycastle.crypto.params.DHPublicKeyParameters;

/* loaded from: classes.dex */
public class a implements KeyParser {

    /* renamed from: a  reason: collision with root package name */
    private DHParameters f7093a;

    public a(DHParameters dHParameters) {
        this.f7093a = dHParameters;
    }

    @Override // org.spongycastle.crypto.KeyParser
    public AsymmetricKeyParameter readKey(InputStream inputStream) {
        int bitLength = (this.f7093a.getP().bitLength() + 7) / 8;
        byte[] bArr = new byte[bitLength];
        x6.a.d(inputStream, bArr, 0, bitLength);
        return new DHPublicKeyParameters(new BigInteger(1, bArr), this.f7093a);
    }
}

package i5;

import java.io.IOException;
import java.io.InputStream;
import org.spongycastle.crypto.KeyParser;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import x6.a;

/* loaded from: classes.dex */
public class b implements KeyParser {

    /* renamed from: a  reason: collision with root package name */
    private ECDomainParameters f7094a;

    public b(ECDomainParameters eCDomainParameters) {
        this.f7094a = eCDomainParameters;
    }

    @Override // org.spongycastle.crypto.KeyParser
    public AsymmetricKeyParameter readKey(InputStream inputStream) {
        byte[] bArr;
        int read = inputStream.read();
        if (read != 0) {
            if (read == 2 || read == 3) {
                bArr = new byte[((this.f7094a.getCurve().t() + 7) / 8) + 1];
            } else if (read == 4 || read == 6 || read == 7) {
                bArr = new byte[(((this.f7094a.getCurve().t() + 7) / 8) * 2) + 1];
            } else {
                throw new IOException("Sender's public key has invalid point encoding 0x" + Integer.toString(read, 16));
            }
            bArr[0] = (byte) read;
            a.d(inputStream, bArr, 1, bArr.length - 1);
            return new ECPublicKeyParameters(this.f7094a.getCurve().j(bArr), this.f7094a);
        }
        throw new IOException("Sender's public key invalid.");
    }
}

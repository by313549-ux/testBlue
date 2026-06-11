package i6;

import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import v6.a;

/* loaded from: classes.dex */
public class b extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    final byte[] f7096a;

    public b(byte[] bArr) {
        super(false);
        this.f7096a = a.e(bArr);
    }

    public byte[] a() {
        return a.e(this.f7096a);
    }
}

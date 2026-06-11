package l6;

import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import v6.a;

/* loaded from: classes.dex */
public class b extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7697a;

    public b(byte[] bArr) {
        super(false);
        this.f7697a = a.e(bArr);
    }

    public byte[] a() {
        return a.e(this.f7697a);
    }
}

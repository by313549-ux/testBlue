package l6;

import org.spongycastle.crypto.params.AsymmetricKeyParameter;

/* loaded from: classes.dex */
public class a extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7696a;

    public a(byte[] bArr) {
        super(true);
        this.f7696a = v6.a.e(bArr);
    }

    public byte[] a() {
        return v6.a.e(this.f7696a);
    }
}

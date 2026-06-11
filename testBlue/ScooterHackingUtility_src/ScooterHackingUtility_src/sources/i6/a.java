package i6;

import org.spongycastle.crypto.params.AsymmetricKeyParameter;

/* loaded from: classes.dex */
public class a extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    final short[] f7095a;

    public a(short[] sArr) {
        super(true);
        this.f7095a = v6.a.j(sArr);
    }

    public short[] a() {
        return v6.a.j(this.f7095a);
    }
}

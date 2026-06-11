package h6;

import org.spongycastle.crypto.params.AsymmetricKeyParameter;

/* loaded from: classes.dex */
public class a extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private String f6874a;

    public a(boolean z7, String str) {
        super(z7);
        this.f6874a = str;
    }

    public String a() {
        return this.f6874a;
    }
}

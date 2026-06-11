package f5;

import l4.n;
import org.spongycastle.crypto.DerivationParameters;

/* loaded from: classes.dex */
public class b implements DerivationParameters {

    /* renamed from: a  reason: collision with root package name */
    private n f6541a;

    /* renamed from: b  reason: collision with root package name */
    private int f6542b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f6543c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f6544d;

    public b(n nVar, int i8, byte[] bArr, byte[] bArr2) {
        this.f6541a = nVar;
        this.f6542b = i8;
        this.f6543c = bArr;
        this.f6544d = bArr2;
    }

    public n a() {
        return this.f6541a;
    }

    public byte[] b() {
        return this.f6544d;
    }

    public int c() {
        return this.f6542b;
    }

    public byte[] d() {
        return this.f6543c;
    }
}

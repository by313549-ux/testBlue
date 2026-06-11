package m6;

import java.util.Objects;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;

/* loaded from: classes.dex */
public final class q extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private final o f8441a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f8442c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f8443d;

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final o f8444a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f8445b = null;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f8446c = null;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8447d = null;

        public b(o oVar) {
            this.f8444a = oVar;
        }

        public q e() {
            return new q(this);
        }

        public b f(byte[] bArr) {
            this.f8446c = x.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f8445b = x.c(bArr);
            return this;
        }
    }

    private q(b bVar) {
        super(false);
        o oVar = bVar.f8444a;
        this.f8441a = oVar;
        Objects.requireNonNull(oVar, "params == null");
        int b8 = oVar.b();
        byte[] bArr = bVar.f8447d;
        if (bArr != null) {
            if (bArr.length == b8 + b8) {
                this.f8442c = x.g(bArr, 0, b8);
                this.f8443d = x.g(bArr, b8 + 0, b8);
                return;
            }
            throw new IllegalArgumentException("public key has wrong size");
        }
        byte[] bArr2 = bVar.f8445b;
        if (bArr2 == null) {
            this.f8442c = new byte[b8];
        } else if (bArr2.length == b8) {
            this.f8442c = bArr2;
        } else {
            throw new IllegalArgumentException("length of root must be equal to length of digest");
        }
        byte[] bArr3 = bVar.f8446c;
        if (bArr3 == null) {
            this.f8443d = new byte[b8];
        } else if (bArr3.length == b8) {
            this.f8443d = bArr3;
        } else {
            throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
        }
    }

    public o a() {
        return this.f8441a;
    }

    public byte[] b() {
        return x.c(this.f8443d);
    }

    public byte[] c() {
        return x.c(this.f8442c);
    }

    public byte[] d() {
        int b8 = this.f8441a.b();
        byte[] bArr = new byte[b8 + b8];
        x.e(bArr, this.f8442c, 0);
        x.e(bArr, this.f8443d, b8 + 0);
        return bArr;
    }
}

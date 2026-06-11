package m6;

import java.util.Objects;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;

/* loaded from: classes.dex */
public final class w extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private final u f8469a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f8470c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f8471d;

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final u f8472a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f8473b = null;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f8474c = null;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8475d = null;

        public b(u uVar) {
            this.f8472a = uVar;
        }

        public w e() {
            return new w(this);
        }

        public b f(byte[] bArr) {
            this.f8474c = x.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f8473b = x.c(bArr);
            return this;
        }
    }

    private w(b bVar) {
        super(false);
        u uVar = bVar.f8472a;
        this.f8469a = uVar;
        Objects.requireNonNull(uVar, "params == null");
        int c8 = uVar.c();
        byte[] bArr = bVar.f8475d;
        if (bArr != null) {
            if (bArr.length == c8 + c8) {
                this.f8470c = x.g(bArr, 0, c8);
                this.f8471d = x.g(bArr, c8 + 0, c8);
                return;
            }
            throw new IllegalArgumentException("public key has wrong size");
        }
        byte[] bArr2 = bVar.f8473b;
        if (bArr2 == null) {
            this.f8470c = new byte[c8];
        } else if (bArr2.length == c8) {
            this.f8470c = bArr2;
        } else {
            throw new IllegalArgumentException("length of root must be equal to length of digest");
        }
        byte[] bArr3 = bVar.f8474c;
        if (bArr3 == null) {
            this.f8471d = new byte[c8];
        } else if (bArr3.length == c8) {
            this.f8471d = bArr3;
        } else {
            throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
        }
    }

    public u a() {
        return this.f8469a;
    }

    public byte[] b() {
        return x.c(this.f8471d);
    }

    public byte[] c() {
        return x.c(this.f8470c);
    }

    public byte[] d() {
        int c8 = this.f8469a.c();
        byte[] bArr = new byte[c8 + c8];
        x.e(bArr, this.f8470c, 0);
        x.e(bArr, this.f8471d, c8 + 0);
        return bArr;
    }
}

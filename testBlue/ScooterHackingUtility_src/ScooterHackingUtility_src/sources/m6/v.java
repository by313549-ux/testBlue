package m6;

import java.io.IOException;
import java.util.Objects;
import m6.i;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import v6.g;

/* loaded from: classes.dex */
public final class v extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private final u f8454a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f8455c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f8456d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f8457e;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f8458g;

    /* renamed from: h  reason: collision with root package name */
    private final a f8459h;

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final u f8460a;

        /* renamed from: b  reason: collision with root package name */
        private int f8461b = 0;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f8462c = null;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8463d = null;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f8464e = null;

        /* renamed from: f  reason: collision with root package name */
        private byte[] f8465f = null;

        /* renamed from: g  reason: collision with root package name */
        private a f8466g = null;

        /* renamed from: h  reason: collision with root package name */
        private byte[] f8467h = null;

        /* renamed from: i  reason: collision with root package name */
        private u f8468i = null;

        public b(u uVar) {
            this.f8460a = uVar;
        }

        public v j() {
            return new v(this);
        }

        public b k(a aVar) {
            this.f8466g = aVar;
            return this;
        }

        public b l(int i8) {
            this.f8461b = i8;
            return this;
        }

        public b m(byte[] bArr) {
            this.f8464e = x.c(bArr);
            return this;
        }

        public b n(byte[] bArr) {
            this.f8465f = x.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f8463d = x.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f8462c = x.c(bArr);
            return this;
        }
    }

    private v(b bVar) {
        super(true);
        a aVar;
        u uVar = bVar.f8460a;
        this.f8454a = uVar;
        Objects.requireNonNull(uVar, "params == null");
        int c8 = uVar.c();
        byte[] bArr = bVar.f8467h;
        if (bArr != null) {
            Objects.requireNonNull(bVar.f8468i, "xmss == null");
            int d8 = uVar.d();
            int a8 = g.a(bArr, 0);
            if (x.l(d8, a8)) {
                this.f8455c = x.g(bArr, 4, c8);
                int i8 = 4 + c8;
                this.f8456d = x.g(bArr, i8, c8);
                int i9 = i8 + c8;
                this.f8457e = x.g(bArr, i9, c8);
                int i10 = i9 + c8;
                this.f8458g = x.g(bArr, i10, c8);
                int i11 = i10 + c8;
                aVar = null;
                try {
                    aVar = (a) x.f(x.g(bArr, i11, bArr.length - i11));
                } catch (IOException e8) {
                    e8.printStackTrace();
                } catch (ClassNotFoundException e9) {
                    e9.printStackTrace();
                }
                aVar.h(bVar.f8468i);
                aVar.i();
                if (aVar.c() != a8) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
            } else {
                throw new IllegalArgumentException("index out of bounds");
            }
        } else {
            byte[] bArr2 = bVar.f8462c;
            if (bArr2 == null) {
                this.f8455c = new byte[c8];
            } else if (bArr2.length == c8) {
                this.f8455c = bArr2;
            } else {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            byte[] bArr3 = bVar.f8463d;
            if (bArr3 == null) {
                this.f8456d = new byte[c8];
            } else if (bArr3.length == c8) {
                this.f8456d = bArr3;
            } else {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            byte[] bArr4 = bVar.f8464e;
            if (bArr4 == null) {
                this.f8457e = new byte[c8];
            } else if (bArr4.length == c8) {
                this.f8457e = bArr4;
            } else {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            byte[] bArr5 = bVar.f8465f;
            if (bArr5 == null) {
                this.f8458g = new byte[c8];
            } else if (bArr5.length == c8) {
                this.f8458g = bArr5;
            } else {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            aVar = bVar.f8466g;
            if (aVar == null) {
                this.f8459h = (bVar.f8461b >= (1 << uVar.d()) + (-2) || bArr4 == null || bArr2 == null) ? new a(uVar, bVar.f8461b) : new a(uVar, bArr4, bArr2, (i) new i.b().l(), bVar.f8461b);
                return;
            }
        }
        this.f8459h = aVar;
    }

    public u a() {
        return this.f8454a;
    }

    public byte[] b() {
        int c8 = this.f8454a.c();
        byte[] bArr = new byte[c8 + 4 + c8 + c8 + c8];
        g.d(this.f8459h.c(), bArr, 0);
        x.e(bArr, this.f8455c, 4);
        int i8 = 4 + c8;
        x.e(bArr, this.f8456d, i8);
        int i9 = i8 + c8;
        x.e(bArr, this.f8457e, i9);
        x.e(bArr, this.f8458g, i9 + c8);
        try {
            return v6.a.l(bArr, x.o(this.f8459h));
        } catch (IOException e8) {
            throw new RuntimeException("error serializing bds state: " + e8.getMessage());
        }
    }
}

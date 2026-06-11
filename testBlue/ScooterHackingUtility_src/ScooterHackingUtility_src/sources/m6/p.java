package m6;

import java.io.IOException;
import java.util.Objects;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;

/* loaded from: classes.dex */
public final class p extends AsymmetricKeyParameter {

    /* renamed from: a  reason: collision with root package name */
    private final o f8425a;

    /* renamed from: c  reason: collision with root package name */
    private final long f8426c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f8427d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f8428e;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f8429g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f8430h;

    /* renamed from: j  reason: collision with root package name */
    private final b f8431j;

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final o f8432a;

        /* renamed from: b  reason: collision with root package name */
        private long f8433b = 0;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f8434c = null;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8435d = null;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f8436e = null;

        /* renamed from: f  reason: collision with root package name */
        private byte[] f8437f = null;

        /* renamed from: g  reason: collision with root package name */
        private b f8438g = null;

        /* renamed from: h  reason: collision with root package name */
        private byte[] f8439h = null;

        /* renamed from: i  reason: collision with root package name */
        private u f8440i = null;

        public b(o oVar) {
            this.f8432a = oVar;
        }

        public p j() {
            return new p(this);
        }

        public b k(b bVar) {
            this.f8438g = bVar;
            return this;
        }

        public b l(long j8) {
            this.f8433b = j8;
            return this;
        }

        public b m(byte[] bArr) {
            this.f8436e = x.c(bArr);
            return this;
        }

        public b n(byte[] bArr) {
            this.f8437f = x.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f8435d = x.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f8434c = x.c(bArr);
            return this;
        }
    }

    private p(b bVar) {
        super(true);
        o oVar = bVar.f8432a;
        this.f8425a = oVar;
        Objects.requireNonNull(oVar, "params == null");
        int b8 = oVar.b();
        byte[] bArr = bVar.f8439h;
        if (bArr != null) {
            Objects.requireNonNull(bVar.f8440i, "xmss == null");
            int c8 = oVar.c();
            int i8 = (c8 + 7) / 8;
            long a8 = x.a(bArr, 0, i8);
            this.f8426c = a8;
            if (x.l(c8, a8)) {
                int i9 = i8 + 0;
                this.f8427d = x.g(bArr, i9, b8);
                int i10 = i9 + b8;
                this.f8428e = x.g(bArr, i10, b8);
                int i11 = i10 + b8;
                this.f8429g = x.g(bArr, i11, b8);
                int i12 = i11 + b8;
                this.f8430h = x.g(bArr, i12, b8);
                int i13 = i12 + b8;
                byte[] g8 = x.g(bArr, i13, bArr.length - i13);
                b bVar2 = null;
                try {
                    bVar2 = (b) x.f(g8);
                } catch (IOException e8) {
                    e8.printStackTrace();
                } catch (ClassNotFoundException e9) {
                    e9.printStackTrace();
                }
                bVar2.d(bVar.f8440i);
                this.f8431j = bVar2;
                return;
            }
            throw new IllegalArgumentException("index out of bounds");
        }
        this.f8426c = bVar.f8433b;
        byte[] bArr2 = bVar.f8434c;
        if (bArr2 == null) {
            this.f8427d = new byte[b8];
        } else if (bArr2.length == b8) {
            this.f8427d = bArr2;
        } else {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
        }
        byte[] bArr3 = bVar.f8435d;
        if (bArr3 == null) {
            this.f8428e = new byte[b8];
        } else if (bArr3.length == b8) {
            this.f8428e = bArr3;
        } else {
            throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
        }
        byte[] bArr4 = bVar.f8436e;
        if (bArr4 == null) {
            this.f8429g = new byte[b8];
        } else if (bArr4.length == b8) {
            this.f8429g = bArr4;
        } else {
            throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
        }
        byte[] bArr5 = bVar.f8437f;
        if (bArr5 == null) {
            this.f8430h = new byte[b8];
        } else if (bArr5.length == b8) {
            this.f8430h = bArr5;
        } else {
            throw new IllegalArgumentException("size of root needs to be equal size of digest");
        }
        b bVar3 = bVar.f8438g;
        if (bVar3 == null) {
            if (!x.l(oVar.c(), bVar.f8433b) || bArr4 == null || bArr2 == null) {
                this.f8431j = new b();
                return;
            }
            bVar3 = new b(oVar, bVar.f8433b, bArr4, bArr2);
        }
        this.f8431j = bVar3;
    }

    public o a() {
        return this.f8425a;
    }

    public byte[] b() {
        int b8 = this.f8425a.b();
        int c8 = (this.f8425a.c() + 7) / 8;
        byte[] bArr = new byte[c8 + b8 + b8 + b8 + b8];
        x.e(bArr, x.p(this.f8426c, c8), 0);
        int i8 = c8 + 0;
        x.e(bArr, this.f8427d, i8);
        int i9 = i8 + b8;
        x.e(bArr, this.f8428e, i9);
        int i10 = i9 + b8;
        x.e(bArr, this.f8429g, i10);
        x.e(bArr, this.f8430h, i10 + b8);
        try {
            return v6.a.l(bArr, x.o(this.f8431j));
        } catch (IOException e8) {
            e8.printStackTrace();
            throw new RuntimeException("error serializing bds state");
        }
    }
}

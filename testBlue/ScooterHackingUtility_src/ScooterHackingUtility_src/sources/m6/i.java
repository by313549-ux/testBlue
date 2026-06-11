package m6;

import m6.n;
import v6.g;

/* loaded from: classes.dex */
final class i extends n {

    /* renamed from: e  reason: collision with root package name */
    private final int f8392e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8393f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8394g;

    /* loaded from: classes.dex */
    protected static class b extends n.a<b> {

        /* renamed from: e  reason: collision with root package name */
        private int f8395e = 0;

        /* renamed from: f  reason: collision with root package name */
        private int f8396f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f8397g = 0;

        /* INFO: Access modifiers changed from: protected */
        public b() {
            super(0);
        }

        /* INFO: Access modifiers changed from: protected */
        public n l() {
            return new i(this);
        }

        /* INFO: Access modifiers changed from: protected */
        /* renamed from: m */
        public b e() {
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b n(int i8) {
            this.f8396f = i8;
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b o(int i8) {
            this.f8397g = i8;
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b p(int i8) {
            this.f8395e = i8;
            return this;
        }
    }

    private i(b bVar) {
        super(bVar);
        this.f8392e = bVar.f8395e;
        this.f8393f = bVar.f8396f;
        this.f8394g = bVar.f8397g;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // m6.n
    public byte[] d() {
        byte[] d8 = super.d();
        g.d(this.f8392e, d8, 16);
        g.d(this.f8393f, d8, 20);
        g.d(this.f8394g, d8, 24);
        return d8;
    }

    /* INFO: Access modifiers changed from: protected */
    public int e() {
        return this.f8393f;
    }

    /* INFO: Access modifiers changed from: protected */
    public int f() {
        return this.f8394g;
    }

    /* INFO: Access modifiers changed from: protected */
    public int g() {
        return this.f8392e;
    }
}

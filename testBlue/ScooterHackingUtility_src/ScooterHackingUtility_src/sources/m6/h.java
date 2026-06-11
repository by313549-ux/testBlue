package m6;

import m6.n;
import v6.g;

/* loaded from: classes.dex */
final class h extends n {

    /* renamed from: e  reason: collision with root package name */
    private final int f8386e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8387f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8388g;

    /* loaded from: classes.dex */
    protected static class b extends n.a<b> {

        /* renamed from: e  reason: collision with root package name */
        private int f8389e = 0;

        /* renamed from: f  reason: collision with root package name */
        private int f8390f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f8391g = 0;

        /* INFO: Access modifiers changed from: protected */
        public b() {
            super(1);
        }

        /* INFO: Access modifiers changed from: protected */
        public n l() {
            return new h(this);
        }

        /* INFO: Access modifiers changed from: protected */
        /* renamed from: m */
        public b e() {
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b n(int i8) {
            this.f8389e = i8;
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b o(int i8) {
            this.f8390f = i8;
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b p(int i8) {
            this.f8391g = i8;
            return this;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.f8386e = bVar.f8389e;
        this.f8387f = bVar.f8390f;
        this.f8388g = bVar.f8391g;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // m6.n
    public byte[] d() {
        byte[] d8 = super.d();
        g.d(this.f8386e, d8, 16);
        g.d(this.f8387f, d8, 20);
        g.d(this.f8388g, d8, 24);
        return d8;
    }

    /* INFO: Access modifiers changed from: protected */
    public int e() {
        return this.f8386e;
    }

    /* INFO: Access modifiers changed from: protected */
    public int f() {
        return this.f8387f;
    }

    /* INFO: Access modifiers changed from: protected */
    public int g() {
        return this.f8388g;
    }
}

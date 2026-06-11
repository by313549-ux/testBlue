package m6;

import m6.n;
import v6.g;

/* loaded from: classes.dex */
final class f extends n {

    /* renamed from: e  reason: collision with root package name */
    private final int f8379e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8380f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8381g;

    /* loaded from: classes.dex */
    protected static class b extends n.a<b> {

        /* renamed from: e  reason: collision with root package name */
        private int f8382e = 0;

        /* renamed from: f  reason: collision with root package name */
        private int f8383f = 0;

        /* INFO: Access modifiers changed from: protected */
        public b() {
            super(2);
        }

        /* INFO: Access modifiers changed from: protected */
        public n k() {
            return new f(this);
        }

        /* INFO: Access modifiers changed from: protected */
        /* renamed from: l */
        public b e() {
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b m(int i8) {
            this.f8382e = i8;
            return this;
        }

        /* INFO: Access modifiers changed from: protected */
        public b n(int i8) {
            this.f8383f = i8;
            return this;
        }
    }

    private f(b bVar) {
        super(bVar);
        this.f8379e = 0;
        this.f8380f = bVar.f8382e;
        this.f8381g = bVar.f8383f;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // m6.n
    public byte[] d() {
        byte[] d8 = super.d();
        g.d(this.f8379e, d8, 16);
        g.d(this.f8380f, d8, 20);
        g.d(this.f8381g, d8, 24);
        return d8;
    }

    /* INFO: Access modifiers changed from: protected */
    public int e() {
        return this.f8380f;
    }

    /* INFO: Access modifiers changed from: protected */
    public int f() {
        return this.f8381g;
    }
}

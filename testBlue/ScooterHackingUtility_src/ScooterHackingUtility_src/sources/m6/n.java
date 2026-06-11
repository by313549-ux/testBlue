package m6;

import v6.g;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    private final int f8413a;

    /* renamed from: b  reason: collision with root package name */
    private final long f8414b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8415c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8416d;

    /* loaded from: classes.dex */
    protected static abstract class a<T extends a> {

        /* renamed from: a  reason: collision with root package name */
        private final int f8417a;

        /* renamed from: b  reason: collision with root package name */
        private int f8418b = 0;

        /* renamed from: c  reason: collision with root package name */
        private long f8419c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f8420d = 0;

        /* INFO: Access modifiers changed from: protected */
        public a(int i8) {
            this.f8417a = i8;
        }

        protected abstract T e();

        /* INFO: Access modifiers changed from: protected */
        public T f(int i8) {
            this.f8420d = i8;
            return e();
        }

        /* INFO: Access modifiers changed from: protected */
        public T g(int i8) {
            this.f8418b = i8;
            return e();
        }

        /* INFO: Access modifiers changed from: protected */
        public T h(long j8) {
            this.f8419c = j8;
            return e();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public n(a aVar) {
        this.f8413a = aVar.f8418b;
        this.f8414b = aVar.f8419c;
        this.f8415c = aVar.f8417a;
        this.f8416d = aVar.f8420d;
    }

    public final int a() {
        return this.f8416d;
    }

    /* INFO: Access modifiers changed from: protected */
    public final int b() {
        return this.f8413a;
    }

    /* INFO: Access modifiers changed from: protected */
    public final long c() {
        return this.f8414b;
    }

    /* INFO: Access modifiers changed from: protected */
    public byte[] d() {
        byte[] bArr = new byte[32];
        g.d(this.f8413a, bArr, 0);
        g.p(this.f8414b, bArr, 4);
        g.d(this.f8415c, bArr, 12);
        g.d(this.f8416d, bArr, 28);
        return bArr;
    }
}

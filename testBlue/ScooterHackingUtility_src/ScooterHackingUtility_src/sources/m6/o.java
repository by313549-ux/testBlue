package m6;

import org.spongycastle.crypto.Digest;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final t f8421a;

    /* renamed from: b  reason: collision with root package name */
    private final u f8422b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8423c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8424d;

    public o(int i8, int i9, Digest digest) {
        this.f8423c = i8;
        this.f8424d = i9;
        this.f8422b = new u(h(i8, i9), digest);
        this.f8421a = d.b(a().getAlgorithmName(), b(), f(), e(), c(), i9);
    }

    private static int h(int i8, int i9) {
        if (i8 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        } else if (i8 % i9 == 0) {
            int i10 = i8 / i9;
            if (i10 != 1) {
                return i10;
            }
            throw new IllegalArgumentException("height / layers must be greater than 1");
        } else {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
    }

    protected Digest a() {
        return this.f8422b.b();
    }

    public int b() {
        return this.f8422b.c();
    }

    public int c() {
        return this.f8423c;
    }

    public int d() {
        return this.f8424d;
    }

    protected int e() {
        return this.f8422b.f().d().c();
    }

    public int f() {
        return this.f8422b.g();
    }

    /* INFO: Access modifiers changed from: protected */
    public u g() {
        return this.f8422b;
    }
}

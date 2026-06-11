package m6;

import java.util.Objects;
import org.spongycastle.crypto.Digest;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final t f8450a;

    /* renamed from: b  reason: collision with root package name */
    private final j f8451b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8452c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8453d;

    public u(int i8, Digest digest) {
        if (i8 >= 2) {
            Objects.requireNonNull(digest, "digest == null");
            j jVar = new j(new l(digest));
            this.f8451b = jVar;
            this.f8452c = i8;
            this.f8453d = a();
            this.f8450a = e.b(b().getAlgorithmName(), c(), g(), jVar.d().c(), i8);
            return;
        }
        throw new IllegalArgumentException("height must be >= 2");
    }

    private int a() {
        int i8 = 2;
        while (true) {
            int i9 = this.f8452c;
            if (i8 > i9) {
                throw new IllegalStateException("should never happen...");
            } else if ((i9 - i8) % 2 == 0) {
                return i8;
            } else {
                i8++;
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public Digest b() {
        return this.f8451b.d().a();
    }

    public int c() {
        return this.f8451b.d().b();
    }

    public int d() {
        return this.f8452c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f8453d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public j f() {
        return this.f8451b;
    }

    public int g() {
        return this.f8451b.d().d();
    }
}

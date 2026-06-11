package m6;

import java.util.Objects;
import org.spongycastle.crypto.Digest;

/* loaded from: classes.dex */
final class l {

    /* renamed from: a  reason: collision with root package name */
    private final t f8405a;

    /* renamed from: b  reason: collision with root package name */
    private final Digest f8406b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8407c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8408d = 16;

    /* renamed from: e  reason: collision with root package name */
    private final int f8409e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8410f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8411g;

    /* INFO: Access modifiers changed from: protected */
    public l(Digest digest) {
        Objects.requireNonNull(digest, "digest == null");
        this.f8406b = digest;
        int h8 = x.h(digest);
        this.f8407c = h8;
        int ceil = (int) Math.ceil((h8 * 8) / x.n(16));
        this.f8410f = ceil;
        int floor = ((int) Math.floor(x.n((16 - 1) * ceil) / x.n(16))) + 1;
        this.f8411g = floor;
        int i8 = ceil + floor;
        this.f8409e = i8;
        k b8 = k.b(digest.getAlgorithmName(), h8, 16, i8);
        this.f8405a = b8;
        if (b8 == null) {
            throw new IllegalArgumentException("cannot find OID for digest algorithm: " + digest.getAlgorithmName());
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public Digest a() {
        return this.f8406b;
    }

    /* INFO: Access modifiers changed from: protected */
    public int b() {
        return this.f8407c;
    }

    /* INFO: Access modifiers changed from: protected */
    public int c() {
        return this.f8409e;
    }

    /* INFO: Access modifiers changed from: protected */
    public int d() {
        return this.f8408d;
    }
}

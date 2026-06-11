package h3;

import f3.j;
import java.util.Random;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private final a f6865d = new a();

    /* loaded from: classes.dex */
    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // h3.a
    public Random h() {
        Random random = this.f6865d.get();
        j.c(random, "implStorage.get()");
        return random;
    }
}

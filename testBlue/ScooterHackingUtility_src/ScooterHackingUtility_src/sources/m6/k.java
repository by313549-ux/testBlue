package m6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
final class k implements t {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, k> f8402c;

    /* renamed from: a  reason: collision with root package name */
    private final int f8403a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8404b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(a("SHA-256", 32, 16, 67), new k(16777217, "WOTSP_SHA2-256_W16"));
        hashMap.put(a("SHA-512", 64, 16, 131), new k(33554434, "WOTSP_SHA2-512_W16"));
        hashMap.put(a("SHAKE128", 32, 16, 67), new k(50331651, "WOTSP_SHAKE128_W16"));
        hashMap.put(a("SHAKE256", 64, 16, 131), new k(67108868, "WOTSP_SHAKE256_W16"));
        f8402c = Collections.unmodifiableMap(hashMap);
    }

    private k(int i8, String str) {
        this.f8403a = i8;
        this.f8404b = str;
    }

    private static String a(String str, int i8, int i9, int i10) {
        Objects.requireNonNull(str, "algorithmName == null");
        return str + "-" + i8 + "-" + i9 + "-" + i10;
    }

    /* INFO: Access modifiers changed from: protected */
    public static k b(String str, int i8, int i9, int i10) {
        Objects.requireNonNull(str, "algorithmName == null");
        return f8402c.get(a(str, i8, i9, i10));
    }

    public String toString() {
        return this.f8404b;
    }
}

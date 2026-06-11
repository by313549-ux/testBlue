package m6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e implements t {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, e> f8376c;

    /* renamed from: a  reason: collision with root package name */
    private final int f8377a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8378b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(a("SHA-256", 32, 16, 67, 10), new e(16777217, "XMSS_SHA2-256_W16_H10"));
        hashMap.put(a("SHA-256", 32, 16, 67, 16), new e(33554434, "XMSS_SHA2-256_W16_H16"));
        hashMap.put(a("SHA-256", 32, 16, 67, 20), new e(50331651, "XMSS_SHA2-256_W16_H20"));
        hashMap.put(a("SHA-512", 64, 16, 131, 10), new e(67108868, "XMSS_SHA2-512_W16_H10"));
        hashMap.put(a("SHA-512", 64, 16, 131, 16), new e(83886085, "XMSS_SHA2-512_W16_H16"));
        hashMap.put(a("SHA-512", 64, 16, 131, 20), new e(100663302, "XMSS_SHA2-512_W16_H20"));
        hashMap.put(a("SHAKE128", 32, 16, 67, 10), new e(117440519, "XMSS_SHAKE128_W16_H10"));
        hashMap.put(a("SHAKE128", 32, 16, 67, 16), new e(134217736, "XMSS_SHAKE128_W16_H16"));
        hashMap.put(a("SHAKE128", 32, 16, 67, 20), new e(150994953, "XMSS_SHAKE128_W16_H20"));
        hashMap.put(a("SHAKE256", 64, 16, 131, 10), new e(167772170, "XMSS_SHAKE256_W16_H10"));
        hashMap.put(a("SHAKE256", 64, 16, 131, 16), new e(184549387, "XMSS_SHAKE256_W16_H16"));
        hashMap.put(a("SHAKE256", 64, 16, 131, 20), new e(201326604, "XMSS_SHAKE256_W16_H20"));
        f8376c = Collections.unmodifiableMap(hashMap);
    }

    private e(int i8, String str) {
        this.f8377a = i8;
        this.f8378b = str;
    }

    private static String a(String str, int i8, int i9, int i10, int i11) {
        Objects.requireNonNull(str, "algorithmName == null");
        return str + "-" + i8 + "-" + i9 + "-" + i10 + "-" + i11;
    }

    public static e b(String str, int i8, int i9, int i10, int i11) {
        Objects.requireNonNull(str, "algorithmName == null");
        return f8376c.get(a(str, i8, i9, i10, i11));
    }

    public String toString() {
        return this.f8378b;
    }
}

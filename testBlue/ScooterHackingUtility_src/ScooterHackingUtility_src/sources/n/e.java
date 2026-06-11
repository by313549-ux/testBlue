package n;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes.dex */
public class e<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashMap<K, V> f8560a;

    /* renamed from: b  reason: collision with root package name */
    private int f8561b;

    /* renamed from: c  reason: collision with root package name */
    private int f8562c;

    /* renamed from: d  reason: collision with root package name */
    private int f8563d;

    /* renamed from: e  reason: collision with root package name */
    private int f8564e;

    /* renamed from: f  reason: collision with root package name */
    private int f8565f;

    /* renamed from: g  reason: collision with root package name */
    private int f8566g;

    /* renamed from: h  reason: collision with root package name */
    private int f8567h;

    public e(int i8) {
        if (i8 > 0) {
            this.f8562c = i8;
            this.f8560a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int e(K k8, V v7) {
        int f8 = f(k8, v7);
        if (f8 >= 0) {
            return f8;
        }
        throw new IllegalStateException("Negative size: " + k8 + "=" + v7);
    }

    protected V a(K k8) {
        return null;
    }

    protected void b(boolean z7, K k8, V v7, V v8) {
    }

    public final V c(K k8) {
        V put;
        Objects.requireNonNull(k8, "key == null");
        synchronized (this) {
            V v7 = this.f8560a.get(k8);
            if (v7 != null) {
                this.f8566g++;
                return v7;
            }
            this.f8567h++;
            V a8 = a(k8);
            if (a8 == null) {
                return null;
            }
            synchronized (this) {
                this.f8564e++;
                put = this.f8560a.put(k8, a8);
                if (put != null) {
                    this.f8560a.put(k8, put);
                } else {
                    this.f8561b += e(k8, a8);
                }
            }
            if (put != null) {
                b(false, k8, a8, put);
                return put;
            }
            g(this.f8562c);
            return a8;
        }
    }

    public final V d(K k8, V v7) {
        V put;
        if (k8 == null || v7 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f8563d++;
            this.f8561b += e(k8, v7);
            put = this.f8560a.put(k8, v7);
            if (put != null) {
                this.f8561b -= e(k8, put);
            }
        }
        if (put != null) {
            b(false, k8, put, v7);
        }
        g(this.f8562c);
        return put;
    }

    protected int f(K k8, V v7) {
        return 1;
    }

    /* WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(int r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            int r0 = r4.f8561b     // Catch: all -> 0x0071
            if (r0 < 0) goto L_0x0052
            java.util.LinkedHashMap<K, V> r0 = r4.f8560a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x0011
            int r0 = r4.f8561b     // Catch: all -> 0x0071
            if (r0 != 0) goto L_0x0052
        L_0x0011:
            int r0 = r4.f8561b     // Catch: all -> 0x0071
            if (r0 <= r5) goto L_0x0050
            java.util.LinkedHashMap<K, V> r0 = r4.f8560a     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x001e
            goto L_0x0050
        L_0x001e:
            java.util.LinkedHashMap<K, V> r0 = r4.f8560a     // Catch: all -> 0x0071
            java.util.Set r0 = r0.entrySet()     // Catch: all -> 0x0071
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.next()     // Catch: all -> 0x0071
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: all -> 0x0071
            java.lang.Object r1 = r0.getKey()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.getValue()     // Catch: all -> 0x0071
            java.util.LinkedHashMap<K, V> r2 = r4.f8560a     // Catch: all -> 0x0071
            r2.remove(r1)     // Catch: all -> 0x0071
            int r2 = r4.f8561b     // Catch: all -> 0x0071
            int r3 = r4.e(r1, r0)     // Catch: all -> 0x0071
            int r2 = r2 - r3
            r4.f8561b = r2     // Catch: all -> 0x0071
            int r2 = r4.f8565f     // Catch: all -> 0x0071
            r3 = 1
            int r2 = r2 + r3
            r4.f8565f = r2     // Catch: all -> 0x0071
            monitor-exit(r4)     // Catch: all -> 0x0071
            r2 = 0
            r4.b(r3, r1, r0, r2)
            goto L_0x0000
        L_0x0050:
            monitor-exit(r4)     // Catch: all -> 0x0071
            return
        L_0x0052:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: all -> 0x0071
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0071
            r0.<init>()     // Catch: all -> 0x0071
            java.lang.Class r1 = r4.getClass()     // Catch: all -> 0x0071
            java.lang.String r1 = r1.getName()     // Catch: all -> 0x0071
            r0.append(r1)     // Catch: all -> 0x0071
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: all -> 0x0071
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0071
            r5.<init>(r0)     // Catch: all -> 0x0071
            throw r5     // Catch: all -> 0x0071
        L_0x0071:
            r5 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x0071
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n.e.g(int):void");
    }

    public final synchronized String toString() {
        int i8;
        int i9;
        i8 = this.f8566g;
        i9 = this.f8567h + i8;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f8562c), Integer.valueOf(this.f8566g), Integer.valueOf(this.f8567h), Integer.valueOf(i9 != 0 ? (i8 * 100) / i9 : 0));
    }
}

package t3;

import f3.h;
import f3.j;
import java.util.concurrent.TimeUnit;
import l3.q;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10159a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f10160b;

    /* renamed from: c  reason: collision with root package name */
    private final int f10161c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10162d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f10163e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f10164f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f10165g;

    /* renamed from: h  reason: collision with root package name */
    private final int f10166h;

    /* renamed from: i  reason: collision with root package name */
    private final int f10167i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f10168j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f10169k;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f10170l;

    /* renamed from: m  reason: collision with root package name */
    private String f10171m;

    /* renamed from: p  reason: collision with root package name */
    public static final b f10158p = new b(null);

    /* renamed from: n  reason: collision with root package name */
    public static final d f10156n = new a().d().a();

    /* renamed from: o  reason: collision with root package name */
    public static final d f10157o = new a().e().c(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10172a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10173b;

        /* renamed from: c  reason: collision with root package name */
        private int f10174c = -1;

        /* renamed from: d  reason: collision with root package name */
        private int f10175d = -1;

        /* renamed from: e  reason: collision with root package name */
        private int f10176e = -1;

        /* renamed from: f  reason: collision with root package name */
        private boolean f10177f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10178g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f10179h;

        private final int b(long j8) {
            if (j8 > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int) j8;
        }

        public final d a() {
            return new d(this.f10172a, this.f10173b, this.f10174c, -1, false, false, false, this.f10175d, this.f10176e, this.f10177f, this.f10178g, this.f10179h, null, null);
        }

        public final a c(int i8, TimeUnit timeUnit) {
            j.d(timeUnit, "timeUnit");
            if (i8 >= 0) {
                this.f10175d = b(timeUnit.toSeconds(i8));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i8).toString());
        }

        public final a d() {
            this.f10172a = true;
            return this;
        }

        public final a e() {
            this.f10177f = true;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        private final int a(String str, String str2, int i8) {
            boolean B;
            int length = str.length();
            while (i8 < length) {
                B = q.B(str2, str.charAt(i8), false, 2, null);
                if (B) {
                    return i8;
                }
                i8++;
            }
            return str.length();
        }

        /* WARN: Removed duplicated region for block: B:14:0x004a  */
        /* WARN: Removed duplicated region for block: B:30:0x00d9  */
        /* WARN: Removed duplicated region for block: B:31:0x00dd  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final t3.d b(t3.v r32) {
            /*
                Method dump skipped, instructions count: 401
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.d.b.b(t3.v):t3.d");
        }
    }

    private d(boolean z7, boolean z8, int i8, int i9, boolean z9, boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, String str) {
        this.f10159a = z7;
        this.f10160b = z8;
        this.f10161c = i8;
        this.f10162d = i9;
        this.f10163e = z9;
        this.f10164f = z10;
        this.f10165g = z11;
        this.f10166h = i10;
        this.f10167i = i11;
        this.f10168j = z12;
        this.f10169k = z13;
        this.f10170l = z14;
        this.f10171m = str;
    }

    public /* synthetic */ d(boolean z7, boolean z8, int i8, int i9, boolean z9, boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, String str, h hVar) {
        this(z7, z8, i8, i9, z9, z10, z11, i10, i11, z12, z13, z14, str);
    }

    public final boolean a() {
        return this.f10163e;
    }

    public final boolean b() {
        return this.f10164f;
    }

    public final int c() {
        return this.f10161c;
    }

    public final int d() {
        return this.f10166h;
    }

    public final int e() {
        return this.f10167i;
    }

    public final boolean f() {
        return this.f10165g;
    }

    public final boolean g() {
        return this.f10159a;
    }

    public final boolean h() {
        return this.f10160b;
    }

    public final boolean i() {
        return this.f10168j;
    }

    public String toString() {
        String str = this.f10171m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f10159a) {
            sb.append("no-cache, ");
        }
        if (this.f10160b) {
            sb.append("no-store, ");
        }
        if (this.f10161c != -1) {
            sb.append("max-age=");
            sb.append(this.f10161c);
            sb.append(", ");
        }
        if (this.f10162d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f10162d);
            sb.append(", ");
        }
        if (this.f10163e) {
            sb.append("private, ");
        }
        if (this.f10164f) {
            sb.append("public, ");
        }
        if (this.f10165g) {
            sb.append("must-revalidate, ");
        }
        if (this.f10166h != -1) {
            sb.append("max-stale=");
            sb.append(this.f10166h);
            sb.append(", ");
        }
        if (this.f10167i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f10167i);
            sb.append(", ");
        }
        if (this.f10168j) {
            sb.append("only-if-cached, ");
        }
        if (this.f10169k) {
            sb.append("no-transform, ");
        }
        if (this.f10170l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        this.f10171m = sb2;
        return sb2;
    }
}

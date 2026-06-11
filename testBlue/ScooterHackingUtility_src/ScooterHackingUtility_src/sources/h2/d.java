package h2;

import b2.w;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f6859a;

    /* renamed from: b  reason: collision with root package name */
    public static final e2.d<? extends Date> f6860b;

    /* renamed from: c  reason: collision with root package name */
    public static final e2.d<? extends Date> f6861c;

    /* renamed from: d  reason: collision with root package name */
    public static final w f6862d;

    /* renamed from: e  reason: collision with root package name */
    public static final w f6863e;

    /* renamed from: f  reason: collision with root package name */
    public static final w f6864f;

    /* loaded from: classes.dex */
    class a extends e2.d<java.sql.Date> {
        a(Class cls) {
            super(cls);
        }
    }

    /* loaded from: classes.dex */
    class b extends e2.d<Timestamp> {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z7;
        w wVar;
        try {
            Class.forName("java.sql.Date");
            z7 = true;
        } catch (ClassNotFoundException unused) {
            z7 = false;
        }
        f6859a = z7;
        if (z7) {
            f6860b = new a(java.sql.Date.class);
            f6861c = new b(Timestamp.class);
            f6862d = a.f6853b;
            f6863e = b.f6855b;
            wVar = c.f6857b;
        } else {
            wVar = null;
            f6860b = null;
            f6861c = null;
            f6862d = null;
            f6863e = null;
        }
        f6864f = wVar;
    }
}

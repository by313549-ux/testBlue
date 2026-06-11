package b4;

import f3.j;
import g4.h;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final h f3656d;

    /* renamed from: e  reason: collision with root package name */
    public static final h f3657e;

    /* renamed from: f  reason: collision with root package name */
    public static final h f3658f;

    /* renamed from: g  reason: collision with root package name */
    public static final h f3659g;

    /* renamed from: h  reason: collision with root package name */
    public static final h f3660h;

    /* renamed from: i  reason: collision with root package name */
    public static final h f3661i;

    /* renamed from: j  reason: collision with root package name */
    public static final a f3662j = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final int f3663a;

    /* renamed from: b  reason: collision with root package name */
    public final h f3664b;

    /* renamed from: c  reason: collision with root package name */
    public final h f3665c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }
    }

    static {
        h.a aVar = h.f6670g;
        f3656d = aVar.c(":");
        f3657e = aVar.c(":status");
        f3658f = aVar.c(":method");
        f3659g = aVar.c(":path");
        f3660h = aVar.c(":scheme");
        f3661i = aVar.c(":authority");
    }

    public c(h hVar, h hVar2) {
        j.d(hVar, "name");
        j.d(hVar2, "value");
        this.f3664b = hVar;
        this.f3665c = hVar2;
        this.f3663a = hVar.y() + 32 + hVar2.y();
    }

    /* WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(h hVar, String str) {
        this(hVar, h.f6670g.c(str));
        j.d(hVar, "name");
        j.d(str, "value");
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "name"
            f3.j.d(r2, r0)
            java.lang.String r0 = "value"
            f3.j.d(r3, r0)
            g4.h$a r0 = g4.h.f6670g
            g4.h r2 = r0.c(r2)
            g4.h r3 = r0.c(r3)
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.c.<init>(java.lang.String, java.lang.String):void");
    }

    public final h a() {
        return this.f3664b;
    }

    public final h b() {
        return this.f3665c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return j.a(this.f3664b, cVar.f3664b) && j.a(this.f3665c, cVar.f3665c);
    }

    public int hashCode() {
        h hVar = this.f3664b;
        int i8 = 0;
        int hashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        h hVar2 = this.f3665c;
        if (hVar2 != null) {
            i8 = hVar2.hashCode();
        }
        return hashCode + i8;
    }

    public String toString() {
        return this.f3664b.B() + ": " + this.f3665c.B();
    }
}

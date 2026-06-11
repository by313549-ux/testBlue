package z3;

import f3.j;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f11458a = new f();

    private f() {
    }

    public static final boolean a(String str) {
        j.d(str, "method");
        return !j.a(str, "GET") && !j.a(str, "HEAD");
    }

    public static final boolean d(String str) {
        j.d(str, "method");
        return j.a(str, "POST") || j.a(str, "PUT") || j.a(str, "PATCH") || j.a(str, "PROPPATCH") || j.a(str, "REPORT");
    }

    public final boolean b(String str) {
        j.d(str, "method");
        return !j.a(str, "PROPFIND");
    }

    public final boolean c(String str) {
        j.d(str, "method");
        return j.a(str, "PROPFIND");
    }
}

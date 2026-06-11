package l3;

import f3.j;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f7555a;

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f7556b;

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f7557c;

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f7558d;

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f7559e;

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f7560f;

    /* renamed from: g  reason: collision with root package name */
    private static Charset f7561g;

    /* renamed from: h  reason: collision with root package name */
    private static Charset f7562h;

    /* renamed from: i  reason: collision with root package name */
    public static final d f7563i = new d();

    static {
        Charset forName = Charset.forName("UTF-8");
        j.c(forName, "Charset.forName(\"UTF-8\")");
        f7555a = forName;
        Charset forName2 = Charset.forName("UTF-16");
        j.c(forName2, "Charset.forName(\"UTF-16\")");
        f7556b = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        j.c(forName3, "Charset.forName(\"UTF-16BE\")");
        f7557c = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        j.c(forName4, "Charset.forName(\"UTF-16LE\")");
        f7558d = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        j.c(forName5, "Charset.forName(\"US-ASCII\")");
        f7559e = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        j.c(forName6, "Charset.forName(\"ISO-8859-1\")");
        f7560f = forName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f7562h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        j.c(forName, "Charset.forName(\"UTF-32BE\")");
        f7562h = forName;
        return forName;
    }

    public final Charset b() {
        Charset charset = f7561g;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        j.c(forName, "Charset.forName(\"UTF-32LE\")");
        f7561g = forName;
        return forName;
    }
}

package j4;

import i4.g;
import i4.h;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: c  reason: collision with root package name */
    private static final a f7190c;

    /* renamed from: a  reason: collision with root package name */
    public final g f7191a;

    /* renamed from: b  reason: collision with root package name */
    public final h f7192b;

    static {
        f7190c = b.c() ? b.b() : null;
    }

    public a(g gVar, h hVar) {
        this.f7191a = gVar;
        this.f7192b = hVar;
    }

    public static boolean a() {
        return f7190c != null;
    }

    public static a b() {
        return f7190c;
    }
}

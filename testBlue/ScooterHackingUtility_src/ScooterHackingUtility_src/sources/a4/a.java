package a4;

import f3.h;
import f3.j;
import g4.g;
import t3.v;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: c  reason: collision with root package name */
    public static final C0005a f22c = new C0005a(null);

    /* renamed from: a  reason: collision with root package name */
    private long f23a = 262144;

    /* renamed from: b  reason: collision with root package name */
    private final g f24b;

    /* renamed from: a4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0005a {
        private C0005a() {
        }

        public /* synthetic */ C0005a(h hVar) {
            this();
        }
    }

    public a(g gVar) {
        j.d(gVar, "source");
        this.f24b = gVar;
    }

    public final v a() {
        v.a aVar = new v.a();
        while (true) {
            String b8 = b();
            if (b8.length() == 0) {
                return aVar.e();
            }
            aVar.b(b8);
        }
    }

    public final String b() {
        String n8 = this.f24b.n(this.f23a);
        this.f23a -= n8.length();
        return n8;
    }
}

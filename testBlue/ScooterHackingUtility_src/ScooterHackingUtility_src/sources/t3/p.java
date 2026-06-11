package t3;

import f3.h;
import f3.j;
import java.util.List;
import v2.n;

/* loaded from: classes.dex */
public interface p {

    /* renamed from: b  reason: collision with root package name */
    public static final a f10342b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public static final p f10341a = new a.C0144a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: t3.p$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0144a implements p {
            @Override // t3.p
            public void a(w wVar, List<o> list) {
                j.d(wVar, "url");
                j.d(list, "cookies");
            }

            @Override // t3.p
            public List<o> b(w wVar) {
                List<o> f8;
                j.d(wVar, "url");
                f8 = n.f();
                return f8;
            }
        }

        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    void a(w wVar, List<o> list);

    List<o> b(w wVar);
}

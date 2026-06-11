package m3;

import e3.l;
import f3.h;
import f3.k;
import java.io.Closeable;
import x2.b;
import x2.g;

/* loaded from: classes.dex */
public abstract class e1 extends b0 implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    public static final a f8244c = new a(null);

    /* loaded from: classes.dex */
    public static final class a extends b<b0, e1> {

        /* renamed from: m3.e1$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0126a extends k implements l<g.b, e1> {

            /* renamed from: c  reason: collision with root package name */
            public static final C0126a f8245c = new C0126a();

            C0126a() {
                super(1);
            }

            /* renamed from: a */
            public final e1 t(g.b bVar) {
                if (!(bVar instanceof e1)) {
                    bVar = null;
                }
                return (e1) bVar;
            }
        }

        private a() {
            super(b0.f8234a, C0126a.f8245c);
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }
}

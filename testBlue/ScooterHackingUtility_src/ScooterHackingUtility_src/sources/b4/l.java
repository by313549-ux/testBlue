package b4;

import f3.h;
import f3.j;
import g4.g;
import java.util.List;

/* loaded from: classes.dex */
public interface l {

    /* renamed from: b  reason: collision with root package name */
    public static final a f3850b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public static final l f3849a = new a.C0055a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: b4.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0055a implements l {
            @Override // b4.l
            public boolean a(int i8, List<c> list) {
                j.d(list, "requestHeaders");
                return true;
            }

            @Override // b4.l
            public boolean b(int i8, List<c> list, boolean z7) {
                j.d(list, "responseHeaders");
                return true;
            }

            @Override // b4.l
            public void c(int i8, b bVar) {
                j.d(bVar, "errorCode");
            }

            @Override // b4.l
            public boolean d(int i8, g gVar, int i9, boolean z7) {
                j.d(gVar, "source");
                gVar.skip(i9);
                return true;
            }
        }

        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    boolean a(int i8, List<c> list);

    boolean b(int i8, List<c> list, boolean z7);

    void c(int i8, b bVar);

    boolean d(int i8, g gVar, int i9, boolean z7);
}

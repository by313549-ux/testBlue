package k3;

import f3.j;
import java.util.Iterator;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends h {

    /* loaded from: classes.dex */
    public static final class a implements e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterator f7355a;

        public a(Iterator it) {
            this.f7355a = it;
        }

        @Override // k3.e
        public Iterator<T> iterator() {
            return this.f7355a;
        }
    }

    public static <T> e<T> a(Iterator<? extends T> it) {
        j.d(it, "$this$asSequence");
        return b(new a(it));
    }

    /* WARN: Multi-variable type inference failed */
    public static final <T> e<T> b(e<? extends T> eVar) {
        j.d(eVar, "$this$constrainOnce");
        return eVar instanceof a ? eVar : new a(eVar);
    }

    public static <T> e<T> c() {
        return d.f7354a;
    }
}

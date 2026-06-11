package no.nordicsemi.android.support.v18.scanner;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import no.nordicsemi.android.support.v18.scanner.b;
import no.nordicsemi.android.support.v18.scanner.b.a;

/* loaded from: classes.dex */
class p<W extends b.a> {

    /* renamed from: a  reason: collision with root package name */
    private final Set<W> f8794a = new HashSet();

    private void b() {
        LinkedList<b.a> linkedList = new LinkedList();
        for (W w7 : this.f8794a) {
            s3.a aVar = w7.f8753h;
            if ((aVar instanceof u) && ((u) aVar).e()) {
                linkedList.add(w7);
            }
        }
        for (b.a aVar2 : linkedList) {
            this.f8794a.remove(aVar2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a(W w7) {
        this.f8794a.add(w7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean c(s3.a aVar) {
        for (W w7 : this.f8794a) {
            s3.a aVar2 = w7.f8753h;
            if (aVar2 == aVar) {
                return true;
            }
            if ((aVar2 instanceof u) && ((u) aVar2).d() == aVar) {
                return true;
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f8794a.isEmpty();
    }

    /* INFO: Access modifiers changed from: package-private */
    public W e(s3.a aVar) {
        for (W w7 : this.f8794a) {
            s3.a aVar2 = w7.f8753h;
            if (aVar2 == aVar) {
                return w7;
            }
            if ((aVar2 instanceof u) && ((u) aVar2).d() == aVar) {
                this.f8794a.remove(w7);
                return w7;
            }
        }
        b();
        return null;
    }

    public Set<W> f() {
        return this.f8794a;
    }
}

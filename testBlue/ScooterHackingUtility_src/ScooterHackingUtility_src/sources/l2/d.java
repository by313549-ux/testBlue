package l2;

import java.util.HashSet;
import java.util.Iterator;
import q2.a;
import q2.b;
import q2.c;

/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static d f7552b;

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<q2.d> f7553a;

    private d() {
        HashSet<q2.d> hashSet = new HashSet<>();
        this.f7553a = hashSet;
        hashSet.add(new b());
        hashSet.add(new c());
        hashSet.add(new a());
    }

    public static d b() {
        if (f7552b == null) {
            f7552b = new d();
        }
        return f7552b;
    }

    public q2.d a(String str) {
        Iterator<q2.d> it = this.f7553a.iterator();
        while (it.hasNext()) {
            q2.d next = it.next();
            if (next.b().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public d c(q2.d dVar) {
        this.f7553a.add(dVar);
        return this;
    }
}

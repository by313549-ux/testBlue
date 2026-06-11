package m3;

import f3.j;
import java.util.Objects;
import kotlinx.coroutines.internal.l;
import kotlinx.coroutines.internal.n;

/* loaded from: classes.dex */
public final class w1 extends l implements g1 {
    public final String B(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        Object q8 = q();
        Objects.requireNonNull(q8, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        boolean z7 = true;
        for (n nVar = (n) q8; !j.a(nVar, this); nVar = nVar.r()) {
            if (nVar instanceof r1) {
                r1 r1Var = (r1) nVar;
                if (z7) {
                    z7 = false;
                } else {
                    sb.append(", ");
                }
                sb.append(r1Var);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // m3.g1
    public boolean a() {
        return true;
    }

    @Override // m3.g1
    public w1 h() {
        return this;
    }

    @Override // kotlinx.coroutines.internal.n
    public String toString() {
        return l0.c() ? B("Active") : super.toString();
    }
}

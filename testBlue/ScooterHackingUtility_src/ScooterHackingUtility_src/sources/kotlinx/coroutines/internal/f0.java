package kotlinx.coroutines.internal;

import f3.j;
import java.util.Objects;
import m3.b2;
import x2.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f7412a;

    /* renamed from: b  reason: collision with root package name */
    private final b2<Object>[] f7413b;

    /* renamed from: c  reason: collision with root package name */
    private int f7414c;

    /* renamed from: d  reason: collision with root package name */
    public final g f7415d;

    public f0(g gVar, int i8) {
        this.f7415d = gVar;
        this.f7412a = new Object[i8];
        this.f7413b = new b2[i8];
    }

    public final void a(b2<?> b2Var, Object obj) {
        Object[] objArr = this.f7412a;
        int i8 = this.f7414c;
        objArr[i8] = obj;
        b2<Object>[] b2VarArr = this.f7413b;
        this.f7414c = i8 + 1;
        Objects.requireNonNull(b2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        b2VarArr[i8] = b2Var;
    }

    public final void b(g gVar) {
        int length = this.f7413b.length;
        while (true) {
            length--;
            if (length >= 0) {
                b2<Object> b2Var = this.f7413b[length];
                j.b(b2Var);
                b2Var.w(gVar, this.f7412a[length]);
            } else {
                return;
            }
        }
    }
}

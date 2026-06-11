package m3;

import e3.l;
import f3.j;
import u2.r;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8330a;

    /* renamed from: b  reason: collision with root package name */
    public final l<Throwable, r> f8331b;

    /* WARN: Multi-variable type inference failed */
    public v(Object obj, l<? super Throwable, r> lVar) {
        this.f8330a = obj;
        this.f8331b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return j.a(this.f8330a, vVar.f8330a) && j.a(this.f8331b, vVar.f8331b);
    }

    public int hashCode() {
        Object obj = this.f8330a;
        int i8 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        l<Throwable, r> lVar = this.f8331b;
        if (lVar != null) {
            i8 = lVar.hashCode();
        }
        return hashCode + i8;
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f8330a + ", onCancellation=" + this.f8331b + ")";
    }
}

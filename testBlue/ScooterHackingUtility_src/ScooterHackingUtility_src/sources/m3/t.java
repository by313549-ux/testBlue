package m3;

import e3.l;
import f3.h;
import f3.j;
import u2.r;

/* loaded from: classes.dex */
final class t {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8311a;

    /* renamed from: b  reason: collision with root package name */
    public final g f8312b;

    /* renamed from: c  reason: collision with root package name */
    public final l<Throwable, r> f8313c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8314d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f8315e;

    /* WARN: Multi-variable type inference failed */
    public t(Object obj, g gVar, l<? super Throwable, r> lVar, Object obj2, Throwable th) {
        this.f8311a = obj;
        this.f8312b = gVar;
        this.f8313c = lVar;
        this.f8314d = obj2;
        this.f8315e = th;
    }

    public /* synthetic */ t(Object obj, g gVar, l lVar, Object obj2, Throwable th, int i8, h hVar) {
        this(obj, (i8 & 2) != 0 ? null : gVar, (i8 & 4) != 0 ? null : lVar, (i8 & 8) != 0 ? null : obj2, (i8 & 16) != 0 ? null : th);
    }

    /* WARN: Multi-variable type inference failed */
    public static /* synthetic */ t b(t tVar, Object obj, g gVar, l lVar, Object obj2, Throwable th, int i8, Object obj3) {
        if ((i8 & 1) != 0) {
            obj = tVar.f8311a;
        }
        if ((i8 & 2) != 0) {
            gVar = tVar.f8312b;
        }
        if ((i8 & 4) != 0) {
            lVar = tVar.f8313c;
        }
        if ((i8 & 8) != 0) {
            obj2 = tVar.f8314d;
        }
        if ((i8 & 16) != 0) {
            th = tVar.f8315e;
        }
        return tVar.a(obj, gVar, lVar, obj2, th);
    }

    public final t a(Object obj, g gVar, l<? super Throwable, r> lVar, Object obj2, Throwable th) {
        return new t(obj, gVar, lVar, obj2, th);
    }

    public final boolean c() {
        return this.f8315e != null;
    }

    public final void d(j<?> jVar, Throwable th) {
        g gVar = this.f8312b;
        if (gVar != null) {
            jVar.k(gVar, th);
        }
        l<Throwable, r> lVar = this.f8313c;
        if (lVar != null) {
            jVar.m(lVar, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return j.a(this.f8311a, tVar.f8311a) && j.a(this.f8312b, tVar.f8312b) && j.a(this.f8313c, tVar.f8313c) && j.a(this.f8314d, tVar.f8314d) && j.a(this.f8315e, tVar.f8315e);
    }

    public int hashCode() {
        Object obj = this.f8311a;
        int i8 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        g gVar = this.f8312b;
        int hashCode2 = (hashCode + (gVar != null ? gVar.hashCode() : 0)) * 31;
        l<Throwable, r> lVar = this.f8313c;
        int hashCode3 = (hashCode2 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        Object obj2 = this.f8314d;
        int hashCode4 = (hashCode3 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Throwable th = this.f8315e;
        if (th != null) {
            i8 = th.hashCode();
        }
        return hashCode4 + i8;
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f8311a + ", cancelHandler=" + this.f8312b + ", onCancellation=" + this.f8313c + ", idempotentResume=" + this.f8314d + ", cancelCause=" + this.f8315e + ")";
    }
}

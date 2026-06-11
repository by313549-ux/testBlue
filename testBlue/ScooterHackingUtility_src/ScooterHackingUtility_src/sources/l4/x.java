package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class x extends s implements q1 {

    /* renamed from: a  reason: collision with root package name */
    int f7679a;

    /* renamed from: c  reason: collision with root package name */
    boolean f7680c = false;

    /* renamed from: d  reason: collision with root package name */
    boolean f7681d;

    /* renamed from: e  reason: collision with root package name */
    e f7682e;

    public x(boolean z7, int i8, e eVar) {
        this.f7681d = true;
        this.f7682e = null;
        if (eVar instanceof d) {
            this.f7681d = true;
        } else {
            this.f7681d = z7;
        }
        this.f7679a = i8;
        if (!this.f7681d) {
            boolean z8 = eVar.c() instanceof v;
        }
        this.f7682e = eVar;
    }

    public static x m(Object obj) {
        if (obj == null || (obj instanceof x)) {
            return (x) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return m(s.i((byte[]) obj));
            } catch (IOException e8) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e8.getMessage());
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
    }

    @Override // l4.q1
    public s a() {
        return c();
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof x)) {
            return false;
        }
        x xVar = (x) sVar;
        if (this.f7679a != xVar.f7679a || this.f7680c != xVar.f7680c || this.f7681d != xVar.f7681d) {
            return false;
        }
        e eVar = this.f7682e;
        return eVar == null ? xVar.f7682e == null : eVar.c().equals(xVar.f7682e.c());
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        int i8 = this.f7679a;
        e eVar = this.f7682e;
        return eVar != null ? i8 ^ eVar.hashCode() : i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s k() {
        return new f1(this.f7681d, this.f7679a, this.f7682e);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s l() {
        return new o1(this.f7681d, this.f7679a, this.f7682e);
    }

    public s n() {
        e eVar = this.f7682e;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public int o() {
        return this.f7679a;
    }

    public boolean p() {
        return this.f7681d;
    }

    public String toString() {
        return "[" + this.f7679a + "]" + this.f7682e;
    }
}

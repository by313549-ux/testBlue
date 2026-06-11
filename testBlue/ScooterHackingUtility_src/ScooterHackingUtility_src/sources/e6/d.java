package e6;

import java.math.BigInteger;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d implements f {

    /* renamed from: a  reason: collision with root package name */
    protected final a f6403a;

    /* renamed from: b  reason: collision with root package name */
    protected final e f6404b;

    /* INFO: Access modifiers changed from: package-private */
    public d(a aVar, e eVar) {
        this.f6403a = aVar;
        this.f6404b = eVar;
    }

    @Override // e6.f
    public e a() {
        return this.f6404b;
    }

    @Override // e6.a
    public int b() {
        return this.f6403a.b() * this.f6404b.b();
    }

    @Override // e6.a
    public BigInteger c() {
        return this.f6403a.c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f6403a.equals(dVar.f6403a) && this.f6404b.equals(dVar.f6404b);
    }

    public int hashCode() {
        return this.f6403a.hashCode() ^ v6.d.a(this.f6404b.hashCode(), 16);
    }
}

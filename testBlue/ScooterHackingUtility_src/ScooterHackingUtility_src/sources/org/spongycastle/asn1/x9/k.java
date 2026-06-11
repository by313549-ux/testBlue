package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import l4.a1;
import l4.f;
import l4.m;
import l4.n;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class k extends m implements m {

    /* renamed from: a  reason: collision with root package name */
    private n f9110a;

    /* renamed from: c  reason: collision with root package name */
    private s f9111c;

    public k(int i8, int i9) {
        this(i8, i9, 0, 0);
    }

    public k(int i8, int i9, int i10, int i11) {
        this.f9110a = m.f9133s;
        f fVar = new f();
        fVar.a(new l4.k(i8));
        if (i10 == 0) {
            if (i11 == 0) {
                fVar.a(m.f9137u);
                fVar.a(new l4.k(i9));
            } else {
                throw new IllegalArgumentException("inconsistent k values");
            }
        } else if (i10 <= i9 || i11 <= i10) {
            throw new IllegalArgumentException("inconsistent k values");
        } else {
            fVar.a(m.f9139v);
            f fVar2 = new f();
            fVar2.a(new l4.k(i9));
            fVar2.a(new l4.k(i10));
            fVar2.a(new l4.k(i11));
            fVar.a(new a1(fVar2));
        }
        this.f9111c = new a1(fVar);
    }

    public k(BigInteger bigInteger) {
        this.f9110a = m.f9131r;
        this.f9111c = new l4.k(bigInteger);
    }

    private k(t tVar) {
        this.f9110a = n.r(tVar.o(0));
        this.f9111c = tVar.o(1).c();
    }

    public static k g(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f9110a);
        fVar.a(this.f9111c);
        return new a1(fVar);
    }

    public n f() {
        return this.f9110a;
    }

    public s h() {
        return this.f9111c;
    }
}

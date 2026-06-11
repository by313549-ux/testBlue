package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.n0;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: a  reason: collision with root package name */
    private n0 f9066a;

    /* renamed from: c  reason: collision with root package name */
    private k f9067c;

    private c(t tVar) {
        if (tVar.size() == 2) {
            this.f9066a = n0.s(tVar.o(0));
            this.f9067c = k.m(tVar.o(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
    }

    public static c f(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f9066a);
        fVar.a(this.f9067c);
        return new a1(fVar);
    }

    public BigInteger g() {
        return this.f9067c.n();
    }

    public byte[] h() {
        return this.f9066a.o();
    }
}

package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import java.util.Enumeration;
import l4.a1;
import l4.e;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class a extends m {

    /* renamed from: a  reason: collision with root package name */
    private final k f9061a;

    /* renamed from: c  reason: collision with root package name */
    private final k f9062c;

    /* renamed from: d  reason: collision with root package name */
    private final k f9063d;

    /* renamed from: e  reason: collision with root package name */
    private final k f9064e;

    /* renamed from: g  reason: collision with root package name */
    private final c f9065g;

    private a(t tVar) {
        if (tVar.size() < 3 || tVar.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
        }
        Enumeration p8 = tVar.p();
        this.f9061a = k.m(p8.nextElement());
        this.f9062c = k.m(p8.nextElement());
        this.f9063d = k.m(p8.nextElement());
        e i8 = i(p8);
        if (i8 == null || !(i8 instanceof k)) {
            this.f9064e = null;
        } else {
            this.f9064e = k.m(i8);
            i8 = i(p8);
        }
        if (i8 != null) {
            this.f9065g = c.f(i8.c());
        } else {
            this.f9065g = null;
        }
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.m(obj));
        }
        return null;
    }

    private static e i(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (e) enumeration.nextElement();
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f9061a);
        fVar.a(this.f9062c);
        fVar.a(this.f9063d);
        k kVar = this.f9064e;
        if (kVar != null) {
            fVar.a(kVar);
        }
        c cVar = this.f9065g;
        if (cVar != null) {
            fVar.a(cVar);
        }
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f9062c.n();
    }

    public BigInteger h() {
        k kVar = this.f9064e;
        if (kVar == null) {
            return null;
        }
        return kVar.n();
    }

    public BigInteger j() {
        return this.f9061a.n();
    }

    public BigInteger k() {
        return this.f9063d.n();
    }

    public c l() {
        return this.f9065g;
    }
}

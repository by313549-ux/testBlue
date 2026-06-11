package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import l4.m;
import l4.o;
import l4.s;
import l4.w0;
import z5.e;

/* loaded from: classes.dex */
public class j extends m {

    /* renamed from: c  reason: collision with root package name */
    private static l f9108c = new l();

    /* renamed from: a  reason: collision with root package name */
    protected e f9109a;

    public j(int i8, int i9, int i10, int i11, o oVar) {
        this(new e.a(i8, i9, i10, i11, new BigInteger(1, oVar.o())));
    }

    public j(BigInteger bigInteger, o oVar) {
        this(new e.b(bigInteger, new BigInteger(1, oVar.o())));
    }

    public j(e eVar) {
        this.f9109a = eVar;
    }

    @Override // l4.m, l4.e
    public s c() {
        return new w0(f9108c.c(this.f9109a.t(), f9108c.b(this.f9109a)));
    }

    public e f() {
        return this.f9109a;
    }
}

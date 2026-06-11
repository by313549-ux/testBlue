package org.spongycastle.asn1.x9;

import l4.m;
import l4.o;
import l4.s;
import l4.w0;
import v6.a;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public class i extends m {

    /* renamed from: a  reason: collision with root package name */
    private final o f9105a;

    /* renamed from: c  reason: collision with root package name */
    private d f9106c;

    /* renamed from: d  reason: collision with root package name */
    private g f9107d;

    public i(d dVar, o oVar) {
        this(dVar, oVar.o());
    }

    public i(d dVar, byte[] bArr) {
        this.f9106c = dVar;
        this.f9105a = new w0(a.e(bArr));
    }

    public i(g gVar) {
        this(gVar, false);
    }

    public i(g gVar, boolean z7) {
        this.f9107d = gVar.y();
        this.f9105a = new w0(gVar.l(z7));
    }

    @Override // l4.m, l4.e
    public s c() {
        return this.f9105a;
    }

    public synchronized g f() {
        if (this.f9107d == null) {
            this.f9107d = this.f9106c.j(this.f9105a.o()).y();
        }
        return this.f9107d;
    }
}

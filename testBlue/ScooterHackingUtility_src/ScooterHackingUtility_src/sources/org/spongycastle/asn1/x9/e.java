package org.spongycastle.asn1.x9;

import l4.d;
import l4.l;
import l4.m;
import l4.n;
import l4.s;

/* loaded from: classes.dex */
public class e extends m implements d {

    /* renamed from: a  reason: collision with root package name */
    private s f9094a;

    public e(l lVar) {
        this.f9094a = null;
        this.f9094a = lVar;
    }

    public e(n nVar) {
        this.f9094a = null;
        this.f9094a = nVar;
    }

    public e(s sVar) {
        this.f9094a = null;
        this.f9094a = sVar;
    }

    public e(g gVar) {
        this.f9094a = null;
        this.f9094a = gVar.c();
    }

    public static e f(Object obj) {
        if (obj == null || (obj instanceof e)) {
            return (e) obj;
        }
        if (obj instanceof s) {
            return new e((s) obj);
        }
        if (obj instanceof byte[]) {
            try {
                return new e(s.i((byte[]) obj));
            } catch (Exception e8) {
                throw new IllegalArgumentException("unable to parse encoded data: " + e8.getMessage());
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
    }

    @Override // l4.m, l4.e
    public s c() {
        return this.f9094a;
    }

    public s g() {
        return this.f9094a;
    }

    public boolean h() {
        return this.f9094a instanceof l;
    }

    public boolean i() {
        return this.f9094a instanceof n;
    }
}

package l4;

import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class o0 extends s {

    /* renamed from: a  reason: collision with root package name */
    private n f7639a;

    /* renamed from: c  reason: collision with root package name */
    private k f7640c;

    /* renamed from: d  reason: collision with root package name */
    private s f7641d;

    /* renamed from: e  reason: collision with root package name */
    private int f7642e;

    /* renamed from: g  reason: collision with root package name */
    private s f7643g;

    public o0(f fVar) {
        int i8 = 0;
        s m8 = m(fVar, 0);
        if (m8 instanceof n) {
            this.f7639a = (n) m8;
            m8 = m(fVar, 1);
            i8 = 1;
        }
        if (m8 instanceof k) {
            this.f7640c = (k) m8;
            i8++;
            m8 = m(fVar, i8);
        }
        if (!(m8 instanceof x)) {
            this.f7641d = m8;
            i8++;
            m8 = m(fVar, i8);
        }
        if (fVar.c() != i8 + 1) {
            throw new IllegalArgumentException("input vector too large");
        } else if (m8 instanceof x) {
            x xVar = (x) m8;
            n(xVar.o());
            this.f7643g = xVar.n();
        } else {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
    }

    private s m(f fVar, int i8) {
        if (fVar.c() > i8) {
            return fVar.b(i8).c();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    private void n(int i8) {
        if (i8 < 0 || i8 > 2) {
            throw new IllegalArgumentException("invalid encoding value: " + i8);
        }
        this.f7642e = i8;
    }

    @Override // l4.s
    boolean f(s sVar) {
        s sVar2;
        k kVar;
        n nVar;
        if (!(sVar instanceof o0)) {
            return false;
        }
        if (this == sVar) {
            return true;
        }
        o0 o0Var = (o0) sVar;
        n nVar2 = this.f7639a;
        if (nVar2 != null && ((nVar = o0Var.f7639a) == null || !nVar.equals(nVar2))) {
            return false;
        }
        k kVar2 = this.f7640c;
        if (kVar2 != null && ((kVar = o0Var.f7640c) == null || !kVar.equals(kVar2))) {
            return false;
        }
        s sVar3 = this.f7641d;
        if (sVar3 == null || ((sVar2 = o0Var.f7641d) != null && sVar2.equals(sVar3))) {
            return this.f7643g.equals(o0Var.f7643g);
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        n nVar = this.f7639a;
        if (nVar != null) {
            byteArrayOutputStream.write(nVar.e("DER"));
        }
        k kVar = this.f7640c;
        if (kVar != null) {
            byteArrayOutputStream.write(kVar.e("DER"));
        }
        s sVar = this.f7641d;
        if (sVar != null) {
            byteArrayOutputStream.write(sVar.e("DER"));
        }
        byteArrayOutputStream.write(new f1(true, this.f7642e, this.f7643g).e("DER"));
        qVar.f(32, 8, byteArrayOutputStream.toByteArray());
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return d().length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        n nVar = this.f7639a;
        int hashCode = nVar != null ? nVar.hashCode() : 0;
        k kVar = this.f7640c;
        if (kVar != null) {
            hashCode ^= kVar.hashCode();
        }
        s sVar = this.f7641d;
        if (sVar != null) {
            hashCode ^= sVar.hashCode();
        }
        return hashCode ^ this.f7643g.hashCode();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return true;
    }
}

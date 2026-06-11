package l4;

/* loaded from: classes.dex */
public abstract class a extends s {

    /* renamed from: a  reason: collision with root package name */
    protected final boolean f7583a;

    /* renamed from: c  reason: collision with root package name */
    protected final int f7584c;

    /* renamed from: d  reason: collision with root package name */
    protected final byte[] f7585d;

    /* INFO: Access modifiers changed from: package-private */
    public a(boolean z7, int i8, byte[] bArr) {
        this.f7583a = z7;
        this.f7584c = i8;
        this.f7585d = v6.a.e(bArr);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof a)) {
            return false;
        }
        a aVar = (a) sVar;
        return this.f7583a == aVar.f7583a && this.f7584c == aVar.f7584c && v6.a.a(this.f7585d, aVar.f7585d);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.f(this.f7583a ? 96 : 64, this.f7584c, this.f7585d);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.b(this.f7584c) + w1.a(this.f7585d.length) + this.f7585d.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        boolean z7 = this.f7583a;
        return ((z7 ? 1 : 0) ^ this.f7584c) ^ v6.a.w(this.f7585d);
    }

    @Override // l4.s
    public boolean j() {
        return this.f7583a;
    }

    public int m() {
        return this.f7584c;
    }
}

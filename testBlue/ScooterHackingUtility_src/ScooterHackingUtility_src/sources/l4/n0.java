package l4;

/* loaded from: classes.dex */
public class n0 extends b {
    public n0(e eVar) {
        super(eVar.c().e("DER"), 0);
    }

    public n0(byte[] bArr) {
        this(bArr, 0);
    }

    public n0(byte[] bArr, int i8) {
        super(bArr, i8);
    }

    public static n0 s(Object obj) {
        if (obj == null || (obj instanceof n0)) {
            return (n0) obj;
        }
        if (obj instanceof k1) {
            k1 k1Var = (k1) obj;
            return new n0(k1Var.f7590a, k1Var.f7591c);
        } else if (obj instanceof byte[]) {
            try {
                return (n0) s.i((byte[]) obj);
            } catch (Exception e8) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e8.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        byte[] m8 = b.m(this.f7590a, this.f7591c);
        int length = m8.length + 1;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) q();
        System.arraycopy(m8, 0, bArr, 1, length - 1);
        qVar.g(3, bArr);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7590a.length + 1) + 1 + this.f7590a.length + 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }
}

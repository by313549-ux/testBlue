package l4;

/* loaded from: classes.dex */
public class k1 extends b {
    public k1(byte[] bArr, int i8) {
        super(bArr, i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        byte[] bArr = this.f7590a;
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        bArr2[0] = (byte) q();
        System.arraycopy(bArr, 0, bArr2, 1, length - 1);
        qVar.g(3, bArr2);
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

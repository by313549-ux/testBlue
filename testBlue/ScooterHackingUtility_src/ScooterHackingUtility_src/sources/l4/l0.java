package l4;

import w6.d;

/* loaded from: classes.dex */
public class l0 extends a {
    /* INFO: Access modifiers changed from: package-private */
    public l0(boolean z7, int i8, byte[] bArr) {
        super(z7, i8, bArr);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.a, l4.s
    public void g(q qVar) {
        qVar.f(this.f7583a ? 96 : 64, this.f7584c, this.f7585d);
    }

    public String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        if (j()) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(m()));
        stringBuffer.append("]");
        if (this.f7585d != null) {
            stringBuffer.append(" #");
            str = d.d(this.f7585d);
        } else {
            str = " #null";
        }
        stringBuffer.append(str);
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}

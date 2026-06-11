package l4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import v6.a;

/* loaded from: classes.dex */
public class h1 extends s {

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f7615c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7616a;

    public h1(byte[] bArr) {
        this.f7616a = a.e(bArr);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof h1)) {
            return false;
        }
        return a.a(this.f7616a, ((h1) sVar).f7616a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(28, m());
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7616a.length) + 1 + this.f7616a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7616a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public byte[] m() {
        return a.e(this.f7616a);
    }

    public String n() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new q(byteArrayOutputStream).j(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i8 = 0; i8 != byteArray.length; i8++) {
                char[] cArr = f7615c;
                stringBuffer.append(cArr[(byteArray[i8] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i8] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException unused) {
            throw new r("internal error encoding BitString");
        }
    }

    public String toString() {
        return n();
    }
}

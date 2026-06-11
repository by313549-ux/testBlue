package l4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* loaded from: classes.dex */
public class c0 extends o {

    /* renamed from: c  reason: collision with root package name */
    private o[] f7600c;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Enumeration {

        /* renamed from: a  reason: collision with root package name */
        int f7601a = 0;

        a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f7601a < c0.this.f7600c.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            o[] oVarArr = c0.this.f7600c;
            int i8 = this.f7601a;
            this.f7601a = i8 + 1;
            return oVarArr[i8];
        }
    }

    public c0(byte[] bArr) {
        super(bArr);
    }

    public c0(o[] oVarArr) {
        super(t(oVarArr));
        this.f7600c = oVarArr;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static c0 q(t tVar) {
        o[] oVarArr = new o[tVar.size()];
        Enumeration p8 = tVar.p();
        int i8 = 0;
        while (p8.hasMoreElements()) {
            i8++;
            oVarArr[i8] = (o) p8.nextElement();
        }
        return new c0(oVarArr);
    }

    private Vector r() {
        Vector vector = new Vector();
        int i8 = 0;
        while (true) {
            byte[] bArr = this.f7638a;
            if (i8 >= bArr.length) {
                return vector;
            }
            int i9 = i8 + 1000;
            int length = (i9 > bArr.length ? bArr.length : i9) - i8;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i8, bArr2, 0, length);
            vector.addElement(new w0(bArr2));
            i8 = i9;
        }
    }

    private static byte[] t(o[] oVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i8 = 0; i8 != oVarArr.length; i8++) {
            try {
                byteArrayOutputStream.write(((w0) oVarArr[i8]).o());
            } catch (IOException e8) {
                throw new IllegalArgumentException("exception converting octets " + e8.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(oVarArr[i8].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // l4.s
    public void g(q qVar) {
        qVar.c(36);
        qVar.c(128);
        Enumeration s8 = s();
        while (s8.hasMoreElements()) {
            qVar.j((e) s8.nextElement());
        }
        qVar.c(0);
        qVar.c(0);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        Enumeration s8 = s();
        int i8 = 0;
        while (s8.hasMoreElements()) {
            i8 += ((e) s8.nextElement()).c().h();
        }
        return i8 + 2 + 2;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return true;
    }

    @Override // l4.o
    public byte[] o() {
        return this.f7638a;
    }

    public Enumeration s() {
        return this.f7600c == null ? r().elements() : new a();
    }
}

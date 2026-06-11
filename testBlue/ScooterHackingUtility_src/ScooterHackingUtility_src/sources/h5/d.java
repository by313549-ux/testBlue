package h5;

import java.util.Vector;
import v6.a;

/* loaded from: classes.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    private Vector f6871a;

    private void c(int i8) {
        int size = this.f6871a.size();
        if (size <= i8) {
            int[] iArr = (int[]) this.f6871a.elementAt(size - 1);
            do {
                iArr = a.g(iArr);
                c.f(iArr, iArr);
                this.f6871a.addElement(iArr);
                size++;
            } while (size <= i8);
        }
    }

    @Override // h5.a
    public void a(byte[] bArr) {
        int[] c8 = c.c(bArr);
        Vector vector = this.f6871a;
        if (vector == null || !a.c(c8, (int[]) vector.elementAt(0))) {
            Vector vector2 = new Vector(8);
            this.f6871a = vector2;
            vector2.addElement(c8);
        }
    }

    @Override // h5.a
    public void b(long j8, byte[] bArr) {
        int[] i8 = c.i();
        int i9 = 0;
        while (j8 > 0) {
            if ((1 & j8) != 0) {
                c(i9);
                c.f(i8, (int[]) this.f6871a.elementAt(i9));
            }
            i9++;
            j8 >>>= 1;
        }
        c.a(i8, bArr);
    }
}

package u6;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private b f10530a;

    /* renamed from: b  reason: collision with root package name */
    private int f10531b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f10532c;

    public i(b bVar, int i8) {
        this.f10530a = bVar;
        this.f10531b = i8;
        int[] iArr = new int[i8 + 1];
        this.f10532c = iArr;
        iArr[i8] = 1;
    }

    public i(b bVar, byte[] bArr) {
        this.f10530a = bVar;
        int i8 = 8;
        int i9 = 1;
        while (bVar.d() > i8) {
            i9++;
            i8 += 8;
        }
        if (bArr.length % i9 == 0) {
            this.f10532c = new int[bArr.length / i9];
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr = this.f10532c;
                if (i10 < iArr.length) {
                    for (int i12 = 0; i12 < i8; i12 += 8) {
                        int[] iArr2 = this.f10532c;
                        i11++;
                        iArr2[i10] = ((bArr[i11] & 255) << i12) ^ iArr2[i10];
                    }
                    if (this.f10530a.g(this.f10532c[i10])) {
                        i10++;
                    } else {
                        throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                    }
                } else if (iArr.length == 1 || iArr[iArr.length - 1] != 0) {
                    d();
                    return;
                } else {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
            }
        } else {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
    }

    public i(b bVar, int[] iArr) {
        this.f10530a = bVar;
        this.f10532c = q(iArr);
        d();
    }

    public i(i iVar) {
        this.f10530a = iVar.f10530a;
        this.f10531b = iVar.f10531b;
        this.f10532c = d.a(iVar.f10532c);
    }

    private int[] a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.f10530a.a(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    private static int c(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    private void d() {
        int length = this.f10532c.length;
        do {
            this.f10531b = length - 1;
            length = this.f10531b;
            if (length < 0) {
                return;
            }
        } while (this.f10532c[length] == 0);
    }

    private static int i(int[] iArr) {
        int c8 = c(iArr);
        if (c8 == -1) {
            return 0;
        }
        return iArr[c8];
    }

    private static boolean j(int[] iArr, int[] iArr2) {
        int c8 = c(iArr);
        if (c8 != c(iArr2)) {
            return false;
        }
        for (int i8 = 0; i8 <= c8; i8++) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    private int[] l(int[] iArr, int[] iArr2) {
        int c8 = c(iArr2);
        if (c8 != -1) {
            int length = iArr.length;
            int[] iArr3 = new int[length];
            int f8 = this.f10530a.f(i(iArr2));
            System.arraycopy(iArr, 0, iArr3, 0, length);
            while (c8 <= c(iArr3)) {
                iArr3 = a(o(p(iArr2, c(iArr3) - c8), this.f10530a.h(i(iArr3), f8)), iArr3);
            }
            return iArr3;
        }
        throw new ArithmeticException("Division by zero");
    }

    private int[] o(int[] iArr, int i8) {
        int c8 = c(iArr);
        if (c8 == -1 || i8 == 0) {
            return new int[1];
        }
        if (i8 == 1) {
            return d.a(iArr);
        }
        int[] iArr2 = new int[c8 + 1];
        while (c8 >= 0) {
            iArr2[c8] = this.f10530a.h(iArr[c8], i8);
            c8--;
        }
        return iArr2;
    }

    private static int[] p(int[] iArr, int i8) {
        int c8 = c(iArr);
        if (c8 == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[c8 + i8 + 1];
        System.arraycopy(iArr, 0, iArr2, i8, c8 + 1);
        return iArr2;
    }

    private static int[] q(int[] iArr) {
        int c8 = c(iArr);
        if (c8 == -1) {
            return new int[1];
        }
        int i8 = c8 + 1;
        if (iArr.length == i8) {
            return d.a(iArr);
        }
        int[] iArr2 = new int[i8];
        System.arraycopy(iArr, 0, iArr2, 0, i8);
        return iArr2;
    }

    public void b(i iVar) {
        this.f10532c = a(this.f10532c, iVar.f10532c);
        d();
    }

    public int e(int i8) {
        int[] iArr = this.f10532c;
        int i9 = this.f10531b;
        int i10 = iArr[i9];
        for (int i11 = i9 - 1; i11 >= 0; i11--) {
            i10 = this.f10530a.h(i10, i8) ^ this.f10532c[i11];
        }
        return i10;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f10530a.equals(iVar.f10530a) && this.f10531b == iVar.f10531b && j(this.f10532c, iVar.f10532c)) {
                return true;
            }
        }
        return false;
    }

    public int f(int i8) {
        if (i8 < 0 || i8 > this.f10531b) {
            return 0;
        }
        return this.f10532c[i8];
    }

    public int g() {
        int[] iArr = this.f10532c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public byte[] h() {
        int i8 = 8;
        int i9 = 1;
        while (this.f10530a.d() > i8) {
            i9++;
            i8 += 8;
        }
        byte[] bArr = new byte[this.f10532c.length * i9];
        int i10 = 0;
        for (int i11 = 0; i11 < this.f10532c.length; i11++) {
            for (int i12 = 0; i12 < i8; i12 += 8) {
                i10++;
                bArr[i10] = (byte) (this.f10532c[i11] >>> i12);
            }
        }
        return bArr;
    }

    public int hashCode() {
        int hashCode = this.f10530a.hashCode();
        int i8 = 0;
        while (true) {
            int[] iArr = this.f10532c;
            if (i8 >= iArr.length) {
                return hashCode;
            }
            hashCode = (hashCode * 31) + iArr[i8];
            i8++;
        }
    }

    public i k(i iVar) {
        return new i(this.f10530a, l(this.f10532c, iVar.f10532c));
    }

    public void m(int i8) {
        if (this.f10530a.g(i8)) {
            this.f10532c = o(this.f10532c, i8);
            d();
            return;
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public i n(int i8) {
        if (this.f10530a.g(i8)) {
            return new i(this.f10530a, o(this.f10532c, i8));
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public String toString() {
        String str = " Polynomial over " + this.f10530a.toString() + ": \n";
        for (int i8 = 0; i8 < this.f10532c.length; i8++) {
            str = str + this.f10530a.b(this.f10532c[i8]) + "Y^" + i8 + "+";
        }
        return str + ";";
    }
}

package u6;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f10518a;

    /* renamed from: b  reason: collision with root package name */
    private int f10519b;

    public b(byte[] bArr) {
        this.f10518a = 0;
        if (bArr.length == 4) {
            int d8 = f.d(bArr);
            this.f10519b = d8;
            if (j.c(d8)) {
                this.f10518a = j.a(this.f10519b);
                return;
            }
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        throw new IllegalArgumentException("byte array is not an encoded finite field");
    }

    private static String i(int i8) {
        if (i8 == 0) {
            return "0";
        }
        String str = ((byte) (i8 & 1)) == 1 ? "1" : "";
        int i9 = i8 >>> 1;
        int i10 = 1;
        while (i9 != 0) {
            if (((byte) (i9 & 1)) == 1) {
                str = str + "+x^" + i10;
            }
            i9 >>>= 1;
            i10++;
        }
        return str;
    }

    public int a(int i8, int i9) {
        return i8 ^ i9;
    }

    public String b(int i8) {
        String str;
        StringBuilder sb;
        String str2 = "";
        for (int i9 = 0; i9 < this.f10518a; i9++) {
            if ((((byte) i8) & 1) == 0) {
                sb = new StringBuilder();
                str = "0";
            } else {
                sb = new StringBuilder();
                str = "1";
            }
            sb.append(str);
            sb.append(str2);
            str2 = sb.toString();
            i8 >>>= 1;
        }
        return str2;
    }

    public int c(int i8, int i9) {
        if (i9 == 0) {
            return 1;
        }
        if (i8 == 0) {
            return 0;
        }
        if (i8 == 1) {
            return 1;
        }
        if (i9 < 0) {
            i8 = f(i8);
            i9 = -i9;
        }
        int i10 = 1;
        while (i9 != 0) {
            if ((i9 & 1) == 1) {
                i10 = h(i10, i8);
            }
            i8 = h(i8, i8);
            i9 >>>= 1;
        }
        return i10;
    }

    public int d() {
        return this.f10518a;
    }

    public byte[] e() {
        return f.c(this.f10519b);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (this.f10518a == bVar.f10518a && this.f10519b == bVar.f10519b) {
                return true;
            }
        }
        return false;
    }

    public int f(int i8) {
        return c(i8, (1 << this.f10518a) - 2);
    }

    public boolean g(int i8) {
        int i9 = this.f10518a;
        return i9 == 31 ? i8 >= 0 : i8 >= 0 && i8 < (1 << i9);
    }

    public int h(int i8, int i9) {
        return j.d(i8, i9, this.f10519b);
    }

    public int hashCode() {
        return this.f10519b;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.f10518a + ") = GF(2)[X]/<" + i(this.f10519b) + "> ";
    }
}

package u6;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private int[] f10529a;

    public h(byte[] bArr) {
        if (bArr.length > 4) {
            int e8 = f.e(bArr, 0);
            int a8 = e.a(e8 - 1);
            if (bArr.length == (e8 * a8) + 4) {
                this.f10529a = new int[e8];
                for (int i8 = 0; i8 < e8; i8++) {
                    this.f10529a[i8] = f.f(bArr, (i8 * a8) + 4, a8);
                }
                if (!b(this.f10529a)) {
                    throw new IllegalArgumentException("invalid encoding");
                }
                return;
            }
            throw new IllegalArgumentException("invalid encoding");
        }
        throw new IllegalArgumentException("invalid encoding");
    }

    private boolean b(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i8 = 0; i8 < length; i8++) {
            if (iArr[i8] < 0 || iArr[i8] >= length || zArr[iArr[i8]]) {
                return false;
            }
            zArr[iArr[i8]] = true;
        }
        return true;
    }

    public byte[] a() {
        int length = this.f10529a.length;
        int a8 = e.a(length - 1);
        byte[] bArr = new byte[(length * a8) + 4];
        f.a(length, bArr, 0);
        for (int i8 = 0; i8 < length; i8++) {
            f.b(this.f10529a[i8], bArr, (i8 * a8) + 4, a8);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return d.b(this.f10529a, ((h) obj).f10529a);
    }

    public int hashCode() {
        return this.f10529a.hashCode();
    }

    public String toString() {
        String str = "[" + this.f10529a[0];
        for (int i8 = 1; i8 < this.f10529a.length; i8++) {
            str = str + ", " + this.f10529a[i8];
        }
        return str + "]";
    }
}

package u6;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class a extends g {

    /* renamed from: c  reason: collision with root package name */
    private int[][] f10516c;

    /* renamed from: d  reason: collision with root package name */
    private int f10517d;

    public a(int i8, int[][] iArr) {
        if (iArr[0].length == ((i8 + 31) >> 5)) {
            this.f10528b = i8;
            this.f10527a = iArr.length;
            this.f10517d = iArr[0].length;
            int i9 = i8 & 31;
            int i10 = i9 == 0 ? -1 : (1 << i9) - 1;
            for (int i11 = 0; i11 < this.f10527a; i11++) {
                int[] iArr2 = iArr[i11];
                int i12 = this.f10517d - 1;
                iArr2[i12] = iArr2[i12] & i10;
            }
            this.f10516c = iArr;
            return;
        }
        throw new ArithmeticException("Int array does not match given number of columns.");
    }

    public a(a aVar) {
        this.f10528b = aVar.a();
        this.f10527a = aVar.b();
        this.f10517d = aVar.f10517d;
        this.f10516c = new int[aVar.f10516c.length];
        int i8 = 0;
        while (true) {
            int[][] iArr = this.f10516c;
            if (i8 < iArr.length) {
                iArr[i8] = d.a(aVar.f10516c[i8]);
                i8++;
            } else {
                return;
            }
        }
    }

    public a(byte[] bArr) {
        if (bArr.length >= 9) {
            this.f10527a = f.e(bArr, 0);
            int e8 = f.e(bArr, 4);
            this.f10528b = e8;
            int i8 = this.f10527a;
            int i9 = ((e8 + 7) >>> 3) * i8;
            if (i8 > 0) {
                int i10 = 8;
                if (i9 == bArr.length - 8) {
                    int i11 = (e8 + 31) >>> 5;
                    this.f10517d = i11;
                    this.f10516c = (int[][]) Array.newInstance(int.class, i8, i11);
                    int i12 = this.f10528b;
                    int i13 = i12 >> 5;
                    int i14 = i12 & 31;
                    for (int i15 = 0; i15 < this.f10527a; i15++) {
                        int i16 = 0;
                        while (i16 < i13) {
                            this.f10516c[i15][i16] = f.e(bArr, i10);
                            i16++;
                            i10 += 4;
                        }
                        for (int i17 = 0; i17 < i14; i17 += 8) {
                            int[] iArr = this.f10516c[i15];
                            i10++;
                            iArr[i13] = ((bArr[i10] & 255) << i17) ^ iArr[i13];
                        }
                    }
                    return;
                }
            }
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }

    public byte[] c() {
        int i8 = this.f10527a;
        int i9 = 8;
        byte[] bArr = new byte[(((this.f10528b + 7) >>> 3) * i8) + 8];
        f.a(i8, bArr, 0);
        f.a(this.f10528b, bArr, 4);
        int i10 = this.f10528b;
        int i11 = i10 >>> 5;
        int i12 = i10 & 31;
        for (int i13 = 0; i13 < this.f10527a; i13++) {
            int i14 = 0;
            while (i14 < i11) {
                f.a(this.f10516c[i13][i14], bArr, i9);
                i14++;
                i9 += 4;
            }
            for (int i15 = 0; i15 < i12; i15 += 8) {
                i9++;
                bArr[i9] = (byte) ((this.f10516c[i13][i11] >>> i15) & 255);
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!(this.f10527a == aVar.f10527a && this.f10528b == aVar.f10528b && this.f10517d == aVar.f10517d)) {
            return false;
        }
        for (int i8 = 0; i8 < this.f10527a; i8++) {
            if (!d.b(this.f10516c[i8], aVar.f10516c[i8])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i8 = (((this.f10527a * 31) + this.f10528b) * 31) + this.f10517d;
        for (int i9 = 0; i9 < this.f10527a; i9++) {
            i8 = (i8 * 31) + this.f10516c[i9].hashCode();
        }
        return i8;
    }

    public String toString() {
        int i8 = this.f10528b & 31;
        int i9 = this.f10517d;
        if (i8 != 0) {
            i9--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f10527a; i10++) {
            stringBuffer.append(i10 + ": ");
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = this.f10516c[i10][i11];
                for (int i13 = 0; i13 < 32; i13++) {
                    if (((i12 >>> i13) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i14 = this.f10516c[i10][this.f10517d - 1];
            for (int i15 = 0; i15 < i8; i15++) {
                if (((i14 >>> i15) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }
}

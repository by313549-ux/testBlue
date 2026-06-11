package f3;

import java.util.NoSuchElementException;
import v2.j;

/* loaded from: classes.dex */
final class a extends j {

    /* renamed from: a  reason: collision with root package name */
    private int f6513a;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f6514c;

    public a(byte[] bArr) {
        j.d(bArr, "array");
        this.f6514c = bArr;
    }

    @Override // v2.j
    public byte b() {
        try {
            byte[] bArr = this.f6514c;
            int i8 = this.f6513a;
            this.f6513a = i8 + 1;
            return bArr[i8];
        } catch (ArrayIndexOutOfBoundsException e8) {
            this.f6513a--;
            throw new NoSuchElementException(e8.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6513a < this.f6514c.length;
    }
}

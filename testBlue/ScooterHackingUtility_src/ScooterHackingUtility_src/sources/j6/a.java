package j6;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f7220a;

    /* renamed from: b  reason: collision with root package name */
    private int f7221b;

    /* renamed from: c  reason: collision with root package name */
    private int f7222c;

    /* renamed from: d  reason: collision with root package name */
    private short[][][] f7223d;

    /* renamed from: e  reason: collision with root package name */
    private short[][][] f7224e;

    /* renamed from: f  reason: collision with root package name */
    private short[][] f7225f;

    /* renamed from: g  reason: collision with root package name */
    private short[] f7226g;

    public a(byte b8, byte b9, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i8 = b8 & 255;
        this.f7220a = i8;
        int i9 = b9 & 255;
        this.f7221b = i9;
        this.f7222c = i9 - i8;
        this.f7223d = sArr;
        this.f7224e = sArr2;
        this.f7225f = sArr3;
        this.f7226g = sArr4;
    }

    public short[][][] a() {
        return this.f7223d;
    }

    public short[][][] b() {
        return this.f7224e;
    }

    public short[] c() {
        return this.f7226g;
    }

    public short[][] d() {
        return this.f7225f;
    }

    public int e() {
        return this.f7222c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7220a == aVar.f() && this.f7221b == aVar.g() && this.f7222c == aVar.e() && k6.a.k(this.f7223d, aVar.a()) && k6.a.k(this.f7224e, aVar.b()) && k6.a.j(this.f7225f, aVar.d()) && k6.a.i(this.f7226g, aVar.c());
    }

    public int f() {
        return this.f7220a;
    }

    public int g() {
        return this.f7221b;
    }

    public int hashCode() {
        return (((((((((((this.f7220a * 37) + this.f7221b) * 37) + this.f7222c) * 37) + v6.a.D(this.f7223d)) * 37) + v6.a.D(this.f7224e)) * 37) + v6.a.C(this.f7225f)) * 37) + v6.a.B(this.f7226g);
    }
}

package b7;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private String f3929a;

    /* renamed from: b  reason: collision with root package name */
    private String f3930b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3931c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3932d;

    /* renamed from: e  reason: collision with root package name */
    private int f3933e;

    /* renamed from: f  reason: collision with root package name */
    private String f3934f;

    /* WARN: Removed duplicated region for block: B:37:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m(byte[] r8) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.m.<init>(byte[]):void");
    }

    private int a(byte[] bArr, byte[] bArr2) {
        for (int i8 = 0; i8 <= bArr.length - bArr2.length; i8++) {
            int i9 = 0;
            while (i9 < bArr2.length && bArr[i8 + i9] == bArr2[i9]) {
                i9++;
            }
            if (i9 == bArr2.length) {
                return i8 + bArr2.length;
            }
        }
        return -1;
    }

    public String b() {
        return this.f3934f;
    }

    public int c() {
        return this.f3933e;
    }

    public String d() {
        return this.f3929a;
    }

    public String e() {
        return this.f3930b;
    }

    public boolean f() {
        return this.f3931c;
    }

    public boolean g() {
        return this.f3932d;
    }
}

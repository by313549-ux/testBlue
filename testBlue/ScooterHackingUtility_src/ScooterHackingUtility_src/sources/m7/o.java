package m7;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public boolean f8508a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f8509b;

    /* renamed from: c  reason: collision with root package name */
    private String f8510c;

    /* renamed from: d  reason: collision with root package name */
    private String f8511d;

    /* renamed from: e  reason: collision with root package name */
    private String f8512e;

    /* renamed from: f  reason: collision with root package name */
    public byte[] f8513f;

    /* renamed from: g  reason: collision with root package name */
    public byte[] f8514g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f8515h;

    /* renamed from: i  reason: collision with root package name */
    public String f8516i;

    /* renamed from: j  reason: collision with root package name */
    private final char[] f8517j = "0123456789ABCDEF".toCharArray();

    /* WARN: Code restructure failed: missing block: B:43:0x0114, code lost:
        if (a(r8.digest()).toLowerCase().equals(r6.f8510c) == false) goto L_0x0116;
     */
    /* WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
        if (a(r8.digest()).toLowerCase().equals(r6.f8511d) == false) goto L_0x0141;
     */
    /* WARN: Code restructure failed: missing block: B:59:0x0166, code lost:
        if (a(r8.digest()).toLowerCase().equals(r6.f8512e) == false) goto L_0x0168;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o(java.util.zip.ZipInputStream r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m7.o.<init>(java.util.zip.ZipInputStream, java.lang.String):void");
    }

    public String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i8 = 0; i8 < bArr.length; i8++) {
            int i9 = bArr[i8] & 255;
            int i10 = i8 * 2;
            char[] cArr2 = this.f8517j;
            cArr[i10] = cArr2[i9 >>> 4];
            cArr[i10 + 1] = cArr2[i9 & 15];
        }
        return new String(cArr);
    }
}

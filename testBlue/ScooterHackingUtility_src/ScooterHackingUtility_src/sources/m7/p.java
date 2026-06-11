package m7;

import java.io.InputStream;

/* loaded from: classes.dex */
public class p extends InputStream {

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f8518n = new int[256];

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f8519p;

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f8520a;

    /* renamed from: c  reason: collision with root package name */
    private final String f8521c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f8522d = new int[3];

    /* renamed from: e  reason: collision with root package name */
    private b f8523e = b.SIGNATURE;

    /* renamed from: g  reason: collision with root package name */
    private int f8524g;

    /* renamed from: h  reason: collision with root package name */
    private int f8525h;

    /* renamed from: j  reason: collision with root package name */
    private int f8526j;

    /* renamed from: l  reason: collision with root package name */
    private int f8527l;

    /* renamed from: m  reason: collision with root package name */
    private int f8528m;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8529a;

        static {
            int[] iArr = new int[b.values().length];
            f8529a = iArr;
            try {
                iArr[b.SIGNATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8529a[b.FLAGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8529a[b.COMPRESSED_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8529a[b.FN_LENGTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8529a[b.EF_LENGTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8529a[b.HEADER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8529a[b.DATA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8529a[b.TAIL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes.dex */
    private enum b {
        SIGNATURE,
        FLAGS,
        COMPRESSED_SIZE,
        FN_LENGTH,
        EF_LENGTH,
        HEADER,
        DATA,
        TAIL
    }

    static {
        for (int i8 = 0; i8 < 256; i8++) {
            int i9 = i8;
            for (int i10 = 0; i10 < 8; i10++) {
                int i11 = i9 & 1;
                i9 >>>= 1;
                if (i11 == 1) {
                    i9 ^= -306674912;
                }
            }
            f8518n[i8] = i9;
        }
        f8519p = new int[]{80, 75, 3, 4};
    }

    public p(InputStream inputStream, String str) {
        this.f8520a = inputStream;
        this.f8521c = str;
    }

    private int a(int i8, byte b8) {
        return f8518n[(i8 ^ b8) & 255] ^ (i8 >>> 8);
    }

    private byte e() {
        int i8 = this.f8522d[2] | 2;
        return (byte) ((i8 * (i8 ^ 1)) >>> 8);
    }

    private void g(String str) {
        int[] iArr = this.f8522d;
        iArr[0] = 305419896;
        iArr[1] = 591751049;
        iArr[2] = 878082192;
        for (int i8 = 0; i8 < str.length(); i8++) {
            h((byte) (str.charAt(i8) & 255));
        }
    }

    private void h(byte b8) {
        int[] iArr = this.f8522d;
        iArr[0] = a(iArr[0], b8);
        int[] iArr2 = this.f8522d;
        iArr2[1] = iArr2[1] + (iArr2[0] & 255);
        iArr2[1] = (iArr2[1] * 134775813) + 1;
        iArr2[2] = a(iArr2[2], (byte) (iArr2[1] >> 24));
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f8520a.close();
        super.close();
    }

    @Override // java.io.InputStream
    public int read() {
        int i8;
        b bVar;
        int read = this.f8520a.read();
        int i9 = this.f8524g;
        if (i9 == 0) {
            switch (a.f8529a[this.f8523e.ordinal()]) {
                case 1:
                    int[] iArr = f8519p;
                    int i10 = this.f8527l;
                    if (read != iArr[i10]) {
                        bVar = b.TAIL;
                    } else {
                        int i11 = i10 + 1;
                        this.f8527l = i11;
                        if (i11 >= iArr.length) {
                            this.f8524g = 2;
                            bVar = b.FLAGS;
                        }
                    }
                    this.f8523e = bVar;
                    break;
                case 2:
                    if ((read & 1) == 0) {
                        throw new IllegalStateException("bruh");
                    } else if ((read & 64) == 64) {
                        throw new IllegalStateException("bruh");
                    } else if ((read & 8) != 8) {
                        read--;
                        this.f8525h = 0;
                        this.f8527l = 0;
                        this.f8528m = 12;
                        this.f8523e = b.COMPRESSED_SIZE;
                        i8 = 11;
                        break;
                    } else {
                        throw new IllegalStateException("bruh");
                    }
                case 3:
                    int i12 = this.f8525h;
                    int i13 = this.f8527l;
                    this.f8525h = i12 + (read << (i13 * 8));
                    read -= this.f8528m;
                    if (read < 0) {
                        this.f8528m = 1;
                        read += 256;
                    } else {
                        this.f8528m = 0;
                    }
                    int i14 = i13 + 1;
                    this.f8527l = i14;
                    if (i14 > 3) {
                        this.f8527l = 0;
                        this.f8526j = 0;
                        this.f8523e = b.FN_LENGTH;
                        i8 = 4;
                        break;
                    }
                    break;
                case 4:
                case 5:
                    int i15 = this.f8526j;
                    int i16 = this.f8527l;
                    i8 = i15 + (read << (i16 * 8));
                    this.f8526j = i8;
                    if (i16 == 1) {
                        this.f8527l = 0;
                        if (this.f8523e == b.FN_LENGTH) {
                            bVar = b.EF_LENGTH;
                            this.f8523e = bVar;
                            break;
                        } else {
                            this.f8523e = b.HEADER;
                            break;
                        }
                    } else {
                        this.f8527l = 1;
                        break;
                    }
                case 6:
                    g(this.f8521c);
                    for (int i17 = 0; i17 < 12; i17++) {
                        h((byte) (read ^ e()));
                        read = this.f8520a.read();
                    }
                    this.f8525h -= 12;
                    this.f8523e = b.DATA;
                case 7:
                    read = (read ^ e()) & 255;
                    h((byte) read);
                    int i18 = this.f8525h - 1;
                    this.f8525h = i18;
                    if (i18 == 0) {
                        this.f8527l = 0;
                        bVar = b.SIGNATURE;
                        this.f8523e = bVar;
                        break;
                    }
                    break;
            }
            return read;
        }
        i8 = i9 - 1;
        this.f8524g = i8;
        return read;
    }
}

package l4;

import java.io.EOFException;
import java.io.InputStream;
import x6.a;

/* loaded from: classes.dex */
class p1 extends u1 {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f7646g = new byte[0];

    /* renamed from: d  reason: collision with root package name */
    private final int f7647d;

    /* renamed from: e  reason: collision with root package name */
    private int f7648e;

    /* INFO: Access modifiers changed from: package-private */
    public p1(InputStream inputStream, int i8) {
        super(inputStream, i8);
        if (i8 >= 0) {
            this.f7647d = i8;
            this.f7648e = i8;
            if (i8 == 0) {
                e(true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("negative lengths not allowed");
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.u1
    public int a() {
        return this.f7648e;
    }

    /* INFO: Access modifiers changed from: package-private */
    public byte[] g() {
        int i8 = this.f7648e;
        if (i8 == 0) {
            return f7646g;
        }
        byte[] bArr = new byte[i8];
        int c8 = i8 - a.c(this.f7668a, bArr);
        this.f7648e = c8;
        if (c8 == 0) {
            e(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f7647d + " object truncated by " + this.f7648e);
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f7648e == 0) {
            return -1;
        }
        int read = this.f7668a.read();
        if (read >= 0) {
            int i8 = this.f7648e - 1;
            this.f7648e = i8;
            if (i8 == 0) {
                e(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f7647d + " object truncated by " + this.f7648e);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) {
        int i10 = this.f7648e;
        if (i10 == 0) {
            return -1;
        }
        int read = this.f7668a.read(bArr, i8, Math.min(i9, i10));
        if (read >= 0) {
            int i11 = this.f7648e - read;
            this.f7648e = i11;
            if (i11 == 0) {
                e(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f7647d + " object truncated by " + this.f7648e);
    }
}

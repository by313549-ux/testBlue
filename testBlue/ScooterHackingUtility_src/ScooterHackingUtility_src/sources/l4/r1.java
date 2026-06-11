package l4;

import java.io.EOFException;
import java.io.InputStream;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class r1 extends u1 {

    /* renamed from: d  reason: collision with root package name */
    private int f7656d;

    /* renamed from: e  reason: collision with root package name */
    private int f7657e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f7658g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7659h = true;

    /* INFO: Access modifiers changed from: package-private */
    public r1(InputStream inputStream, int i8) {
        super(inputStream, i8);
        this.f7656d = inputStream.read();
        int read = inputStream.read();
        this.f7657e = read;
        if (read >= 0) {
            g();
            return;
        }
        throw new EOFException();
    }

    private boolean g() {
        if (!this.f7658g && this.f7659h && this.f7656d == 0 && this.f7657e == 0) {
            this.f7658g = true;
            e(true);
        }
        return this.f7658g;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(boolean z7) {
        this.f7659h = z7;
        g();
    }

    @Override // java.io.InputStream
    public int read() {
        if (g()) {
            return -1;
        }
        int read = this.f7668a.read();
        if (read >= 0) {
            int i8 = this.f7656d;
            this.f7656d = this.f7657e;
            this.f7657e = read;
            return i8;
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) {
        if (this.f7659h || i9 < 3) {
            return super.read(bArr, i8, i9);
        }
        if (this.f7658g) {
            return -1;
        }
        int read = this.f7668a.read(bArr, i8 + 2, i9 - 2);
        if (read >= 0) {
            bArr[i8] = (byte) this.f7656d;
            bArr[i8 + 1] = (byte) this.f7657e;
            this.f7656d = this.f7668a.read();
            int read2 = this.f7668a.read();
            this.f7657e = read2;
            if (read2 >= 0) {
                return read + 2;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }
}

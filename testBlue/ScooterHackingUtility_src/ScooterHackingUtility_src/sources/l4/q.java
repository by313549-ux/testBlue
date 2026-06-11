package l4;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f7649a;

    /* loaded from: classes.dex */
    private class a extends q {

        /* renamed from: b  reason: collision with root package name */
        private boolean f7650b = true;

        public a(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // l4.q
        public void c(int i8) {
            if (this.f7650b) {
                this.f7650b = false;
            } else {
                q.super.c(i8);
            }
        }
    }

    public q(OutputStream outputStream) {
        this.f7649a = outputStream;
    }

    /* INFO: Access modifiers changed from: package-private */
    public q a() {
        return new y0(this.f7649a);
    }

    /* INFO: Access modifiers changed from: package-private */
    public q b() {
        return new l1(this.f7649a);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(int i8) {
        this.f7649a.write(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(byte[] bArr) {
        this.f7649a.write(bArr);
    }

    void e(byte[] bArr, int i8, int i9) {
        this.f7649a.write(bArr, i8, i9);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(int i8, int i9, byte[] bArr) {
        k(i8, i9);
        i(bArr.length);
        d(bArr);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(int i8, byte[] bArr) {
        c(i8);
        i(bArr.length);
        d(bArr);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(s sVar) {
        if (sVar != null) {
            sVar.g(new a(this.f7649a));
            return;
        }
        throw new IOException("null object detected");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(int i8) {
        if (i8 > 127) {
            int i9 = i8;
            int i10 = 1;
            while (true) {
                i9 >>>= 8;
                if (i9 == 0) {
                    break;
                }
                i10++;
            }
            c((byte) (i10 | 128));
            for (int i11 = (i10 - 1) * 8; i11 >= 0; i11 -= 8) {
                c((byte) (i8 >> i11));
            }
            return;
        }
        c((byte) i8);
    }

    public void j(e eVar) {
        if (eVar != null) {
            eVar.c().g(this);
            return;
        }
        throw new IOException("null object detected");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(int i8, int i9) {
        if (i9 < 31) {
            c(i8 | i9);
            return;
        }
        c(i8 | 31);
        if (i9 < 128) {
            c(i9);
            return;
        }
        byte[] bArr = new byte[5];
        int i10 = 4;
        bArr[4] = (byte) (i9 & 127);
        do {
            i9 >>= 7;
            i10--;
            bArr[i10] = (byte) ((i9 & 127) | 128);
        } while (i9 > 127);
        e(bArr, i10, 5 - i10);
    }
}

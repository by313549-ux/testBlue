package l4;

import java.io.InputStream;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k0 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final w f7627a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7628c = true;

    /* renamed from: d  reason: collision with root package name */
    private InputStream f7629d;

    /* INFO: Access modifiers changed from: package-private */
    public k0(w wVar) {
        this.f7627a = wVar;
    }

    @Override // java.io.InputStream
    public int read() {
        p pVar;
        if (this.f7629d == null) {
            if (!this.f7628c || (pVar = (p) this.f7627a.b()) == null) {
                return -1;
            }
            this.f7628c = false;
            this.f7629d = pVar.b();
        }
        while (true) {
            int read = this.f7629d.read();
            if (read >= 0) {
                return read;
            }
            p pVar2 = (p) this.f7627a.b();
            if (pVar2 == null) {
                this.f7629d = null;
                return -1;
            }
            this.f7629d = pVar2.b();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) {
        p pVar;
        int i10 = 0;
        if (this.f7629d == null) {
            if (!this.f7628c || (pVar = (p) this.f7627a.b()) == null) {
                return -1;
            }
            this.f7628c = false;
            this.f7629d = pVar.b();
        }
        while (true) {
            int read = this.f7629d.read(bArr, i8 + i10, i9 - i10);
            if (read >= 0) {
                i10 += read;
                if (i10 == i9) {
                    return i10;
                }
            } else {
                p pVar2 = (p) this.f7627a.b();
                if (pVar2 == null) {
                    this.f7629d = null;
                    if (i10 < 1) {
                        return -1;
                    }
                    return i10;
                }
                this.f7629d = pVar2.b();
            }
        }
    }
}

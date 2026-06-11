package g4;

import f3.j;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class t implements f {

    /* renamed from: a  reason: collision with root package name */
    public final e f6694a = new e();

    /* renamed from: c  reason: collision with root package name */
    public boolean f6695c;

    /* renamed from: d  reason: collision with root package name */
    public final y f6696d;

    public t(y yVar) {
        j.d(yVar, "sink");
        this.f6696d = yVar;
    }

    @Override // g4.f
    public f A(String str) {
        j.d(str, "string");
        if (!this.f6695c) {
            this.f6694a.A(str);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f
    public f B(long j8) {
        if (!this.f6695c) {
            this.f6694a.B(j8);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.y
    public void D(e eVar, long j8) {
        j.d(eVar, "source");
        if (!this.f6695c) {
            this.f6694a.D(eVar, j8);
            a();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f
    public f G(int i8) {
        if (!this.f6695c) {
            this.f6694a.G(i8);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    public f a() {
        if (!this.f6695c) {
            long h8 = this.f6694a.h();
            if (h8 > 0) {
                this.f6696d.D(this.f6694a, h8);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f
    public e b() {
        return this.f6694a;
    }

    @Override // g4.y
    public b0 c() {
        return this.f6696d.c();
    }

    @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f6695c) {
            Throwable th = null;
            try {
                if (this.f6694a.T() > 0) {
                    y yVar = this.f6696d;
                    e eVar = this.f6694a;
                    yVar.D(eVar, eVar.T());
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f6696d.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f6695c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // g4.f
    public f d(byte[] bArr) {
        j.d(bArr, "source");
        if (!this.f6695c) {
            this.f6694a.d(bArr);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f
    public f f(byte[] bArr, int i8, int i9) {
        j.d(bArr, "source");
        if (!this.f6695c) {
            this.f6694a.f(bArr, i8, i9);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f, g4.y, java.io.Flushable
    public void flush() {
        if (!this.f6695c) {
            if (this.f6694a.T() > 0) {
                y yVar = this.f6696d;
                e eVar = this.f6694a;
                yVar.D(eVar, eVar.T());
            }
            this.f6696d.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f
    public f i(long j8) {
        if (!this.f6695c) {
            this.f6694a.i(j8);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f6695c;
    }

    @Override // g4.f
    public f p(int i8) {
        if (!this.f6695c) {
            this.f6694a.p(i8);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.f
    public f s(int i8) {
        if (!this.f6695c) {
            this.f6694a.s(i8);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        return "buffer(" + this.f6696d + ')';
    }

    @Override // g4.f
    public f v(h hVar) {
        j.d(hVar, "byteString");
        if (!this.f6695c) {
            this.f6694a.v(hVar);
            return a();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        j.d(byteBuffer, "source");
        if (!this.f6695c) {
            int write = this.f6694a.write(byteBuffer);
            a();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }
}

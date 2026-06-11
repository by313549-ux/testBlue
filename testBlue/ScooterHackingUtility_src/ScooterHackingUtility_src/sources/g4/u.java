package g4;

import f3.j;
import h4.a;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import l3.b;

/* loaded from: classes.dex */
public final class u implements g {

    /* renamed from: a  reason: collision with root package name */
    public final e f6697a = new e();

    /* renamed from: c  reason: collision with root package name */
    public boolean f6698c;

    /* renamed from: d  reason: collision with root package name */
    public final a0 f6699d;

    public u(a0 a0Var) {
        j.d(a0Var, "source");
        this.f6699d = a0Var;
    }

    @Override // g4.g
    public boolean E() {
        if (!this.f6698c) {
            return this.f6697a.E() && this.f6699d.q(this.f6697a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.g
    public byte[] I(long j8) {
        z(j8);
        return this.f6697a.I(j8);
    }

    @Override // g4.g
    public long K() {
        byte m8;
        int a8;
        int a9;
        z(1L);
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            if (!j(i9)) {
                break;
            }
            m8 = this.f6697a.m(i8);
            if ((m8 < ((byte) 48) || m8 > ((byte) 57)) && ((m8 < ((byte) 97) || m8 > ((byte) 102)) && (m8 < ((byte) 65) || m8 > ((byte) 70)))) {
                break;
            }
            i8 = i9;
        }
        if (i8 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            a8 = b.a(16);
            a9 = b.a(a8);
            String num = Integer.toString(m8, a9);
            j.c(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(num);
            throw new NumberFormatException(sb.toString());
        }
        return this.f6697a.K();
    }

    @Override // g4.g
    public String L(Charset charset) {
        j.d(charset, "charset");
        this.f6697a.a0(this.f6699d);
        return this.f6697a.L(charset);
    }

    @Override // g4.g
    public byte M() {
        z(1L);
        return this.f6697a.M();
    }

    public long a(byte b8) {
        return e(b8, 0L, Long.MAX_VALUE);
    }

    @Override // g4.g, g4.f
    public e b() {
        return this.f6697a;
    }

    @Override // g4.a0
    public b0 c() {
        return this.f6699d.c();
    }

    @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f6698c) {
            this.f6698c = true;
            this.f6699d.close();
            this.f6697a.a();
        }
    }

    public long e(byte b8, long j8, long j9) {
        boolean z7 = true;
        if (!this.f6698c) {
            if (0 > j8 || j9 < j8) {
                z7 = false;
            }
            if (z7) {
                while (j8 < j9) {
                    long t8 = this.f6697a.t(b8, j8, j9);
                    if (t8 != -1) {
                        return t8;
                    }
                    long T = this.f6697a.T();
                    if (T >= j9 || this.f6699d.q(this.f6697a, 8192) == -1) {
                        return -1L;
                    }
                    j8 = Math.max(j8, T);
                }
                return -1L;
            }
            throw new IllegalArgumentException(("fromIndex=" + j8 + " toIndex=" + j9).toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    public int g() {
        z(4L);
        return this.f6697a.N();
    }

    public short h() {
        z(2L);
        return this.f6697a.O();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f6698c;
    }

    public boolean j(long j8) {
        if (!(j8 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        } else if (!this.f6698c) {
            while (this.f6697a.T() < j8) {
                if (this.f6699d.q(this.f6697a, 8192) == -1) {
                    return false;
                }
            }
            return true;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // g4.g
    public h l(long j8) {
        z(j8);
        return this.f6697a.l(j8);
    }

    @Override // g4.g
    public String n(long j8) {
        if (j8 >= 0) {
            long j9 = j8 == Long.MAX_VALUE ? Long.MAX_VALUE : j8 + 1;
            byte b8 = (byte) 10;
            long e8 = e(b8, 0L, j9);
            if (e8 != -1) {
                return a.b(this.f6697a, e8);
            }
            if (j9 < Long.MAX_VALUE && j(j9) && this.f6697a.m(j9 - 1) == ((byte) 13) && j(1 + j9) && this.f6697a.m(j9) == b8) {
                return a.b(this.f6697a, j9);
            }
            e eVar = new e();
            e eVar2 = this.f6697a;
            eVar2.k(eVar, 0L, Math.min(32, eVar2.T()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f6697a.T(), j8) + " content=" + eVar.H().l() + "…");
        }
        throw new IllegalArgumentException(("limit < 0: " + j8).toString());
    }

    @Override // g4.g
    public short o() {
        z(2L);
        return this.f6697a.o();
    }

    @Override // g4.a0
    public long q(e eVar, long j8) {
        j.d(eVar, "sink");
        if (!(j8 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        } else if (!(true ^ this.f6698c)) {
            throw new IllegalStateException("closed".toString());
        } else if (this.f6697a.T() == 0 && this.f6699d.q(this.f6697a, 8192) == -1) {
            return -1L;
        } else {
            return this.f6697a.q(eVar, Math.min(j8, this.f6697a.T()));
        }
    }

    @Override // g4.g
    public int r() {
        z(4L);
        return this.f6697a.r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        j.d(byteBuffer, "sink");
        if (this.f6697a.T() == 0 && this.f6699d.q(this.f6697a, 8192) == -1) {
            return -1;
        }
        return this.f6697a.read(byteBuffer);
    }

    @Override // g4.g
    public void skip(long j8) {
        if (!this.f6698c) {
            while (j8 > 0) {
                if (this.f6697a.T() == 0 && this.f6699d.q(this.f6697a, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j8, this.f6697a.T());
                this.f6697a.skip(min);
                j8 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        return "buffer(" + this.f6699d + ')';
    }

    @Override // g4.g
    public int u(r rVar) {
        j.d(rVar, "options");
        if (!this.f6698c) {
            while (true) {
                int c8 = a.c(this.f6697a, rVar, true);
                if (c8 == -2) {
                    if (this.f6699d.q(this.f6697a, 8192) == -1) {
                        break;
                    }
                } else if (c8 != -1) {
                    this.f6697a.skip(rVar.d()[c8].y());
                    return c8;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // g4.g
    public String x() {
        return n(Long.MAX_VALUE);
    }

    @Override // g4.g
    public byte[] y() {
        this.f6697a.a0(this.f6699d);
        return this.f6697a.y();
    }

    @Override // g4.g
    public void z(long j8) {
        if (!j(j8)) {
            throw new EOFException();
        }
    }
}

package g4;

import f3.j;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class l implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte f6677a;

    /* renamed from: c  reason: collision with root package name */
    private final u f6678c;

    /* renamed from: d  reason: collision with root package name */
    private final Inflater f6679d;

    /* renamed from: e  reason: collision with root package name */
    private final m f6680e;

    /* renamed from: g  reason: collision with root package name */
    private final CRC32 f6681g = new CRC32();

    public l(a0 a0Var) {
        j.d(a0Var, "source");
        u uVar = new u(a0Var);
        this.f6678c = uVar;
        Inflater inflater = new Inflater(true);
        this.f6679d = inflater;
        this.f6680e = new m(uVar, inflater);
    }

    private final void a(String str, int i8, int i9) {
        if (i9 != i8) {
            String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i9), Integer.valueOf(i8)}, 3));
            j.c(format, "java.lang.String.format(this, *args)");
            throw new IOException(format);
        }
    }

    private final void e() {
        this.f6678c.z(10L);
        byte m8 = this.f6678c.f6697a.m(3L);
        boolean z7 = true;
        boolean z8 = ((m8 >> 1) & 1) == 1;
        if (z8) {
            h(this.f6678c.f6697a, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f6678c.o());
        this.f6678c.skip(8L);
        if (((m8 >> 2) & 1) == 1) {
            this.f6678c.z(2L);
            if (z8) {
                h(this.f6678c.f6697a, 0L, 2L);
            }
            long O = this.f6678c.f6697a.O();
            this.f6678c.z(O);
            if (z8) {
                h(this.f6678c.f6697a, 0L, O);
            }
            this.f6678c.skip(O);
        }
        if (((m8 >> 3) & 1) == 1) {
            long a8 = this.f6678c.a((byte) 0);
            if (a8 != -1) {
                if (z8) {
                    h(this.f6678c.f6697a, 0L, a8 + 1);
                }
                this.f6678c.skip(a8 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((m8 >> 4) & 1) != 1) {
            z7 = false;
        }
        if (z7) {
            long a9 = this.f6678c.a((byte) 0);
            if (a9 != -1) {
                if (z8) {
                    h(this.f6678c.f6697a, 0L, a9 + 1);
                }
                this.f6678c.skip(a9 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z8) {
            a("FHCRC", this.f6678c.h(), (short) this.f6681g.getValue());
            this.f6681g.reset();
        }
    }

    private final void g() {
        a("CRC", this.f6678c.g(), (int) this.f6681g.getValue());
        a("ISIZE", this.f6678c.g(), (int) this.f6679d.getBytesWritten());
    }

    private final void h(e eVar, long j8, long j9) {
        int i8;
        v vVar = eVar.f6667a;
        while (true) {
            j.b(vVar);
            int i9 = vVar.f6703c;
            int i10 = vVar.f6702b;
            if (j8 >= i9 - i10) {
                j8 -= i9 - i10;
                vVar = vVar.f6706f;
            }
        }
        while (j9 > 0) {
            int min = (int) Math.min(vVar.f6703c - i8, j9);
            this.f6681g.update(vVar.f6701a, (int) (vVar.f6702b + j8), min);
            j9 -= min;
            vVar = vVar.f6706f;
            j.b(vVar);
            j8 = 0;
        }
    }

    @Override // g4.a0
    public b0 c() {
        return this.f6678c.c();
    }

    @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6680e.close();
    }

    @Override // g4.a0
    public long q(e eVar, long j8) {
        j.d(eVar, "sink");
        int i8 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        } else if (i8 == 0) {
            return 0L;
        } else {
            if (this.f6677a == 0) {
                e();
                this.f6677a = (byte) 1;
            }
            if (this.f6677a == 1) {
                long T = eVar.T();
                long q8 = this.f6680e.q(eVar, j8);
                if (q8 != -1) {
                    h(eVar, T, q8);
                    return q8;
                }
                this.f6677a = (byte) 2;
            }
            if (this.f6677a == 2) {
                g();
                this.f6677a = (byte) 3;
                if (!this.f6678c.E()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }
}

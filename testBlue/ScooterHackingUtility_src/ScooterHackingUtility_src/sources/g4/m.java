package g4;

import f3.j;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class m implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private int f6682a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6683c;

    /* renamed from: d  reason: collision with root package name */
    private final g f6684d;

    /* renamed from: e  reason: collision with root package name */
    private final Inflater f6685e;

    public m(g gVar, Inflater inflater) {
        j.d(gVar, "source");
        j.d(inflater, "inflater");
        this.f6684d = gVar;
        this.f6685e = inflater;
    }

    private final void g() {
        int i8 = this.f6682a;
        if (i8 != 0) {
            int remaining = i8 - this.f6685e.getRemaining();
            this.f6682a -= remaining;
            this.f6684d.skip(remaining);
        }
    }

    public final long a(e eVar, long j8) {
        j.d(eVar, "sink");
        int i8 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        } else if (!(!this.f6683c)) {
            throw new IllegalStateException("closed".toString());
        } else if (i8 == 0) {
            return 0L;
        } else {
            try {
                v W = eVar.W(1);
                int min = (int) Math.min(j8, 8192 - W.f6703c);
                e();
                int inflate = this.f6685e.inflate(W.f6701a, W.f6703c, min);
                g();
                if (inflate > 0) {
                    W.f6703c += inflate;
                    long j9 = inflate;
                    eVar.S(eVar.T() + j9);
                    return j9;
                }
                if (W.f6702b == W.f6703c) {
                    eVar.f6667a = W.b();
                    w.b(W);
                }
                return 0L;
            } catch (DataFormatException e8) {
                throw new IOException(e8);
            }
        }
    }

    @Override // g4.a0
    public b0 c() {
        return this.f6684d.c();
    }

    @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f6683c) {
            this.f6685e.end();
            this.f6683c = true;
            this.f6684d.close();
        }
    }

    public final boolean e() {
        if (!this.f6685e.needsInput()) {
            return false;
        }
        if (this.f6684d.E()) {
            return true;
        }
        v vVar = this.f6684d.b().f6667a;
        j.b(vVar);
        int i8 = vVar.f6703c;
        int i9 = vVar.f6702b;
        int i10 = i8 - i9;
        this.f6682a = i10;
        this.f6685e.setInput(vVar.f6701a, i9, i10);
        return false;
    }

    @Override // g4.a0
    public long q(e eVar, long j8) {
        j.d(eVar, "sink");
        do {
            long a8 = a(eVar, j8);
            if (a8 > 0) {
                return a8;
            }
            if (this.f6685e.finished() || this.f6685e.needsDictionary()) {
                return -1L;
            }
        } while (!this.f6684d.E());
        throw new EOFException("source exhausted prematurely");
    }
}

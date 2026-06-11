package b4;

import b4.d;
import f3.h;
import g4.e;
import g4.f;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import u3.b;

/* loaded from: classes.dex */
public final class j implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final e f3836a;

    /* renamed from: c  reason: collision with root package name */
    private int f3837c = 16384;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3838d;

    /* renamed from: e  reason: collision with root package name */
    private final d.b f3839e;

    /* renamed from: g  reason: collision with root package name */
    private final f f3840g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f3841h;

    /* renamed from: l  reason: collision with root package name */
    public static final a f3835l = new a(null);

    /* renamed from: j  reason: collision with root package name */
    private static final Logger f3834j = Logger.getLogger(e.class.getName());

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public j(f fVar, boolean z7) {
        f3.j.d(fVar, "sink");
        this.f3840g = fVar;
        this.f3841h = z7;
        e eVar = new e();
        this.f3836a = eVar;
        this.f3839e = new d.b(0, false, eVar, 3, null);
    }

    private final void N(int i8, long j8) {
        while (j8 > 0) {
            long min = Math.min(this.f3837c, j8);
            j8 -= min;
            j(i8, (int) min, 9, j8 == 0 ? 4 : 0);
            this.f3840g.D(this.f3836a, min);
        }
    }

    public final synchronized void C(int i8, int i9, List<c> list) {
        f3.j.d(list, "requestHeaders");
        if (!this.f3838d) {
            this.f3839e.g(list);
            long T = this.f3836a.T();
            int min = (int) Math.min(this.f3837c - 4, T);
            int i10 = min + 4;
            long j8 = min;
            int i11 = (T > j8 ? 1 : (T == j8 ? 0 : -1));
            j(i8, i10, 5, i11 == 0 ? 4 : 0);
            this.f3840g.s(i9 & Integer.MAX_VALUE);
            this.f3840g.D(this.f3836a, j8);
            if (i11 > 0) {
                N(i8, T - j8);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void F(int i8, b bVar) {
        f3.j.d(bVar, "errorCode");
        if (!this.f3838d) {
            if (bVar.a() != -1) {
                j(i8, 4, 3, 0);
                this.f3840g.s(bVar.a());
                this.f3840g.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void H(m mVar) {
        f3.j.d(mVar, "settings");
        if (!this.f3838d) {
            int i8 = 0;
            j(0, mVar.i() * 6, 4, 0);
            while (i8 < 10) {
                if (mVar.f(i8)) {
                    this.f3840g.p(i8 != 4 ? i8 != 7 ? i8 : 4 : 3);
                    this.f3840g.s(mVar.a(i8));
                }
                i8++;
            }
            this.f3840g.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void J(int i8, long j8) {
        if (!this.f3838d) {
            if (j8 != 0 && j8 <= 2147483647L) {
                j(i8, 4, 8, 0);
                this.f3840g.s((int) j8);
                this.f3840g.flush();
            } else {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j8).toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void a(m mVar) {
        f3.j.d(mVar, "peerSettings");
        if (!this.f3838d) {
            this.f3837c = mVar.e(this.f3837c);
            if (mVar.b() != -1) {
                this.f3839e.e(mVar.b());
            }
            j(0, 0, 4, 1);
            this.f3840g.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f3838d = true;
        this.f3840g.close();
    }

    public final synchronized void e() {
        if (this.f3838d) {
            throw new IOException("closed");
        } else if (this.f3841h) {
            Logger logger = f3834j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(b.p(">> CONNECTION " + e.f3687a.l(), new Object[0]));
            }
            this.f3840g.v(e.f3687a);
            this.f3840g.flush();
        }
    }

    public final synchronized void flush() {
        if (!this.f3838d) {
            this.f3840g.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void g(boolean z7, int i8, e eVar, int i9) {
        if (!this.f3838d) {
            h(i8, z7 ? 1 : 0, eVar, i9);
        } else {
            throw new IOException("closed");
        }
    }

    public final void h(int i8, int i9, e eVar, int i10) {
        j(i8, i10, 0, i9);
        if (i10 > 0) {
            f fVar = this.f3840g;
            f3.j.b(eVar);
            fVar.D(eVar, i10);
        }
    }

    public final void j(int i8, int i9, int i10, int i11) {
        Logger logger = f3834j;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.f3691e.c(false, i8, i9, i10, i11));
        }
        boolean z7 = true;
        if (i9 <= this.f3837c) {
            if ((((int) 2147483648L) & i8) != 0) {
                z7 = false;
            }
            if (z7) {
                b.U(this.f3840g, i9);
                this.f3840g.G(i10 & 255);
                this.f3840g.G(i11 & 255);
                this.f3840g.s(i8 & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(("reserved bit set: " + i8).toString());
        }
        throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f3837c + ": " + i9).toString());
    }

    public final synchronized void k(int i8, b bVar, byte[] bArr) {
        f3.j.d(bVar, "errorCode");
        f3.j.d(bArr, "debugData");
        if (!this.f3838d) {
            boolean z7 = false;
            if (bVar.a() != -1) {
                j(0, bArr.length + 8, 7, 0);
                this.f3840g.s(i8);
                this.f3840g.s(bVar.a());
                if (bArr.length == 0) {
                    z7 = true;
                }
                if (!z7) {
                    this.f3840g.d(bArr);
                }
                this.f3840g.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void m(boolean z7, int i8, List<c> list) {
        f3.j.d(list, "headerBlock");
        if (!this.f3838d) {
            this.f3839e.g(list);
            long T = this.f3836a.T();
            long min = Math.min(this.f3837c, T);
            int i9 = (T > min ? 1 : (T == min ? 0 : -1));
            int i10 = i9 == 0 ? 4 : 0;
            if (z7) {
                i10 |= 1;
            }
            j(i8, (int) min, 1, i10);
            this.f3840g.D(this.f3836a, min);
            if (i9 > 0) {
                N(i8, T - min);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final int t() {
        return this.f3837c;
    }

    public final synchronized void w(boolean z7, int i8, int i9) {
        if (!this.f3838d) {
            j(0, 8, 6, z7 ? 1 : 0);
            this.f3840g.s(i8);
            this.f3840g.s(i9);
            this.f3840g.flush();
        } else {
            throw new IOException("closed");
        }
    }
}

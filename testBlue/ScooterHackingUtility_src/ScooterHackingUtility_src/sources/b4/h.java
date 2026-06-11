package b4;

import b4.d;
import f3.j;
import g4.a0;
import g4.b0;
import g4.e;
import g4.g;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class h implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    private static final Logger f3794g;

    /* renamed from: h  reason: collision with root package name */
    public static final a f3795h = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final b f3796a;

    /* renamed from: c  reason: collision with root package name */
    private final d.a f3797c;

    /* renamed from: d  reason: collision with root package name */
    private final g f3798d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f3799e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }

        public final Logger a() {
            return h.f3794g;
        }

        public final int b(int i8, int i9, int i10) {
            if ((i9 & 8) != 0) {
                i8--;
            }
            if (i10 <= i8) {
                return i8 - i10;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i10 + " > remaining length " + i8);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements a0 {

        /* renamed from: a  reason: collision with root package name */
        private int f3800a;

        /* renamed from: c  reason: collision with root package name */
        private int f3801c;

        /* renamed from: d  reason: collision with root package name */
        private int f3802d;

        /* renamed from: e  reason: collision with root package name */
        private int f3803e;

        /* renamed from: g  reason: collision with root package name */
        private int f3804g;

        /* renamed from: h  reason: collision with root package name */
        private final g f3805h;

        public b(g gVar) {
            j.d(gVar, "source");
            this.f3805h = gVar;
        }

        private final void e() {
            int i8 = this.f3802d;
            int F = u3.b.F(this.f3805h);
            this.f3803e = F;
            this.f3800a = F;
            int b8 = u3.b.b(this.f3805h.M(), 255);
            this.f3801c = u3.b.b(this.f3805h.M(), 255);
            a aVar = h.f3795h;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(e.f3691e.c(true, this.f3802d, this.f3800a, b8, this.f3801c));
            }
            int r8 = this.f3805h.r() & Integer.MAX_VALUE;
            this.f3802d = r8;
            if (b8 != 9) {
                throw new IOException(b8 + " != TYPE_CONTINUATION");
            } else if (r8 != i8) {
                throw new IOException("TYPE_CONTINUATION streamId changed");
            }
        }

        public final int a() {
            return this.f3803e;
        }

        @Override // g4.a0
        public b0 c() {
            return this.f3805h.c();
        }

        @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public final void g(int i8) {
            this.f3801c = i8;
        }

        public final void h(int i8) {
            this.f3803e = i8;
        }

        public final void j(int i8) {
            this.f3800a = i8;
        }

        public final void k(int i8) {
            this.f3804g = i8;
        }

        public final void m(int i8) {
            this.f3802d = i8;
        }

        @Override // g4.a0
        public long q(e eVar, long j8) {
            j.d(eVar, "sink");
            while (true) {
                int i8 = this.f3803e;
                if (i8 == 0) {
                    this.f3805h.skip(this.f3804g);
                    this.f3804g = 0;
                    if ((this.f3801c & 4) != 0) {
                        return -1L;
                    }
                    e();
                } else {
                    long q8 = this.f3805h.q(eVar, Math.min(j8, i8));
                    if (q8 == -1) {
                        return -1L;
                    }
                    this.f3803e -= (int) q8;
                    return q8;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(boolean z7, int i8, int i9, List<c> list);

        void b();

        void d(int i8, b bVar);

        void f(int i8, long j8);

        void g(int i8, b bVar, g4.h hVar);

        void h(int i8, int i9, List<c> list);

        void i(boolean z7, int i8, int i9);

        void j(boolean z7, m mVar);

        void l(int i8, int i9, int i10, boolean z7);

        void m(boolean z7, int i8, g gVar, int i9);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        j.c(logger, "Logger.getLogger(Http2::class.java.name)");
        f3794g = logger;
    }

    public h(g gVar, boolean z7) {
        j.d(gVar, "source");
        this.f3798d = gVar;
        this.f3799e = z7;
        b bVar = new b(gVar);
        this.f3796a = bVar;
        this.f3797c = new d.a(bVar, 4096, 0, 4, null);
    }

    private final void C(c cVar, int i8, int i9, int i10) {
        if (i8 != 5) {
            throw new IOException("TYPE_PRIORITY length: " + i8 + " != 5");
        } else if (i10 != 0) {
            w(cVar, i10);
        } else {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
    }

    private final void F(c cVar, int i8, int i9, int i10) {
        if (i10 != 0) {
            int b8 = (i9 & 8) != 0 ? u3.b.b(this.f3798d.M(), 255) : 0;
            cVar.h(i10, this.f3798d.r() & Integer.MAX_VALUE, k(f3795h.b(i8 - 4, i9, b8), b8, i9, i10));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    private final void H(c cVar, int i8, int i9, int i10) {
        if (i8 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i8 + " != 4");
        } else if (i10 != 0) {
            int r8 = this.f3798d.r();
            b a8 = b.Q.a(r8);
            if (a8 != null) {
                cVar.d(i10, a8);
                return;
            }
            throw new IOException("TYPE_RST_STREAM unexpected error code: " + r8);
        } else {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
    }

    /* WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
        throw new java.io.IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void J(b4.h.c r8, int r9, int r10, int r11) {
        /*
            r7 = this;
            if (r11 != 0) goto L_0x00b8
            r11 = 1
            r10 = r10 & r11
            if (r10 == 0) goto L_0x0014
            if (r9 != 0) goto L_0x000c
            r8.b()
            return
        L_0x000c:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r9 = "FRAME_SIZE_ERROR ack frame should be empty!"
            r8.<init>(r9)
            throw r8
        L_0x0014:
            int r10 = r9 % 6
            if (r10 != 0) goto L_0x00a1
            b4.m r10 = new b4.m
            r10.<init>()
            r0 = 0
            i3.f r9 = i3.g.i(r0, r9)
            r1 = 6
            i3.d r9 = i3.g.h(r9, r1)
            int r1 = r9.a()
            int r2 = r9.b()
            int r9 = r9.c()
            if (r9 < 0) goto L_0x0038
            if (r1 > r2) goto L_0x009d
            goto L_0x003a
        L_0x0038:
            if (r1 < r2) goto L_0x009d
        L_0x003a:
            g4.g r3 = r7.f3798d
            short r3 = r3.o()
            r4 = 65535(0xffff, float:9.1834E-41)
            int r3 = u3.b.c(r3, r4)
            g4.g r4 = r7.f3798d
            int r4 = r4.r()
            r5 = 2
            r6 = 4
            if (r3 == r5) goto L_0x0089
            r5 = 3
            if (r3 == r5) goto L_0x0087
            if (r3 == r6) goto L_0x007b
            r5 = 5
            if (r3 == r5) goto L_0x005a
            goto L_0x0096
        L_0x005a:
            r5 = 16384(0x4000, float:2.2959E-41)
            if (r4 < r5) goto L_0x0064
            r5 = 16777215(0xffffff, float:2.3509886E-38)
            if (r4 > r5) goto L_0x0064
            goto L_0x0096
        L_0x0064:
            java.io.IOException r8 = new java.io.IOException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "
            r9.append(r10)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x007b:
            r3 = 7
            if (r4 < 0) goto L_0x007f
            goto L_0x0096
        L_0x007f:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r9 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"
            r8.<init>(r9)
            throw r8
        L_0x0087:
            r3 = 4
            goto L_0x0096
        L_0x0089:
            if (r4 == 0) goto L_0x0096
            if (r4 != r11) goto L_0x008e
            goto L_0x0096
        L_0x008e:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r9 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"
            r8.<init>(r9)
            throw r8
        L_0x0096:
            r10.h(r3, r4)
            if (r1 == r2) goto L_0x009d
            int r1 = r1 + r9
            goto L_0x003a
        L_0x009d:
            r8.j(r0, r10)
            return
        L_0x00a1:
            java.io.IOException r8 = new java.io.IOException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "TYPE_SETTINGS length % 6 != 0: "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L_0x00b8:
            java.io.IOException r8 = new java.io.IOException
            java.lang.String r9 = "TYPE_SETTINGS streamId != 0"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.h.J(b4.h$c, int, int, int):void");
    }

    private final void N(c cVar, int i8, int i9, int i10) {
        if (i8 == 4) {
            long d8 = u3.b.d(this.f3798d.r(), 2147483647L);
            if (d8 != 0) {
                cVar.f(i10, d8);
                return;
            }
            throw new IOException("windowSizeIncrement was 0");
        }
        throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i8);
    }

    private final void h(c cVar, int i8, int i9, int i10) {
        if (i10 != 0) {
            int i11 = 0;
            boolean z7 = true;
            boolean z8 = (i9 & 1) != 0;
            if ((i9 & 32) == 0) {
                z7 = false;
            }
            if (!z7) {
                if ((i9 & 8) != 0) {
                    i11 = u3.b.b(this.f3798d.M(), 255);
                }
                cVar.m(z8, i10, this.f3798d, f3795h.b(i8, i9, i11));
                this.f3798d.skip(i11);
                return;
            }
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    private final void j(c cVar, int i8, int i9, int i10) {
        if (i8 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i8);
        } else if (i10 == 0) {
            int r8 = this.f3798d.r();
            int r9 = this.f3798d.r();
            int i11 = i8 - 8;
            b a8 = b.Q.a(r9);
            if (a8 != null) {
                g4.h hVar = g4.h.f6669e;
                if (i11 > 0) {
                    hVar = this.f3798d.l(i11);
                }
                cVar.g(r8, a8, hVar);
                return;
            }
            throw new IOException("TYPE_GOAWAY unexpected error code: " + r9);
        } else {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
    }

    private final List<c> k(int i8, int i9, int i10, int i11) {
        this.f3796a.h(i8);
        b bVar = this.f3796a;
        bVar.j(bVar.a());
        this.f3796a.k(i9);
        this.f3796a.g(i10);
        this.f3796a.m(i11);
        this.f3797c.k();
        return this.f3797c.e();
    }

    private final void m(c cVar, int i8, int i9, int i10) {
        if (i10 != 0) {
            int i11 = 0;
            boolean z7 = (i9 & 1) != 0;
            if ((i9 & 8) != 0) {
                i11 = u3.b.b(this.f3798d.M(), 255);
            }
            if ((i9 & 32) != 0) {
                w(cVar, i10);
                i8 -= 5;
            }
            cVar.a(z7, i10, -1, k(f3795h.b(i8, i9, i11), i11, i9, i10));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    private final void t(c cVar, int i8, int i9, int i10) {
        if (i8 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i8);
        } else if (i10 == 0) {
            int r8 = this.f3798d.r();
            int r9 = this.f3798d.r();
            boolean z7 = true;
            if ((i9 & 1) == 0) {
                z7 = false;
            }
            cVar.i(z7, r8, r9);
        } else {
            throw new IOException("TYPE_PING streamId != 0");
        }
    }

    private final void w(c cVar, int i8) {
        int r8 = this.f3798d.r();
        cVar.l(i8, r8 & Integer.MAX_VALUE, u3.b.b(this.f3798d.M(), 255) + 1, (r8 & ((int) 2147483648L)) != 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3798d.close();
    }

    public final boolean e(boolean z7, c cVar) {
        j.d(cVar, "handler");
        try {
            this.f3798d.z(9L);
            int F = u3.b.F(this.f3798d);
            if (F <= 16384) {
                int b8 = u3.b.b(this.f3798d.M(), 255);
                int b9 = u3.b.b(this.f3798d.M(), 255);
                int r8 = this.f3798d.r() & Integer.MAX_VALUE;
                Logger logger = f3794g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(e.f3691e.c(true, r8, F, b8, b9));
                }
                if (!z7 || b8 == 4) {
                    switch (b8) {
                        case 0:
                            h(cVar, F, b9, r8);
                            return true;
                        case 1:
                            m(cVar, F, b9, r8);
                            return true;
                        case 2:
                            C(cVar, F, b9, r8);
                            return true;
                        case 3:
                            H(cVar, F, b9, r8);
                            return true;
                        case 4:
                            J(cVar, F, b9, r8);
                            return true;
                        case 5:
                            F(cVar, F, b9, r8);
                            return true;
                        case 6:
                            t(cVar, F, b9, r8);
                            return true;
                        case 7:
                            j(cVar, F, b9, r8);
                            return true;
                        case 8:
                            N(cVar, F, b9, r8);
                            return true;
                        default:
                            this.f3798d.skip(F);
                            return true;
                    }
                } else {
                    throw new IOException("Expected a SETTINGS frame but was " + e.f3691e.b(b8));
                }
            } else {
                throw new IOException("FRAME_SIZE_ERROR: " + F);
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void g(c cVar) {
        j.d(cVar, "handler");
        if (!this.f3799e) {
            g gVar = this.f3798d;
            g4.h hVar = e.f3687a;
            g4.h l8 = gVar.l(hVar.y());
            Logger logger = f3794g;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(u3.b.p("<< CONNECTION " + l8.l(), new Object[0]));
            }
            if (!j.a(hVar, l8)) {
                throw new IOException("Expected a connection header but was " + l8.B());
            }
        } else if (!e(true, cVar)) {
            throw new IOException("Required SETTINGS preface not received");
        }
    }
}

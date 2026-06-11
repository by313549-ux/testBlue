package t3;

import f3.h;
import f3.j;
import g4.e;
import g4.g;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import l3.d;
import u3.b;

/* loaded from: classes.dex */
public abstract class f0 implements Closeable {

    /* renamed from: a */
    public static final a f10212a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: t3.f0$a$a */
        /* loaded from: classes.dex */
        public static final class C0143a extends f0 {

            /* renamed from: c */
            final /* synthetic */ g f10213c;

            /* renamed from: d */
            final /* synthetic */ y f10214d;

            /* renamed from: e */
            final /* synthetic */ long f10215e;

            C0143a(g gVar, y yVar, long j8) {
                this.f10213c = gVar;
                this.f10214d = yVar;
                this.f10215e = j8;
            }

            @Override // t3.f0
            public long g() {
                return this.f10215e;
            }

            @Override // t3.f0
            public y h() {
                return this.f10214d;
            }

            @Override // t3.f0
            public g j() {
                return this.f10213c;
            }
        }

        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public static /* synthetic */ f0 c(a aVar, byte[] bArr, y yVar, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                yVar = null;
            }
            return aVar.b(bArr, yVar);
        }

        public final f0 a(g gVar, y yVar, long j8) {
            j.d(gVar, "$this$asResponseBody");
            return new C0143a(gVar, yVar, j8);
        }

        public final f0 b(byte[] bArr, y yVar) {
            j.d(bArr, "$this$toResponseBody");
            return a(new e().d(bArr), yVar, bArr.length);
        }
    }

    private final Charset e() {
        Charset c8;
        y h8 = h();
        return (h8 == null || (c8 = h8.c(d.f7555a)) == null) ? d.f7555a : c8;
    }

    /* WARN: Finally extract failed */
    public final byte[] a() {
        long g8 = g();
        if (g8 <= Integer.MAX_VALUE) {
            g j8 = j();
            try {
                byte[] y7 = j8.y();
                c3.a.a(j8, null);
                int length = y7.length;
                if (g8 == -1 || g8 == length) {
                    return y7;
                }
                throw new IOException("Content-Length (" + g8 + ") and stream length (" + length + ") disagree");
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + g8);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b.i(j());
    }

    public abstract long g();

    public abstract y h();

    public abstract g j();

    public final String k() {
        g j8 = j();
        try {
            th = null;
            return j8.L(b.E(j8, e()));
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}

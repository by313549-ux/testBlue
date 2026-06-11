package t3;

import f3.h;
import f3.j;
import g4.f;
import java.nio.charset.Charset;
import l3.d;
import t3.y;
import u3.b;

/* loaded from: classes.dex */
public abstract class d0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f10180a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: t3.d0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0142a extends d0 {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ byte[] f10181b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ y f10182c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f10183d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ int f10184e;

            C0142a(byte[] bArr, y yVar, int i8, int i9) {
                this.f10181b = bArr;
                this.f10182c = yVar;
                this.f10183d = i8;
                this.f10184e = i9;
            }

            @Override // t3.d0
            public long a() {
                return this.f10183d;
            }

            @Override // t3.d0
            public y b() {
                return this.f10182c;
            }

            @Override // t3.d0
            public void e(f fVar) {
                j.d(fVar, "sink");
                fVar.f(this.f10181b, this.f10184e, this.f10183d);
            }
        }

        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public static /* synthetic */ d0 c(a aVar, String str, y yVar, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                yVar = null;
            }
            return aVar.a(str, yVar);
        }

        public static /* synthetic */ d0 d(a aVar, byte[] bArr, y yVar, int i8, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                yVar = null;
            }
            if ((i10 & 2) != 0) {
                i8 = 0;
            }
            if ((i10 & 4) != 0) {
                i9 = bArr.length;
            }
            return aVar.b(bArr, yVar, i8, i9);
        }

        public final d0 a(String str, y yVar) {
            j.d(str, "$this$toRequestBody");
            Charset charset = d.f7555a;
            if (yVar != null) {
                Charset d8 = y.d(yVar, null, 1, null);
                if (d8 == null) {
                    y.a aVar = y.f10388g;
                    yVar = aVar.b(yVar + "; charset=utf-8");
                } else {
                    charset = d8;
                }
            }
            byte[] bytes = str.getBytes(charset);
            j.c(bytes, "(this as java.lang.String).getBytes(charset)");
            return b(bytes, yVar, 0, bytes.length);
        }

        public final d0 b(byte[] bArr, y yVar, int i8, int i9) {
            j.d(bArr, "$this$toRequestBody");
            b.h(bArr.length, i8, i9);
            return new C0142a(bArr, yVar, i9, i8);
        }
    }

    public abstract long a();

    public abstract y b();

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public abstract void e(f fVar);
}

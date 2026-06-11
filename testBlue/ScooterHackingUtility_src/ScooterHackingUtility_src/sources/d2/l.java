package d2;

import b2.j;
import b2.k;
import b2.r;
import e2.n;
import j2.c;
import j2.d;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes.dex */
public final class l {

    /* loaded from: classes.dex */
    private static final class a extends Writer {

        /* renamed from: a  reason: collision with root package name */
        private final Appendable f5738a;

        /* renamed from: c  reason: collision with root package name */
        private final C0084a f5739c = new C0084a();

        /* renamed from: d2.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0084a implements CharSequence {

            /* renamed from: a  reason: collision with root package name */
            char[] f5740a;

            C0084a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i8) {
                return this.f5740a[i8];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f5740a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i8, int i9) {
                return new String(this.f5740a, i8, i9 - i8);
            }
        }

        a(Appendable appendable) {
            this.f5738a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i8) {
            this.f5738a.append((char) i8);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i8, int i9) {
            C0084a aVar = this.f5739c;
            aVar.f5740a = cArr;
            this.f5738a.append(aVar, i8, i9 + i8);
        }
    }

    public static j a(j2.a aVar) {
        EOFException e8;
        boolean z7;
        try {
            try {
                aVar.Z();
                z7 = false;
            } catch (EOFException e9) {
                e8 = e9;
                z7 = true;
            }
            try {
                return n.V.b(aVar);
            } catch (EOFException e10) {
                e8 = e10;
                if (z7) {
                    return b2.l.f3629a;
                }
                throw new r(e8);
            }
        } catch (d e11) {
            throw new r(e11);
        } catch (IOException e12) {
            throw new k(e12);
        } catch (NumberFormatException e13) {
            throw new r(e13);
        }
    }

    public static void b(j jVar, c cVar) {
        n.V.d(cVar, jVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }
}

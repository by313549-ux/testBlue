package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
class k {

    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f2231a;

        a(ByteBuffer byteBuffer) {
            this.f2231a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.k.c
        public long a() {
            return k.c(this.f2231a.getInt());
        }

        @Override // androidx.emoji2.text.k.c
        public void b(int i8) {
            ByteBuffer byteBuffer = this.f2231a;
            byteBuffer.position(byteBuffer.position() + i8);
        }

        @Override // androidx.emoji2.text.k.c
        public int c() {
            return k.d(this.f2231a.getShort());
        }

        @Override // androidx.emoji2.text.k.c
        public int d() {
            return this.f2231a.getInt();
        }

        @Override // androidx.emoji2.text.k.c
        public long getPosition() {
            return this.f2231a.position();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final long f2232a;

        /* renamed from: b  reason: collision with root package name */
        private final long f2233b;

        b(long j8, long j9) {
            this.f2232a = j8;
            this.f2233b = j9;
        }

        long a() {
            return this.f2232a;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        long a();

        void b(int i8);

        int c();

        int d();

        long getPosition();
    }

    private static b a(c cVar) {
        long j8;
        cVar.b(4);
        int c8 = cVar.c();
        if (c8 <= 100) {
            cVar.b(6);
            int i8 = 0;
            while (true) {
                if (i8 >= c8) {
                    j8 = -1;
                    break;
                }
                int d8 = cVar.d();
                cVar.b(4);
                j8 = cVar.a();
                cVar.b(4);
                if (1835365473 == d8) {
                    break;
                }
                i8++;
            }
            if (j8 != -1) {
                cVar.b((int) (j8 - cVar.getPosition()));
                cVar.b(12);
                long a8 = cVar.a();
                for (int i9 = 0; i9 < a8; i9++) {
                    int d9 = cVar.d();
                    long a9 = cVar.a();
                    long a10 = cVar.a();
                    if (1164798569 == d9 || 1701669481 == d9) {
                        return new b(a9 + j8, a10);
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    /* INFO: Access modifiers changed from: package-private */
    public static l0.b b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).a());
        return l0.b.h(duplicate);
    }

    static long c(int i8) {
        return i8 & 4294967295L;
    }

    static int d(short s8) {
        return s8 & 65535;
    }
}

package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import b0.c;
import e0.h;
import java.nio.ByteBuffer;
import l0.b;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private final b f2234a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f2235b;

    /* renamed from: c  reason: collision with root package name */
    private final a f2236c = new a(1024);

    /* renamed from: d  reason: collision with root package name */
    private final Typeface f2237d;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<a> f2238a;

        /* renamed from: b  reason: collision with root package name */
        private f f2239b;

        private a() {
            this(1);
        }

        a(int i8) {
            this.f2238a = new SparseArray<>(i8);
        }

        /* INFO: Access modifiers changed from: package-private */
        public a a(int i8) {
            SparseArray<a> sparseArray = this.f2238a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i8);
        }

        /* INFO: Access modifiers changed from: package-private */
        public final f b() {
            return this.f2239b;
        }

        void c(f fVar, int i8, int i9) {
            a a8 = a(fVar.b(i8));
            if (a8 == null) {
                a8 = new a();
                this.f2238a.put(fVar.b(i8), a8);
            }
            if (i9 > i8) {
                a8.c(fVar, i8 + 1, i9);
            } else {
                a8.f2239b = fVar;
            }
        }
    }

    private l(Typeface typeface, b bVar) {
        this.f2237d = typeface;
        this.f2234a = bVar;
        this.f2235b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(b bVar) {
        int k8 = bVar.k();
        for (int i8 = 0; i8 < k8; i8++) {
            f fVar = new f(this, i8);
            Character.toChars(fVar.f(), this.f2235b, i8 * 2);
            h(fVar);
        }
    }

    public static l b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            c.a("EmojiCompat.MetadataRepo.create");
            return new l(typeface, k.b(byteBuffer));
        } finally {
            c.b();
        }
    }

    public char[] c() {
        return this.f2235b;
    }

    public b d() {
        return this.f2234a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f2234a.l();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a f() {
        return this.f2236c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Typeface g() {
        return this.f2237d;
    }

    void h(f fVar) {
        h.h(fVar, "emoji metadata cannot be null");
        h.b(fVar.c() > 0, "invalid metadata codepoint length");
        this.f2236c.c(fVar, 0, fVar.c() - 1);
    }
}

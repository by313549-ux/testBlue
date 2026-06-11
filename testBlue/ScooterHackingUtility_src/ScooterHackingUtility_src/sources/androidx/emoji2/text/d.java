package androidx.emoji2.text;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class d {

    /* renamed from: n  reason: collision with root package name */
    private static final Object f2160n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private static final Object f2161o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private static volatile d f2162p;

    /* renamed from: b  reason: collision with root package name */
    private final Set<e> f2164b;

    /* renamed from: e  reason: collision with root package name */
    private final b f2167e;

    /* renamed from: f  reason: collision with root package name */
    final g f2168f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f2169g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f2170h;

    /* renamed from: i  reason: collision with root package name */
    final int[] f2171i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f2172j;

    /* renamed from: k  reason: collision with root package name */
    private final int f2173k;

    /* renamed from: l  reason: collision with root package name */
    private final int f2174l;

    /* renamed from: m  reason: collision with root package name */
    private final AbstractC0034d f2175m;

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f2163a = new ReentrantReadWriteLock();

    /* renamed from: c  reason: collision with root package name */
    private volatile int f2165c = 3;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f2166d = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    private static final class a extends b {

        /* renamed from: b  reason: collision with root package name */
        private volatile g f2176b;

        /* renamed from: c  reason: collision with root package name */
        private volatile l f2177c;

        /* renamed from: androidx.emoji2.text.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0033a extends h {
            C0033a() {
            }

            @Override // androidx.emoji2.text.d.h
            public void a(Throwable th) {
                a.this.f2179a.m(th);
            }

            @Override // androidx.emoji2.text.d.h
            public void b(l lVar) {
                a.this.d(lVar);
            }
        }

        a(d dVar) {
            super(dVar);
        }

        @Override // androidx.emoji2.text.d.b
        void a() {
            try {
                this.f2179a.f2168f.a(new C0033a());
            } catch (Throwable th) {
                this.f2179a.m(th);
            }
        }

        @Override // androidx.emoji2.text.d.b
        CharSequence b(CharSequence charSequence, int i8, int i9, int i10, boolean z7) {
            return this.f2176b.h(charSequence, i8, i9, i10, z7);
        }

        @Override // androidx.emoji2.text.d.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f2177c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f2179a.f2169g);
        }

        void d(l lVar) {
            if (lVar == null) {
                this.f2179a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f2177c = lVar;
            l lVar2 = this.f2177c;
            i iVar = new i();
            AbstractC0034d dVar = this.f2179a.f2175m;
            d dVar2 = this.f2179a;
            this.f2176b = new g(lVar2, iVar, dVar, dVar2.f2170h, dVar2.f2171i);
            this.f2179a.n();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final d f2179a;

        b(d dVar) {
            this.f2179a = dVar;
        }

        void a() {
            this.f2179a.n();
        }

        CharSequence b(CharSequence charSequence, int i8, int i9, int i10, boolean z7) {
            return charSequence;
        }

        void c(EditorInfo editorInfo) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final g f2180a;

        /* renamed from: b  reason: collision with root package name */
        boolean f2181b;

        /* renamed from: c  reason: collision with root package name */
        boolean f2182c;

        /* renamed from: d  reason: collision with root package name */
        int[] f2183d;

        /* renamed from: e  reason: collision with root package name */
        Set<e> f2184e;

        /* renamed from: f  reason: collision with root package name */
        boolean f2185f;

        /* renamed from: g  reason: collision with root package name */
        int f2186g = -16711936;

        /* renamed from: h  reason: collision with root package name */
        int f2187h = 0;

        /* renamed from: i  reason: collision with root package name */
        AbstractC0034d f2188i = new g.b();

        /* INFO: Access modifiers changed from: protected */
        public c(g gVar) {
            e0.h.h(gVar, "metadataLoader cannot be null.");
            this.f2180a = gVar;
        }

        /* INFO: Access modifiers changed from: protected */
        public final g a() {
            return this.f2180a;
        }

        public c b(int i8) {
            this.f2187h = i8;
            return this;
        }
    }

    /* renamed from: androidx.emoji2.text.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0034d {
        boolean a(CharSequence charSequence, int i8, int i9, int i10);
    }

    /* loaded from: classes.dex */
    public static abstract class e {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final List<e> f2189a;

        /* renamed from: c  reason: collision with root package name */
        private final Throwable f2190c;

        /* renamed from: d  reason: collision with root package name */
        private final int f2191d;

        f(e eVar, int i8) {
            this(Arrays.asList((e) e0.h.h(eVar, "initCallback cannot be null")), i8, null);
        }

        f(Collection<e> collection, int i8) {
            this(collection, i8, null);
        }

        f(Collection<e> collection, int i8, Throwable th) {
            e0.h.h(collection, "initCallbacks cannot be null");
            this.f2189a = new ArrayList(collection);
            this.f2191d = i8;
            this.f2190c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2189a.size();
            int i8 = 0;
            if (this.f2191d != 1) {
                while (i8 < size) {
                    this.f2189a.get(i8).a(this.f2190c);
                    i8++;
                }
                return;
            }
            while (i8 < size) {
                this.f2189a.get(i8).b();
                i8++;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(h hVar);
    }

    /* loaded from: classes.dex */
    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(l lVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i {
        i() {
        }

        /* INFO: Access modifiers changed from: package-private */
        public h a(f fVar) {
            return new n(fVar);
        }
    }

    private d(c cVar) {
        this.f2169g = cVar.f2181b;
        this.f2170h = cVar.f2182c;
        this.f2171i = cVar.f2183d;
        this.f2172j = cVar.f2185f;
        this.f2173k = cVar.f2186g;
        this.f2168f = cVar.f2180a;
        this.f2174l = cVar.f2187h;
        this.f2175m = cVar.f2188i;
        n.b bVar = new n.b();
        this.f2164b = bVar;
        Set<e> set = cVar.f2184e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f2184e);
        }
        this.f2167e = Build.VERSION.SDK_INT < 19 ? new b(this) : new a(this);
        l();
    }

    public static d b() {
        d dVar;
        synchronized (f2160n) {
            dVar = f2162p;
            e0.h.i(dVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return dVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i8, int i9, boolean z7) {
        if (Build.VERSION.SDK_INT >= 19) {
            return g.c(inputConnection, editable, i8, i9, z7);
        }
        return false;
    }

    public static boolean f(Editable editable, int i8, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 19) {
            return g.d(editable, i8, keyEvent);
        }
        return false;
    }

    public static d g(c cVar) {
        d dVar = f2162p;
        if (dVar == null) {
            synchronized (f2160n) {
                dVar = f2162p;
                if (dVar == null) {
                    dVar = new d(cVar);
                    f2162p = dVar;
                }
            }
        }
        return dVar;
    }

    public static boolean h() {
        return f2162p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    /* WARN: Finally extract failed */
    private void l() {
        this.f2163a.writeLock().lock();
        try {
            if (this.f2174l == 0) {
                this.f2165c = 0;
            }
            this.f2163a.writeLock().unlock();
            if (d() == 0) {
                this.f2167e.a();
            }
        } catch (Throwable th) {
            this.f2163a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f2173k;
    }

    public int d() {
        this.f2163a.readLock().lock();
        try {
            return this.f2165c;
        } finally {
            this.f2163a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f2172j;
    }

    public void k() {
        boolean z7 = true;
        if (this.f2174l != 1) {
            z7 = false;
        }
        e0.h.i(z7, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (!j()) {
            this.f2163a.writeLock().lock();
            try {
                if (this.f2165c != 0) {
                    this.f2165c = 0;
                    this.f2163a.writeLock().unlock();
                    this.f2167e.a();
                }
            } finally {
                this.f2163a.writeLock().unlock();
            }
        }
    }

    /* WARN: Finally extract failed */
    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f2163a.writeLock().lock();
        try {
            this.f2165c = 2;
            arrayList.addAll(this.f2164b);
            this.f2164b.clear();
            this.f2163a.writeLock().unlock();
            this.f2166d.post(new f(arrayList, this.f2165c, th));
        } catch (Throwable th2) {
            this.f2163a.writeLock().unlock();
            throw th2;
        }
    }

    /* WARN: Finally extract failed */
    void n() {
        ArrayList arrayList = new ArrayList();
        this.f2163a.writeLock().lock();
        try {
            this.f2165c = 1;
            arrayList.addAll(this.f2164b);
            this.f2164b.clear();
            this.f2163a.writeLock().unlock();
            this.f2166d.post(new f(arrayList, this.f2165c));
        } catch (Throwable th) {
            this.f2163a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i8, int i9) {
        return q(charSequence, i8, i9, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i8, int i9, int i10) {
        return r(charSequence, i8, i9, i10, 0);
    }

    public CharSequence r(CharSequence charSequence, int i8, int i9, int i10, int i11) {
        e0.h.i(j(), "Not initialized yet");
        e0.h.e(i8, "start cannot be negative");
        e0.h.e(i9, "end cannot be negative");
        e0.h.e(i10, "maxEmojiCount cannot be negative");
        e0.h.b(i8 <= i9, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        e0.h.b(i8 <= charSequence.length(), "start should be < than charSequence length");
        e0.h.b(i9 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i8 == i9) {
            return charSequence;
        }
        return this.f2167e.b(charSequence, i8, i9, i10, i11 != 1 ? i11 != 2 ? this.f2169g : false : true);
    }

    public void s(e eVar) {
        e0.h.h(eVar, "initCallback cannot be null");
        this.f2163a.writeLock().lock();
        try {
            if (!(this.f2165c == 1 || this.f2165c == 2)) {
                this.f2164b.add(eVar);
            }
            this.f2166d.post(new f(eVar, this.f2165c));
        } finally {
            this.f2163a.writeLock().unlock();
        }
    }

    public void t(e eVar) {
        e0.h.h(eVar, "initCallback cannot be null");
        this.f2163a.writeLock().lock();
        try {
            this.f2164b.remove(eVar);
        } finally {
            this.f2163a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (j() && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.f2167e.c(editorInfo);
        }
    }
}

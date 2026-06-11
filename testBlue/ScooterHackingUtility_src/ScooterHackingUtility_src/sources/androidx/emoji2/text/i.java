package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.d;
import androidx.emoji2.text.i;
import b0.c;
import c0.f;
import e0.h;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import x.l;

/* loaded from: classes.dex */
public class i extends d.c {

    /* renamed from: j  reason: collision with root package name */
    private static final a f2219j = new a();

    /* loaded from: classes.dex */
    public static class a {
        public Typeface a(Context context, f.b bVar) {
            return f.a(context, null, new f.b[]{bVar});
        }

        public f.a b(Context context, c0.d dVar) {
            return f.b(context, null, dVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* loaded from: classes.dex */
    private static class b implements d.g {

        /* renamed from: a  reason: collision with root package name */
        private final Context f2220a;

        /* renamed from: b  reason: collision with root package name */
        private final c0.d f2221b;

        /* renamed from: c  reason: collision with root package name */
        private final a f2222c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f2223d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private Handler f2224e;

        /* renamed from: f  reason: collision with root package name */
        private Executor f2225f;

        /* renamed from: g  reason: collision with root package name */
        private ThreadPoolExecutor f2226g;

        /* renamed from: h  reason: collision with root package name */
        d.h f2227h;

        /* renamed from: i  reason: collision with root package name */
        private ContentObserver f2228i;

        /* renamed from: j  reason: collision with root package name */
        private Runnable f2229j;

        b(Context context, c0.d dVar, a aVar) {
            h.h(context, "Context cannot be null");
            h.h(dVar, "FontRequest cannot be null");
            this.f2220a = context.getApplicationContext();
            this.f2221b = dVar;
            this.f2222c = aVar;
        }

        private void b() {
            synchronized (this.f2223d) {
                this.f2227h = null;
                ContentObserver contentObserver = this.f2228i;
                if (contentObserver != null) {
                    this.f2222c.c(this.f2220a, contentObserver);
                    this.f2228i = null;
                }
                Handler handler = this.f2224e;
                if (handler != null) {
                    handler.removeCallbacks(this.f2229j);
                }
                this.f2224e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f2226g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f2225f = null;
                this.f2226g = null;
            }
        }

        private f.b e() {
            try {
                f.a b8 = this.f2222c.b(this.f2220a, this.f2221b);
                if (b8.c() == 0) {
                    f.b[] b9 = b8.b();
                    if (b9 != null && b9.length != 0) {
                        return b9[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException("fetchFonts failed (" + b8.c() + ")");
            } catch (PackageManager.NameNotFoundException e8) {
                throw new RuntimeException("provider not found", e8);
            }
        }

        @Override // androidx.emoji2.text.d.g
        public void a(d.h hVar) {
            h.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f2223d) {
                this.f2227h = hVar;
            }
            d();
        }

        /* INFO: Access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f2223d) {
                if (this.f2227h != null) {
                    try {
                        f.b e8 = e();
                        int b8 = e8.b();
                        if (b8 == 2) {
                            synchronized (this.f2223d) {
                            }
                        }
                        if (b8 == 0) {
                            c.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface a8 = this.f2222c.a(this.f2220a, e8);
                            ByteBuffer f8 = l.f(this.f2220a, null, e8.d());
                            if (f8 == null || a8 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            l b9 = l.b(a8, f8);
                            c.b();
                            synchronized (this.f2223d) {
                                d.h hVar = this.f2227h;
                                if (hVar != null) {
                                    hVar.b(b9);
                                }
                            }
                            b();
                            return;
                        }
                        throw new RuntimeException("fetchFonts result is not OK. (" + b8 + ")");
                    } catch (Throwable th) {
                        synchronized (this.f2223d) {
                            d.h hVar2 = this.f2227h;
                            if (hVar2 != null) {
                                hVar2.a(th);
                            }
                            b();
                        }
                    }
                }
            }
        }

        void d() {
            synchronized (this.f2223d) {
                if (this.f2227h != null) {
                    if (this.f2225f == null) {
                        ThreadPoolExecutor b8 = b.b("emojiCompat");
                        this.f2226g = b8;
                        this.f2225f = b8;
                    }
                    this.f2225f.execute(new Runnable() { // from class: androidx.emoji2.text.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            i.b.this.c();
                        }
                    });
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f2223d) {
                this.f2225f = executor;
            }
        }
    }

    public i(Context context, c0.d dVar) {
        super(new b(context, dVar, f2219j));
    }

    public i c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}

package i4;

import i4.g;
import j4.a;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k4.b;

/* loaded from: classes.dex */
public class d {

    /* renamed from: m  reason: collision with root package name */
    private static final ExecutorService f7042m = Executors.newCachedThreadPool();

    /* renamed from: e  reason: collision with root package name */
    boolean f7047e;

    /* renamed from: g  reason: collision with root package name */
    boolean f7049g;

    /* renamed from: h  reason: collision with root package name */
    boolean f7050h;

    /* renamed from: j  reason: collision with root package name */
    List<b> f7052j;

    /* renamed from: k  reason: collision with root package name */
    g f7053k;

    /* renamed from: l  reason: collision with root package name */
    h f7054l;

    /* renamed from: a  reason: collision with root package name */
    boolean f7043a = true;

    /* renamed from: b  reason: collision with root package name */
    boolean f7044b = true;

    /* renamed from: c  reason: collision with root package name */
    boolean f7045c = true;

    /* renamed from: d  reason: collision with root package name */
    boolean f7046d = true;

    /* renamed from: f  reason: collision with root package name */
    boolean f7048f = true;

    /* renamed from: i  reason: collision with root package name */
    ExecutorService f7051i = f7042m;

    /* INFO: Access modifiers changed from: package-private */
    public g a() {
        g gVar = this.f7053k;
        return gVar != null ? gVar : g.a.a();
    }

    /* INFO: Access modifiers changed from: package-private */
    public h b() {
        h hVar = this.f7054l;
        if (hVar != null) {
            return hVar;
        }
        if (a.a()) {
            return a.b().f7192b;
        }
        return null;
    }

    public d c(boolean z7) {
        this.f7047e = z7;
        return this;
    }
}

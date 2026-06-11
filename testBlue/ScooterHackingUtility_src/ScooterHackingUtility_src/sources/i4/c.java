package i4;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class c {

    /* renamed from: s  reason: collision with root package name */
    static volatile c f7013s;

    /* renamed from: t  reason: collision with root package name */
    private static final d f7014t = new d();

    /* renamed from: u  reason: collision with root package name */
    private static final Map<Class<?>, List<Class<?>>> f7015u = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<q>> f7016a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f7017b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, Object> f7018c;

    /* renamed from: d  reason: collision with root package name */
    private final ThreadLocal<C0107c> f7019d;

    /* renamed from: e  reason: collision with root package name */
    private final h f7020e;

    /* renamed from: f  reason: collision with root package name */
    private final l f7021f;

    /* renamed from: g  reason: collision with root package name */
    private final b f7022g;

    /* renamed from: h  reason: collision with root package name */
    private final a f7023h;

    /* renamed from: i  reason: collision with root package name */
    private final p f7024i;

    /* renamed from: j  reason: collision with root package name */
    private final ExecutorService f7025j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f7026k;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f7027l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f7028m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f7029n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f7030o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f7031p;

    /* renamed from: q  reason: collision with root package name */
    private final int f7032q;

    /* renamed from: r  reason: collision with root package name */
    private final g f7033r;

    /* loaded from: classes.dex */
    class a extends ThreadLocal<C0107c> {
        a() {
        }

        /* INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C0107c initialValue() {
            return new C0107c();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7035a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f7035a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7035a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7035a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7035a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7035a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: i4.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0107c {

        /* renamed from: a  reason: collision with root package name */
        final List<Object> f7036a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        boolean f7037b;

        /* renamed from: c  reason: collision with root package name */
        boolean f7038c;

        /* renamed from: d  reason: collision with root package name */
        q f7039d;

        /* renamed from: e  reason: collision with root package name */
        Object f7040e;

        /* renamed from: f  reason: collision with root package name */
        boolean f7041f;

        C0107c() {
        }
    }

    public c() {
        this(f7014t);
    }

    c(d dVar) {
        this.f7019d = new a();
        this.f7033r = dVar.a();
        this.f7016a = new HashMap();
        this.f7017b = new HashMap();
        this.f7018c = new ConcurrentHashMap();
        h b8 = dVar.b();
        this.f7020e = b8;
        this.f7021f = b8 != null ? b8.a(this) : null;
        this.f7022g = new b(this);
        this.f7023h = new a(this);
        List<k4.b> list = dVar.f7052j;
        this.f7032q = list != null ? list.size() : 0;
        this.f7024i = new p(dVar.f7052j, dVar.f7050h, dVar.f7049g);
        this.f7027l = dVar.f7043a;
        this.f7028m = dVar.f7044b;
        this.f7029n = dVar.f7045c;
        this.f7030o = dVar.f7046d;
        this.f7026k = dVar.f7047e;
        this.f7031p = dVar.f7048f;
        this.f7025j = dVar.f7051i;
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        return new d();
    }

    private void c(q qVar, Object obj) {
        if (obj != null) {
            o(qVar, obj, j());
        }
    }

    public static c d() {
        c cVar = f7013s;
        if (cVar == null) {
            synchronized (c.class) {
                cVar = f7013s;
                if (cVar == null) {
                    cVar = new c();
                    f7013s = cVar;
                }
            }
        }
        return cVar;
    }

    private void g(q qVar, Object obj, Throwable th) {
        if (obj instanceof n) {
            if (this.f7027l) {
                g gVar = this.f7033r;
                Level level = Level.SEVERE;
                gVar.b(level, "SubscriberExceptionEvent subscriber " + qVar.f7090a.getClass() + " threw an exception", th);
                n nVar = (n) obj;
                g gVar2 = this.f7033r;
                gVar2.b(level, "Initial event " + nVar.f7069c + " caused exception in " + nVar.f7070d, nVar.f7068b);
            }
        } else if (!this.f7026k) {
            if (this.f7027l) {
                g gVar3 = this.f7033r;
                Level level2 = Level.SEVERE;
                gVar3.b(level2, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + qVar.f7090a.getClass(), th);
            }
            if (this.f7029n) {
                l(new n(this, th, obj, qVar.f7090a));
            }
        } else {
            throw new e("Invoking subscriber failed", th);
        }
    }

    private boolean j() {
        h hVar = this.f7020e;
        return hVar == null || hVar.b();
    }

    private static List<Class<?>> k(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f7015u;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    a(list, cls2.getInterfaces());
                }
                f7015u.put(cls, list);
            }
        }
        return list;
    }

    private void m(Object obj, C0107c cVar) {
        boolean z7;
        Class<?> cls = obj.getClass();
        if (this.f7031p) {
            List<Class<?>> k8 = k(cls);
            int size = k8.size();
            z7 = false;
            for (int i8 = 0; i8 < size; i8++) {
                z7 |= n(obj, cVar, k8.get(i8));
            }
        } else {
            z7 = n(obj, cVar, cls);
        }
        if (!z7) {
            if (this.f7028m) {
                g gVar = this.f7033r;
                Level level = Level.FINE;
                gVar.a(level, "No subscribers registered for event " + cls);
            }
            if (!(!this.f7030o || cls == i.class || cls == n.class)) {
                l(new i(this, obj));
            }
        }
    }

    private boolean n(Object obj, C0107c cVar, Class<?> cls) {
        CopyOnWriteArrayList<q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f7016a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<q> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            q next = it.next();
            cVar.f7040e = obj;
            cVar.f7039d = next;
            try {
                o(next, obj, cVar.f7038c);
                if (cVar.f7041f) {
                    return true;
                }
            } finally {
                cVar.f7040e = null;
                cVar.f7039d = null;
                cVar.f7041f = false;
            }
        }
        return true;
    }

    /* WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        if (r5 != null) goto L_0x004e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(i4.q r3, java.lang.Object r4, boolean r5) {
        /*
            r2 = this;
            int[] r0 = i4.c.b.f7035a
            i4.o r1 = r3.f7091b
            org.greenrobot.eventbus.ThreadMode r1 = r1.f7072b
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x0052
            r1 = 2
            if (r0 == r1) goto L_0x0049
            r1 = 3
            if (r0 == r1) goto L_0x0044
            r1 = 4
            if (r0 == r1) goto L_0x003c
            r5 = 5
            if (r0 != r5) goto L_0x0021
            i4.a r5 = r2.f7023h
            r5.a(r3, r4)
            goto L_0x0055
        L_0x0021:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Unknown thread mode: "
            r5.append(r0)
            i4.o r3 = r3.f7091b
            org.greenrobot.eventbus.ThreadMode r3 = r3.f7072b
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.<init>(r3)
            throw r4
        L_0x003c:
            if (r5 == 0) goto L_0x0052
            i4.b r5 = r2.f7022g
            r5.a(r3, r4)
            goto L_0x0055
        L_0x0044:
            i4.l r5 = r2.f7021f
            if (r5 == 0) goto L_0x0052
            goto L_0x004e
        L_0x0049:
            if (r5 == 0) goto L_0x004c
            goto L_0x0052
        L_0x004c:
            i4.l r5 = r2.f7021f
        L_0x004e:
            r5.a(r3, r4)
            goto L_0x0055
        L_0x0052:
            r2.i(r3, r4)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.c.o(i4.q, java.lang.Object, boolean):void");
    }

    private void q(Object obj, o oVar) {
        Class<?> cls = oVar.f7073c;
        q qVar = new q(obj, oVar);
        CopyOnWriteArrayList<q> copyOnWriteArrayList = this.f7016a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f7016a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(qVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i8 = 0; i8 <= size; i8++) {
            if (i8 == size || oVar.f7074d > copyOnWriteArrayList.get(i8).f7091b.f7074d) {
                copyOnWriteArrayList.add(i8, qVar);
                break;
            }
        }
        List<Class<?>> list = this.f7017b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f7017b.put(obj, list);
        }
        list.add(cls);
        if (!oVar.f7075e) {
            return;
        }
        if (this.f7031p) {
            for (Map.Entry<Class<?>, Object> entry : this.f7018c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    c(qVar, entry.getValue());
                }
            }
            return;
        }
        c(qVar, this.f7018c.get(cls));
    }

    private void s(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<q> copyOnWriteArrayList = this.f7016a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i8 = 0;
            while (i8 < size) {
                q qVar = copyOnWriteArrayList.get(i8);
                if (qVar.f7090a == obj) {
                    qVar.f7092c = false;
                    copyOnWriteArrayList.remove(i8);
                    i8--;
                    size--;
                }
                i8++;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public ExecutorService e() {
        return this.f7025j;
    }

    public g f() {
        return this.f7033r;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(j jVar) {
        Object obj = jVar.f7062a;
        q qVar = jVar.f7063b;
        j.b(jVar);
        if (qVar.f7092c) {
            i(qVar, obj);
        }
    }

    void i(q qVar, Object obj) {
        try {
            qVar.f7091b.f7071a.invoke(qVar.f7090a, obj);
        } catch (IllegalAccessException e8) {
            throw new IllegalStateException("Unexpected exception", e8);
        } catch (InvocationTargetException e9) {
            g(qVar, obj, e9.getCause());
        }
    }

    public void l(Object obj) {
        C0107c cVar = this.f7019d.get();
        List<Object> list = cVar.f7036a;
        list.add(obj);
        if (!cVar.f7037b) {
            cVar.f7038c = j();
            cVar.f7037b = true;
            if (!cVar.f7041f) {
                while (true) {
                    try {
                        if (!list.isEmpty()) {
                            m(list.remove(0), cVar);
                        } else {
                            return;
                        }
                    } finally {
                        cVar.f7037b = false;
                        cVar.f7038c = false;
                    }
                }
            } else {
                throw new e("Internal error. Abort state was not reset");
            }
        }
    }

    public void p(Object obj) {
        if (!j4.b.c() || j4.b.a()) {
            List<o> a8 = this.f7024i.a(obj.getClass());
            synchronized (this) {
                for (o oVar : a8) {
                    q(obj, oVar);
                }
            }
            return;
        }
        throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
    }

    public synchronized void r(Object obj) {
        List<Class<?>> list = this.f7017b.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                s(obj, cls);
            }
            this.f7017b.remove(obj);
        } else {
            g gVar = this.f7033r;
            Level level = Level.WARNING;
            gVar.a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f7032q + ", eventInheritance=" + this.f7031p + "]";
    }
}

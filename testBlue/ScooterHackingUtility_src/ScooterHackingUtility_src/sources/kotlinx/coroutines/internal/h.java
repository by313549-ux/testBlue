package kotlinx.coroutines.internal;

import e3.l;
import f3.j;
import f3.k;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m3.z;
import u2.k;
import u2.r;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7418a = d(Throwable.class, -1);

    /* renamed from: b  reason: collision with root package name */
    private static final ReentrantReadWriteLock f7419b = new ReentrantReadWriteLock();

    /* renamed from: c  reason: collision with root package name */
    private static final WeakHashMap<Class<? extends Throwable>, l<Throwable, Throwable>> f7420c = new WeakHashMap<>();

    /* loaded from: classes.dex */
    public static final class a extends k implements l<Throwable, Throwable> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Constructor f7421c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Constructor constructor) {
            super(1);
            this.f7421c = constructor;
        }

        /* renamed from: a */
        public final Throwable t(Throwable th) {
            Object obj;
            Object newInstance;
            try {
                k.a aVar = u2.k.f10468a;
                newInstance = this.f7421c.newInstance(th.getMessage(), th);
            } catch (Throwable th2) {
                k.a aVar2 = u2.k.f10468a;
                obj = u2.k.a(u2.l.a(th2));
            }
            if (newInstance != null) {
                obj = u2.k.a((Throwable) newInstance);
                if (u2.k.d(obj)) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends f3.k implements l<Throwable, Throwable> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Constructor f7422c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor constructor) {
            super(1);
            this.f7422c = constructor;
        }

        /* renamed from: a */
        public final Throwable t(Throwable th) {
            Object obj;
            Object newInstance;
            try {
                k.a aVar = u2.k.f10468a;
                newInstance = this.f7422c.newInstance(th);
            } catch (Throwable th2) {
                k.a aVar2 = u2.k.f10468a;
                obj = u2.k.a(u2.l.a(th2));
            }
            if (newInstance != null) {
                obj = u2.k.a((Throwable) newInstance);
                if (u2.k.d(obj)) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends f3.k implements l<Throwable, Throwable> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Constructor f7423c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Constructor constructor) {
            super(1);
            this.f7423c = constructor;
        }

        /* renamed from: a */
        public final Throwable t(Throwable th) {
            Object obj;
            Object newInstance;
            try {
                k.a aVar = u2.k.f10468a;
                newInstance = this.f7423c.newInstance(th.getMessage());
            } catch (Throwable th2) {
                k.a aVar2 = u2.k.f10468a;
                obj = u2.k.a(u2.l.a(th2));
            }
            if (newInstance != null) {
                Throwable th3 = (Throwable) newInstance;
                th3.initCause(th);
                obj = u2.k.a(th3);
                if (u2.k.d(obj)) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends f3.k implements l<Throwable, Throwable> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Constructor f7424c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Constructor constructor) {
            super(1);
            this.f7424c = constructor;
        }

        /* renamed from: a */
        public final Throwable t(Throwable th) {
            Object obj;
            Object newInstance;
            try {
                k.a aVar = u2.k.f10468a;
                newInstance = this.f7424c.newInstance(new Object[0]);
            } catch (Throwable th2) {
                k.a aVar2 = u2.k.f10468a;
                obj = u2.k.a(u2.l.a(th2));
            }
            if (newInstance != null) {
                Throwable th3 = (Throwable) newInstance;
                th3.initCause(th);
                obj = u2.k.a(th3);
                if (u2.k.d(obj)) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes.dex */
    public static final class e<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t8, T t9) {
            int a8;
            a8 = w2.b.a(Integer.valueOf(((Constructor) t9).getParameterTypes().length), Integer.valueOf(((Constructor) t8).getParameterTypes().length));
            return a8;
        }
    }

    /* loaded from: classes.dex */
    static final class f extends f3.k implements l {

        /* renamed from: c  reason: collision with root package name */
        public static final f f7425c = new f();

        f() {
            super(1);
        }

        /* renamed from: a */
        public final Void t(Throwable th) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    static final class g extends f3.k implements l {

        /* renamed from: c  reason: collision with root package name */
        public static final g f7426c = new g();

        g() {
            super(1);
        }

        /* renamed from: a */
        public final Void t(Throwable th) {
            return null;
        }
    }

    private static final l<Throwable, Throwable> a(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new d(constructor);
        }
        if (length == 1) {
            Class<?> cls = parameterTypes[0];
            if (j.a(cls, Throwable.class)) {
                return new b(constructor);
            }
            if (j.a(cls, String.class)) {
                return new c(constructor);
            }
            return null;
        } else if (length == 2 && j.a(parameterTypes[0], String.class) && j.a(parameterTypes[1], Throwable.class)) {
            return new a(constructor);
        } else {
            return null;
        }
    }

    private static final int b(Class<?> cls, int i8) {
        do {
            int i9 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i9++;
                }
            }
            i8 += i9;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i8;
    }

    static /* synthetic */ int c(Class cls, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        return b(cls, i8);
    }

    private static final int d(Class<?> cls, int i8) {
        Object obj;
        d3.a.b(cls);
        try {
            k.a aVar = u2.k.f10468a;
            obj = u2.k.a(Integer.valueOf(c(cls, 0, 1, null)));
        } catch (Throwable th) {
            k.a aVar2 = u2.k.f10468a;
            obj = u2.k.a(u2.l.a(th));
        }
        obj = Integer.valueOf(i8);
        if (u2.k.d(obj)) {
        }
        return ((Number) obj).intValue();
    }

    public static final <E extends Throwable> E e(E e8) {
        Object obj;
        List A;
        Object obj2 = null;
        if (e8 instanceof z) {
            try {
                k.a aVar = u2.k.f10468a;
                obj = u2.k.a(((z) e8).a());
            } catch (Throwable th) {
                k.a aVar2 = u2.k.f10468a;
                obj = u2.k.a(u2.l.a(th));
            }
            if (!u2.k.d(obj)) {
                obj2 = obj;
            }
            return (E) ((Throwable) obj2);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f7419b;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        readLock.lock();
        try {
            l<Throwable, Throwable> lVar = f7420c.get(e8.getClass());
            if (lVar != null) {
                return (E) lVar.t(e8);
            }
            int i8 = 0;
            if (f7418a != d(e8.getClass(), 0)) {
                ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i9 = 0; i9 < readHoldCount; i9++) {
                    readLock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    f7420c.put(e8.getClass(), f.f7425c);
                    r rVar = r.f10475a;
                    return null;
                } finally {
                    while (i8 < readHoldCount) {
                        readLock2.lock();
                        i8++;
                    }
                    writeLock.unlock();
                }
            } else {
                A = v2.h.A(e8.getClass().getConstructors(), new e());
                Iterator it = A.iterator();
                l<Throwable, Throwable> lVar2 = null;
                while (it.hasNext() && (lVar2 = a((Constructor) it.next())) == null) {
                }
                ReentrantReadWriteLock reentrantReadWriteLock2 = f7419b;
                ReentrantReadWriteLock.ReadLock readLock3 = reentrantReadWriteLock2.readLock();
                int readHoldCount2 = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
                for (int i10 = 0; i10 < readHoldCount2; i10++) {
                    readLock3.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                writeLock2.lock();
                try {
                    f7420c.put(e8.getClass(), lVar2 != null ? lVar2 : g.f7426c);
                    r rVar2 = r.f10475a;
                    while (i8 < readHoldCount2) {
                        readLock3.lock();
                        i8++;
                    }
                    writeLock2.unlock();
                    if (lVar2 != null) {
                        return (E) lVar2.t(e8);
                    }
                    return null;
                } finally {
                    while (i8 < readHoldCount2) {
                        readLock3.lock();
                        i8++;
                    }
                    writeLock2.unlock();
                }
            }
        } finally {
            readLock.unlock();
        }
    }
}

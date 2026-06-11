package kotlinx.coroutines.internal;

import java.util.ArrayDeque;
import java.util.Objects;
import l3.p;
import m3.l0;
import u2.j;
import u2.k;
import u2.l;
import u2.n;
import z2.e;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7457a;

    /* renamed from: b  reason: collision with root package name */
    private static final String f7458b;

    static {
        Object obj;
        Object obj2;
        try {
            k.a aVar = k.f10468a;
            obj = k.a(Class.forName("z2.a").getCanonicalName());
        } catch (Throwable th) {
            k.a aVar2 = k.f10468a;
            obj = k.a(l.a(th));
        }
        if (k.c(obj) != null) {
            obj = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f7457a = (String) obj;
        try {
            k.a aVar3 = k.f10468a;
            obj2 = k.a(x.class.getCanonicalName());
        } catch (Throwable th2) {
            k.a aVar4 = k.f10468a;
            obj2 = k.a(l.a(th2));
        }
        if (k.c(obj2) != null) {
            obj2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f7458b = (String) obj2;
    }

    public static final /* synthetic */ Throwable a(Throwable th, e eVar) {
        return j(th, eVar);
    }

    public static final StackTraceElement b(String str) {
        return new StackTraceElement("\b\b\b(" + str, "\b", "\b", -1);
    }

    private static final <E extends Throwable> j<E, StackTraceElement[]> c(E e8) {
        boolean z7;
        Throwable cause = e8.getCause();
        if (cause == null || !f3.j.a(cause.getClass(), e8.getClass())) {
            return n.a(e8, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = e8.getStackTrace();
        int length = stackTrace.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                z7 = false;
                break;
            } else if (h(stackTrace[i8])) {
                z7 = true;
                break;
            } else {
                i8++;
            }
        }
        return z7 ? n.a(cause, stackTrace) : n.a(e8, new StackTraceElement[0]);
    }

    private static final <E extends Throwable> E d(E e8, E e9, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(b("Coroutine boundary"));
        StackTraceElement[] stackTrace = e8.getStackTrace();
        int g8 = g(stackTrace, f7457a);
        int i8 = 0;
        if (g8 == -1) {
            Object[] array = arrayDeque.toArray(new StackTraceElement[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            e9.setStackTrace((StackTraceElement[]) array);
            return e9;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + g8];
        for (int i9 = 0; i9 < g8; i9++) {
            stackTraceElementArr[i9] = stackTrace[i9];
        }
        for (StackTraceElement stackTraceElement : arrayDeque) {
            stackTraceElementArr[g8 + i8] = stackTraceElement;
            i8++;
        }
        e9.setStackTrace(stackTraceElementArr);
        return e9;
    }

    private static final ArrayDeque<StackTraceElement> e(e eVar) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement u8 = eVar.u();
        if (u8 != null) {
            arrayDeque.add(u8);
        }
        while (true) {
            eVar = eVar.i();
            if (eVar == null) {
                return arrayDeque;
            }
            StackTraceElement u9 = eVar.u();
            if (u9 != null) {
                arrayDeque.add(u9);
            }
        }
    }

    private static final boolean f(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && f3.j.a(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && f3.j.a(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && f3.j.a(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    private static final int g(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (f3.j.a(str, stackTraceElementArr[i8].getClassName())) {
                return i8;
            }
        }
        return -1;
    }

    public static final boolean h(StackTraceElement stackTraceElement) {
        boolean x7;
        x7 = p.x(stackTraceElement.getClassName(), "\b\b\b", false, 2, null);
        return x7;
    }

    private static final void i(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                i8 = -1;
                break;
            } else if (h(stackTraceElementArr[i8])) {
                break;
            } else {
                i8++;
            }
        }
        int i9 = i8 + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (length2 >= i9) {
            while (true) {
                if (f(stackTraceElementArr[length2], arrayDeque.getLast())) {
                    arrayDeque.removeLast();
                }
                arrayDeque.addFirst(stackTraceElementArr[length2]);
                if (length2 != i9) {
                    length2--;
                } else {
                    return;
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> E j(E e8, e eVar) {
        j c8 = c(e8);
        Throwable th = (Throwable) c8.a();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) c8.c();
        Throwable e9 = h.e(th);
        if (e9 == null || (!f3.j.a(e9.getMessage(), th.getMessage()))) {
            return e8;
        }
        ArrayDeque<StackTraceElement> e10 = e(eVar);
        if (e10.isEmpty()) {
            return e8;
        }
        if (th != e8) {
            i(stackTraceElementArr, e10);
        }
        return (E) d(th, e9, e10);
    }

    public static final <E extends Throwable> E k(E e8) {
        Throwable e9;
        return (l0.d() && (e9 = h.e(e8)) != null) ? (E) l(e9) : e8;
    }

    private static final <E extends Throwable> E l(E e8) {
        StackTraceElement[] stackTrace = e8.getStackTrace();
        int length = stackTrace.length;
        int g8 = g(stackTrace, f7458b);
        int i8 = g8 + 1;
        int g9 = g(stackTrace, f7457a);
        int i9 = 0;
        int i10 = (length - g8) - (g9 == -1 ? 0 : length - g9);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i10];
        while (i9 < i10) {
            stackTraceElementArr[i9] = i9 == 0 ? b("Coroutine boundary") : stackTrace[(i8 + i9) - 1];
            i9++;
        }
        e8.setStackTrace(stackTraceElementArr);
        return e8;
    }

    public static final <E extends Throwable> E m(E e8) {
        E e9 = (E) e8.getCause();
        if (e9 != null) {
            boolean z7 = true;
            if (!(!f3.j.a(e9.getClass(), e8.getClass()))) {
                StackTraceElement[] stackTrace = e8.getStackTrace();
                int length = stackTrace.length;
                int i8 = 0;
                while (true) {
                    if (i8 >= length) {
                        z7 = false;
                        break;
                    } else if (h(stackTrace[i8])) {
                        break;
                    } else {
                        i8++;
                    }
                }
                if (z7) {
                    return e9;
                }
            }
        }
        return e8;
    }
}

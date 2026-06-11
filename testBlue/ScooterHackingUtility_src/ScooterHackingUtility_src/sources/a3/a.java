package a3;

import f3.j;
import h3.b;
import h3.c;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class a {

    /* INFO: Access modifiers changed from: private */
    /* renamed from: a3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0004a {

        /* renamed from: a  reason: collision with root package name */
        public static final Method f18a;

        /* renamed from: b  reason: collision with root package name */
        public static final Method f19b;

        /* renamed from: c  reason: collision with root package name */
        public static final C0004a f20c = new C0004a();

        /* WARN: Removed duplicated region for block: B:12:0x0046 A[LOOP:0: B:3:0x0015->B:12:0x0046, LOOP_END] */
        /* WARN: Removed duplicated region for block: B:22:0x004a A[EDGE_INSN: B:22:0x004a->B:14:0x004a ?: BREAK  , SYNTHETIC] */
        static {
            /*
                a3.a$a r0 = new a3.a$a
                r0.<init>()
                a3.a.C0004a.f20c = r0
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableMethods"
                f3.j.c(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L_0x0015:
                java.lang.String r5 = "it"
                r6 = 0
                if (r4 >= r2) goto L_0x0049
                r7 = r1[r4]
                f3.j.c(r7, r5)
                java.lang.String r8 = r7.getName()
                java.lang.String r9 = "addSuppressed"
                boolean r8 = f3.j.a(r8, r9)
                if (r8 == 0) goto L_0x0042
                java.lang.Class[] r8 = r7.getParameterTypes()
                java.lang.String r9 = "it.parameterTypes"
                f3.j.c(r8, r9)
                java.lang.Object r8 = v2.d.x(r8)
                java.lang.Class r8 = (java.lang.Class) r8
                boolean r8 = f3.j.a(r8, r0)
                if (r8 == 0) goto L_0x0042
                r8 = 1
                goto L_0x0043
            L_0x0042:
                r8 = 0
            L_0x0043:
                if (r8 == 0) goto L_0x0046
                goto L_0x004a
            L_0x0046:
                int r4 = r4 + 1
                goto L_0x0015
            L_0x0049:
                r7 = r6
            L_0x004a:
                a3.a.C0004a.f18a = r7
                int r0 = r1.length
            L_0x004d:
                if (r3 >= r0) goto L_0x0065
                r2 = r1[r3]
                f3.j.c(r2, r5)
                java.lang.String r4 = r2.getName()
                java.lang.String r7 = "getSuppressed"
                boolean r4 = f3.j.a(r4, r7)
                if (r4 == 0) goto L_0x0062
                r6 = r2
                goto L_0x0065
            L_0x0062:
                int r3 = r3 + 1
                goto L_0x004d
            L_0x0065:
                a3.a.C0004a.f19b = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: a3.a.C0004a.<clinit>():void");
        }

        private C0004a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        j.d(th, "cause");
        j.d(th2, "exception");
        Method method = C0004a.f18a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public c b() {
        return new b();
    }
}

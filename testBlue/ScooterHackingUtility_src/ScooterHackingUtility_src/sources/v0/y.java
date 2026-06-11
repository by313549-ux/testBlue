package v0;

import android.animation.LayoutTransition;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
class y {

    /* renamed from: a  reason: collision with root package name */
    private static LayoutTransition f10741a;

    /* renamed from: b  reason: collision with root package name */
    private static Field f10742b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f10743c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f10744d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f10745e;

    /* loaded from: classes.dex */
    static class a extends LayoutTransition {
        a() {
        }

        @Override // android.animation.LayoutTransition
        public boolean isChangingLayout() {
            return true;
        }
    }

    private static void a(LayoutTransition layoutTransition) {
        if (!f10745e) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                f10744d = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            }
            f10745e = true;
        }
        Method method = f10744d;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Removed duplicated region for block: B:29:0x0081  */
    /* WARN: Removed duplicated region for block: B:32:0x008e  */
    /* WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.view.ViewGroup r5, boolean r6) {
        /*
            android.animation.LayoutTransition r0 = v0.y.f10741a
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L_0x0028
            v0.y$a r0 = new v0.y$a
            r0.<init>()
            v0.y.f10741a = r0
            r4 = 2
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = v0.y.f10741a
            r0.setAnimator(r2, r3)
            android.animation.LayoutTransition r0 = v0.y.f10741a
            r0.setAnimator(r1, r3)
            android.animation.LayoutTransition r0 = v0.y.f10741a
            r4 = 3
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = v0.y.f10741a
            r4 = 4
            r0.setAnimator(r4, r3)
        L_0x0028:
            if (r6 == 0) goto L_0x0048
            android.animation.LayoutTransition r6 = r5.getLayoutTransition()
            if (r6 == 0) goto L_0x0042
            boolean r0 = r6.isRunning()
            if (r0 == 0) goto L_0x0039
            a(r6)
        L_0x0039:
            android.animation.LayoutTransition r0 = v0.y.f10741a
            if (r6 == r0) goto L_0x0042
            int r0 = v0.j.d_res_0x7f0a02fb
            r5.setTag(r0, r6)
        L_0x0042:
            android.animation.LayoutTransition r6 = v0.y.f10741a
            r5.setLayoutTransition(r6)
            goto L_0x0094
        L_0x0048:
            r5.setLayoutTransition(r3)
            boolean r6 = v0.y.f10743c
            java.lang.String r0 = "ViewGroupUtilsApi14"
            if (r6 != 0) goto L_0x0066
            java.lang.Class<android.view.ViewGroup> r6 = android.view.ViewGroup.class
            java.lang.String r4 = "mLayoutSuppressed"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r4)     // Catch: NoSuchFieldException -> 0x005f
            v0.y.f10742b = r6     // Catch: NoSuchFieldException -> 0x005f
            r6.setAccessible(r1)     // Catch: NoSuchFieldException -> 0x005f
            goto L_0x0064
        L_0x005f:
            java.lang.String r6 = "Failed to access mLayoutSuppressed field by reflection"
            android.util.Log.i(r0, r6)
        L_0x0064:
            v0.y.f10743c = r1
        L_0x0066:
            java.lang.reflect.Field r6 = v0.y.f10742b
            if (r6 == 0) goto L_0x007f
            boolean r6 = r6.getBoolean(r5)     // Catch: IllegalAccessException -> 0x007a
            if (r6 == 0) goto L_0x0078
            java.lang.reflect.Field r1 = v0.y.f10742b     // Catch: IllegalAccessException -> 0x0076
            r1.setBoolean(r5, r2)     // Catch: IllegalAccessException -> 0x0076
            goto L_0x0078
        L_0x0076:
            r2 = r6
            goto L_0x007a
        L_0x0078:
            r2 = r6
            goto L_0x007f
        L_0x007a:
            java.lang.String r6 = "Failed to get mLayoutSuppressed field by reflection"
            android.util.Log.i(r0, r6)
        L_0x007f:
            if (r2 == 0) goto L_0x0084
            r5.requestLayout()
        L_0x0084:
            int r6 = v0.j.d_res_0x7f0a02fb
            java.lang.Object r0 = r5.getTag(r6)
            android.animation.LayoutTransition r0 = (android.animation.LayoutTransition) r0
            if (r0 == 0) goto L_0x0094
            r5.setTag(r6, r3)
            r5.setLayoutTransition(r0)
        L_0x0094:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.y.b(android.view.ViewGroup, boolean):void");
    }
}

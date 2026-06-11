package f0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6486a;

    /* loaded from: classes.dex */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        final d f6487a;

        a(d dVar) {
            this.f6487a = dVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i8) {
            c b8 = this.f6487a.b(i8);
            if (b8 == null) {
                return null;
            }
            return b8.x0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i8) {
            List<c> c8 = this.f6487a.c(str, i8);
            if (c8 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c8.size();
            for (int i9 = 0; i9 < size; i9++) {
                arrayList.add(c8.get(i9).x0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i8, int i9, Bundle bundle) {
            return this.f6487a.f(i8, i9, bundle);
        }
    }

    /* loaded from: classes.dex */
    static class b extends a {
        b(d dVar) {
            super(dVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i8) {
            c d8 = this.f6487a.d(i8);
            if (d8 == null) {
                return null;
            }
            return d8.x0();
        }
    }

    /* loaded from: classes.dex */
    static class c extends b {
        c(d dVar) {
            super(dVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i8, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f6487a.a(i8, c.y0(accessibilityNodeInfo), str, bundle);
        }
    }

    public d() {
        int i8 = Build.VERSION.SDK_INT;
        this.f6486a = i8 >= 26 ? new c(this) : i8 >= 19 ? new b(this) : i8 >= 16 ? new a(this) : null;
    }

    public d(Object obj) {
        this.f6486a = obj;
    }

    public void a(int i8, c cVar, String str, Bundle bundle) {
    }

    public c b(int i8) {
        return null;
    }

    public List<c> c(String str, int i8) {
        return null;
    }

    public c d(int i8) {
        return null;
    }

    public Object e() {
        return this.f6486a;
    }

    public boolean f(int i8, int i9, Bundle bundle) {
        return false;
    }
}

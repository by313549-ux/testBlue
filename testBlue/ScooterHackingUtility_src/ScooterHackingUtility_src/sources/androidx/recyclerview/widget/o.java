package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    final a f3208a;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(a.b bVar);

        a.b b(int i8, int i9, int i10, Object obj);
    }

    /* INFO: Access modifiers changed from: package-private */
    public o(a aVar) {
        this.f3208a = aVar;
    }

    private int a(List<a.b> list) {
        boolean z7 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f3026a != 8) {
                z7 = true;
            } else if (z7) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<a.b> list, int i8, a.b bVar, int i9, a.b bVar2) {
        int i10 = bVar.f3029d;
        int i11 = bVar2.f3027b;
        int i12 = i10 < i11 ? -1 : 0;
        int i13 = bVar.f3027b;
        if (i13 < i11) {
            i12++;
        }
        if (i11 <= i13) {
            bVar.f3027b = i13 + bVar2.f3029d;
        }
        int i14 = bVar2.f3027b;
        if (i14 <= i10) {
            bVar.f3029d = i10 + bVar2.f3029d;
        }
        bVar2.f3027b = i14 + i12;
        list.set(i8, bVar2);
        list.set(i9, bVar);
    }

    private void d(List<a.b> list, int i8, int i9) {
        a.b bVar = list.get(i8);
        a.b bVar2 = list.get(i9);
        int i10 = bVar2.f3026a;
        if (i10 == 1) {
            c(list, i8, bVar, i9, bVar2);
        } else if (i10 == 2) {
            e(list, i8, bVar, i9, bVar2);
        } else if (i10 == 4) {
            f(list, i8, bVar, i9, bVar2);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(List<a.b> list) {
        while (true) {
            int a8 = a(list);
            if (a8 != -1) {
                d(list, a8, a8 + 1);
            } else {
                return;
            }
        }
    }

    /* WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
        if (r0 > r14.f3027b) goto L_0x00c9;
     */
    /* WARN: Code restructure failed: missing block: B:58:0x00c7, code lost:
        if (r0 >= r14.f3027b) goto L_0x00c9;
     */
    /* WARN: Code restructure failed: missing block: B:59:0x00c9, code lost:
        r12.f3029d = r0 - r14.f3029d;
     */
    /* WARN: Code restructure failed: missing block: B:60:0x00ce, code lost:
        r10.set(r11, r14);
     */
    /* WARN: Code restructure failed: missing block: B:61:0x00d5, code lost:
        if (r12.f3027b == r12.f3029d) goto L_0x00db;
     */
    /* WARN: Code restructure failed: missing block: B:62:0x00d7, code lost:
        r10.set(r13, r12);
     */
    /* WARN: Code restructure failed: missing block: B:63:0x00db, code lost:
        r10.remove(r13);
     */
    /* WARN: Code restructure failed: missing block: B:64:0x00de, code lost:
        if (r6 == null) goto L_?;
     */
    /* WARN: Code restructure failed: missing block: B:65:0x00e0, code lost:
        r10.add(r11, r6);
     */
    /* WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
        return;
     */
    /* WARN: Code restructure failed: missing block: B:68:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void e(java.util.List<androidx.recyclerview.widget.a.b> r10, int r11, androidx.recyclerview.widget.a.b r12, int r13, androidx.recyclerview.widget.a.b r14) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.o.e(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }

    /* WARN: Removed duplicated region for block: B:11:0x0027  */
    /* WARN: Removed duplicated region for block: B:12:0x002b  */
    /* WARN: Removed duplicated region for block: B:17:0x0048  */
    /* WARN: Removed duplicated region for block: B:18:0x004c  */
    /* WARN: Removed duplicated region for block: B:20:0x0056  */
    /* WARN: Removed duplicated region for block: B:22:0x005b  */
    /* WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void f(java.util.List<androidx.recyclerview.widget.a.b> r9, int r10, androidx.recyclerview.widget.a.b r11, int r12, androidx.recyclerview.widget.a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f3029d
            int r1 = r13.f3027b
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto L_0x000d
            int r1 = r1 - r4
            r13.f3027b = r1
            goto L_0x0020
        L_0x000d:
            int r5 = r13.f3029d
            int r1 = r1 + r5
            if (r0 >= r1) goto L_0x0020
            int r5 = r5 - r4
            r13.f3029d = r5
            androidx.recyclerview.widget.o$a r0 = r8.f3208a
            int r1 = r11.f3027b
            java.lang.Object r5 = r13.f3028c
            androidx.recyclerview.widget.a$b r0 = r0.b(r2, r1, r4, r5)
            goto L_0x0021
        L_0x0020:
            r0 = r3
        L_0x0021:
            int r1 = r11.f3027b
            int r5 = r13.f3027b
            if (r1 > r5) goto L_0x002b
            int r5 = r5 + r4
            r13.f3027b = r5
            goto L_0x0041
        L_0x002b:
            int r6 = r13.f3029d
            int r7 = r5 + r6
            if (r1 >= r7) goto L_0x0041
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.o$a r3 = r8.f3208a
            int r1 = r1 + r4
            java.lang.Object r4 = r13.f3028c
            androidx.recyclerview.widget.a$b r3 = r3.b(r2, r1, r5, r4)
            int r1 = r13.f3029d
            int r1 = r1 - r5
            r13.f3029d = r1
        L_0x0041:
            r9.set(r12, r11)
            int r11 = r13.f3029d
            if (r11 <= 0) goto L_0x004c
            r9.set(r10, r13)
            goto L_0x0054
        L_0x004c:
            r9.remove(r10)
            androidx.recyclerview.widget.o$a r11 = r8.f3208a
            r11.a(r13)
        L_0x0054:
            if (r0 == 0) goto L_0x0059
            r9.add(r10, r0)
        L_0x0059:
            if (r3 == 0) goto L_0x005e
            r9.add(r10, r3)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.o.f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}

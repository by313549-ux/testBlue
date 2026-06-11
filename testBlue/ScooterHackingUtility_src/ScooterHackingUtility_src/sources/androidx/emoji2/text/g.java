package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.d;
import androidx.emoji2.text.l;
import java.util.Arrays;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final d.i f2199a;

    /* renamed from: b  reason: collision with root package name */
    private final l f2200b;

    /* renamed from: c  reason: collision with root package name */
    private d.AbstractC0034d f2201c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f2202d;

    /* renamed from: e  reason: collision with root package name */
    private final int[] f2203e;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        static int a(CharSequence charSequence, int i8, int i9) {
            int length = charSequence.length();
            if (i8 < 0 || length < i8 || i9 < 0) {
                return -1;
            }
            while (true) {
                boolean z7 = false;
                while (i9 != 0) {
                    i8--;
                    if (i8 < 0) {
                        return z7 ? -1 : 0;
                    }
                    char charAt = charSequence.charAt(i8);
                    if (z7) {
                        if (!Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i9--;
                    } else if (!Character.isSurrogate(charAt)) {
                        i9--;
                    } else if (Character.isHighSurrogate(charAt)) {
                        return -1;
                    } else {
                        z7 = true;
                    }
                }
                return i8;
            }
        }

        static int b(CharSequence charSequence, int i8, int i9) {
            int length = charSequence.length();
            if (i8 < 0 || length < i8 || i9 < 0) {
                return -1;
            }
            while (true) {
                boolean z7 = false;
                while (i9 != 0) {
                    if (i8 < length) {
                        char charAt = charSequence.charAt(i8);
                        if (z7) {
                            if (!Character.isLowSurrogate(charAt)) {
                                return -1;
                            }
                            i9--;
                            i8++;
                        } else if (!Character.isSurrogate(charAt)) {
                            i9--;
                            i8++;
                        } else if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        } else {
                            i8++;
                            z7 = true;
                        }
                    } else if (z7) {
                        return -1;
                    } else {
                        return length;
                    }
                }
                return i8;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b implements d.AbstractC0034d {

        /* renamed from: b  reason: collision with root package name */
        private static final ThreadLocal<StringBuilder> f2204b = new ThreadLocal<>();

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f2205a;

        /* INFO: Access modifiers changed from: package-private */
        public b() {
            TextPaint textPaint = new TextPaint();
            this.f2205a = textPaint;
            textPaint.setTextSize(10.0f);
        }

        private static StringBuilder b() {
            ThreadLocal<StringBuilder> threadLocal = f2204b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            return threadLocal.get();
        }

        @Override // androidx.emoji2.text.d.AbstractC0034d
        public boolean a(CharSequence charSequence, int i8, int i9, int i10) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 23 && i10 > i11) {
                return false;
            }
            StringBuilder b8 = b();
            b8.setLength(0);
            while (i8 < i9) {
                b8.append(charSequence.charAt(i8));
                i8++;
            }
            return x.c.a(this.f2205a, b8.toString());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private int f2206a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final l.a f2207b;

        /* renamed from: c  reason: collision with root package name */
        private l.a f2208c;

        /* renamed from: d  reason: collision with root package name */
        private l.a f2209d;

        /* renamed from: e  reason: collision with root package name */
        private int f2210e;

        /* renamed from: f  reason: collision with root package name */
        private int f2211f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f2212g;

        /* renamed from: h  reason: collision with root package name */
        private final int[] f2213h;

        c(l.a aVar, boolean z7, int[] iArr) {
            this.f2207b = aVar;
            this.f2208c = aVar;
            this.f2212g = z7;
            this.f2213h = iArr;
        }

        private static boolean d(int i8) {
            return i8 == 65039;
        }

        private static boolean f(int i8) {
            return i8 == 65038;
        }

        private int g() {
            this.f2206a = 1;
            this.f2208c = this.f2207b;
            this.f2211f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f2208c.b().j() || d(this.f2210e)) {
                return true;
            }
            if (this.f2212g) {
                if (this.f2213h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f2213h, this.f2208c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i8) {
            l.a a8 = this.f2208c.a(i8);
            int i9 = 3;
            if (this.f2206a != 2) {
                if (a8 != null) {
                    this.f2206a = 2;
                    this.f2208c = a8;
                    this.f2211f = 1;
                    i9 = 2;
                }
                i9 = g();
            } else {
                if (a8 != null) {
                    this.f2208c = a8;
                    this.f2211f++;
                } else {
                    if (!f(i8)) {
                        if (!d(i8)) {
                            if (this.f2208c.b() != null && (this.f2211f != 1 || h())) {
                                this.f2209d = this.f2208c;
                                g();
                            }
                        }
                    }
                    i9 = g();
                }
                i9 = 2;
            }
            this.f2210e = i8;
            return i9;
        }

        f b() {
            return this.f2208c.b();
        }

        f c() {
            return this.f2209d.b();
        }

        boolean e() {
            return this.f2206a == 2 && this.f2208c.b() != null && (this.f2211f > 1 || h());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public g(l lVar, d.i iVar, d.AbstractC0034d dVar, boolean z7, int[] iArr) {
        this.f2199a = iVar;
        this.f2200b = lVar;
        this.f2201c = dVar;
        this.f2202d = z7;
        this.f2203e = iArr;
    }

    private void a(Spannable spannable, f fVar, int i8, int i9) {
        spannable.setSpan(this.f2199a.a(fVar), i8, i9, 33);
    }

    private static boolean b(Editable editable, KeyEvent keyEvent, boolean z7) {
        h[] hVarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (hVarArr = (h[]) editable.getSpans(selectionStart, selectionEnd, h.class)) != null && hVarArr.length > 0) {
            for (h hVar : hVarArr) {
                int spanStart = editable.getSpanStart(hVar);
                int spanEnd = editable.getSpanEnd(hVar);
                if ((z7 && spanStart == selectionStart) || ((!z7 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean c(InputConnection inputConnection, Editable editable, int i8, int i9, boolean z7) {
        int i10;
        int i11;
        if (editable != null && inputConnection != null && i8 >= 0 && i9 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z7) {
                i11 = a.a(editable, selectionStart, Math.max(i8, 0));
                i10 = a.b(editable, selectionEnd, Math.max(i9, 0));
                if (i11 == -1 || i10 == -1) {
                    return false;
                }
            } else {
                i11 = Math.max(selectionStart - i8, 0);
                i10 = Math.min(selectionEnd + i9, editable.length());
            }
            h[] hVarArr = (h[]) editable.getSpans(i11, i10, h.class);
            if (hVarArr != null && hVarArr.length > 0) {
                for (h hVar : hVarArr) {
                    int spanStart = editable.getSpanStart(hVar);
                    int spanEnd = editable.getSpanEnd(hVar);
                    i11 = Math.min(spanStart, i11);
                    i10 = Math.max(spanEnd, i10);
                }
                int max = Math.max(i11, 0);
                int min = Math.min(i10, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max, min);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static boolean d(Editable editable, int i8, KeyEvent keyEvent) {
        if (!(i8 != 67 ? i8 != 112 ? false : b(editable, keyEvent, true) : b(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean e(CharSequence charSequence, int i8, int i9, f fVar) {
        if (fVar.d() == 0) {
            fVar.k(this.f2201c.a(charSequence, i8, i9, fVar.h()));
        }
        return fVar.d() == 2;
    }

    private static boolean f(int i8, int i9) {
        return i8 == -1 || i9 == -1 || i8 != i9;
    }

    private static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Code restructure failed: missing block: B:75:0x010f, code lost:
        ((androidx.emoji2.text.m) r10).d();
     */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:24:0x0042 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:7:0x000d, B:10:0x0012, B:12:0x0016, B:14:0x0025, B:15:0x002b, B:18:0x0031, B:20:0x003b, B:22:0x003e, B:24:0x0042, B:26:0x004e, B:27:0x0051, B:29:0x005e, B:35:0x006d, B:36:0x007b, B:40:0x0096, B:48:0x00a6, B:51:0x00b2, B:52:0x00b7, B:53:0x00c1, B:55:0x00c8, B:56:0x00cd, B:58:0x00d8, B:60:0x00df, B:64:0x00e9, B:67:0x00f5, B:68:0x00fb), top: B:81:0x000d }] */
    /* WARN: Removed duplicated region for block: B:67:0x00f5 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:7:0x000d, B:10:0x0012, B:12:0x0016, B:14:0x0025, B:15:0x002b, B:18:0x0031, B:20:0x003b, B:22:0x003e, B:24:0x0042, B:26:0x004e, B:27:0x0051, B:29:0x005e, B:35:0x006d, B:36:0x007b, B:40:0x0096, B:48:0x00a6, B:51:0x00b2, B:52:0x00b7, B:53:0x00c1, B:55:0x00c8, B:56:0x00cd, B:58:0x00d8, B:60:0x00df, B:64:0x00e9, B:67:0x00f5, B:68:0x00fb), top: B:81:0x000d }] */
    /* WARN: Removed duplicated region for block: B:70:0x0104  */
    /* WARN: Removed duplicated region for block: B:72:0x0107 A[DONT_GENERATE] */
    /* WARN: Removed duplicated region for block: B:94:0x00cd A[SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:98:0x009d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.CharSequence h(java.lang.CharSequence r10, int r11, int r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.g.h(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }
}

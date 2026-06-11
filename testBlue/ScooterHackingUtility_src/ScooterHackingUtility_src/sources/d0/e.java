package d0;

import java.util.Locale;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final d f5627c;

    /* renamed from: d  reason: collision with root package name */
    public static final d f5628d;

    /* renamed from: a  reason: collision with root package name */
    public static final d f5625a = new C0081e(null, false);

    /* renamed from: b  reason: collision with root package name */
    public static final d f5626b = new C0081e(null, true);

    /* renamed from: e  reason: collision with root package name */
    public static final d f5629e = new C0081e(a.f5631b, false);

    /* renamed from: f  reason: collision with root package name */
    public static final d f5630f = f.f5636b;

    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: b  reason: collision with root package name */
        static final a f5631b = new a(true);

        /* renamed from: a  reason: collision with root package name */
        private final boolean f5632a;

        private a(boolean z7) {
            this.f5632a = z7;
        }

        @Override // d0.e.c
        public int a(CharSequence charSequence, int i8, int i9) {
            int i10 = i9 + i8;
            boolean z7 = false;
            while (i8 < i10) {
                int a8 = e.a(Character.getDirectionality(charSequence.charAt(i8)));
                if (a8 != 0) {
                    if (a8 != 1) {
                        continue;
                        i8++;
                    } else if (!this.f5632a) {
                        return 1;
                    }
                } else if (this.f5632a) {
                    return 0;
                }
                z7 = true;
                i8++;
            }
            if (z7) {
                return this.f5632a ? 1 : 0;
            }
            return 2;
        }
    }

    /* loaded from: classes.dex */
    private static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        static final b f5633a = new b();

        private b() {
        }

        @Override // d0.e.c
        public int a(CharSequence charSequence, int i8, int i9) {
            int i10 = i9 + i8;
            int i11 = 2;
            while (i8 < i10 && i11 == 2) {
                i11 = e.b(Character.getDirectionality(charSequence.charAt(i8)));
                i8++;
            }
            return i11;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        int a(CharSequence charSequence, int i8, int i9);
    }

    /* loaded from: classes.dex */
    private static abstract class d implements d {

        /* renamed from: a  reason: collision with root package name */
        private final c f5634a;

        d(c cVar) {
            this.f5634a = cVar;
        }

        private boolean c(CharSequence charSequence, int i8, int i9) {
            int a8 = this.f5634a.a(charSequence, i8, i9);
            if (a8 == 0) {
                return true;
            }
            if (a8 != 1) {
                return b();
            }
            return false;
        }

        @Override // d0.d
        public boolean a(CharSequence charSequence, int i8, int i9) {
            if (charSequence != null && i8 >= 0 && i9 >= 0 && charSequence.length() - i9 >= i8) {
                return this.f5634a == null ? b() : c(charSequence, i8, i9);
            }
            throw new IllegalArgumentException();
        }

        protected abstract boolean b();
    }

    /* renamed from: d0.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0081e extends d {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f5635b;

        C0081e(c cVar, boolean z7) {
            super(cVar);
            this.f5635b = z7;
        }

        @Override // d0.e.d
        protected boolean b() {
            return this.f5635b;
        }
    }

    /* loaded from: classes.dex */
    private static class f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final f f5636b = new f();

        f() {
            super(null);
        }

        @Override // d0.e.d
        protected boolean b() {
            return f.b(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f5633a;
        f5627c = new C0081e(bVar, false);
        f5628d = new C0081e(bVar, true);
    }

    static int a(int i8) {
        if (i8 != 0) {
            return (i8 == 1 || i8 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i8) {
        if (i8 != 0) {
            if (i8 == 1 || i8 == 2) {
                return 0;
            }
            switch (i8) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}

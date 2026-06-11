package d7;

import f3.h;
import f3.j;
import u2.r;

/* loaded from: classes.dex */
public abstract class c {

    /* loaded from: classes.dex */
    public static final class a extends c {

        /* renamed from: a  reason: collision with root package name */
        private final r f5836a;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r rVar) {
            super(null);
            j.d(rVar, "unit");
            this.f5836a = rVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && j.a(this.f5836a, ((a) obj).f5836a);
        }

        public int hashCode() {
            return this.f5836a.hashCode();
        }

        public String toString() {
            return "Connected(unit=" + this.f5836a + ')';
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends c {

        /* renamed from: a  reason: collision with root package name */
        private final String f5837a;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            j.d(str, "messageId");
            this.f5837a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && j.a(this.f5837a, ((b) obj).f5837a);
        }

        public int hashCode() {
            return this.f5837a.hashCode();
        }

        public String toString() {
            return "RegFail(messageId=" + this.f5837a + ')';
        }
    }

    /* renamed from: d7.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0088c extends c {

        /* renamed from: a  reason: collision with root package name */
        private final String f5838a;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0088c(String str) {
            super(null);
            j.d(str, "log");
            this.f5838a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0088c) && j.a(this.f5838a, ((C0088c) obj).f5838a);
        }

        public int hashCode() {
            return this.f5838a.hashCode();
        }

        public String toString() {
            return "WriteLog(log=" + this.f5838a + ')';
        }
    }

    private c() {
    }

    public /* synthetic */ c(h hVar) {
        this();
    }
}

package t3;

import f3.h;
import f3.j;
import java.io.IOException;

/* loaded from: classes.dex */
public enum b0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    

    /* renamed from: m  reason: collision with root package name */
    public static final a f10143m = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f10144a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final b0 a(String str) {
            j.d(str, "protocol");
            b0 b0Var = b0.HTTP_1_0;
            if (!j.a(str, b0Var.f10144a)) {
                b0Var = b0.HTTP_1_1;
                if (!j.a(str, b0Var.f10144a)) {
                    b0Var = b0.H2_PRIOR_KNOWLEDGE;
                    if (!j.a(str, b0Var.f10144a)) {
                        b0Var = b0.HTTP_2;
                        if (!j.a(str, b0Var.f10144a)) {
                            b0Var = b0.SPDY_3;
                            if (!j.a(str, b0Var.f10144a)) {
                                b0Var = b0.QUIC;
                                if (!j.a(str, b0Var.f10144a)) {
                                    throw new IOException("Unexpected protocol: " + str);
                                }
                            }
                        }
                    }
                }
            }
            return b0Var;
        }
    }

    b0(String str) {
        this.f10144a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f10144a;
    }
}

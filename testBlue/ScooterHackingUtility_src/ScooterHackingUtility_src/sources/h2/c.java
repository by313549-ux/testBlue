package h2;

import b2.e;
import b2.v;
import b2.w;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
class c extends v<Timestamp> {

    /* renamed from: b  reason: collision with root package name */
    static final w f6857b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final v<Date> f6858a;

    /* loaded from: classes.dex */
    class a implements w {
        a() {
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            if (aVar.c() == Timestamp.class) {
                return new c(eVar.k(Date.class), null);
            }
            return null;
        }
    }

    private c(v<Date> vVar) {
        this.f6858a = vVar;
    }

    /* synthetic */ c(v vVar, a aVar) {
        this(vVar);
    }

    /* renamed from: e */
    public Timestamp b(j2.a aVar) {
        Date b8 = this.f6858a.b(aVar);
        if (b8 != null) {
            return new Timestamp(b8.getTime());
        }
        return null;
    }

    /* renamed from: f */
    public void d(j2.c cVar, Timestamp timestamp) {
        this.f6858a.d(cVar, timestamp);
    }
}

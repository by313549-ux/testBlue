package e2;

import b2.i;
import b2.q;
import b2.v;
import b2.w;
import c2.b;
import d2.c;
import i2.a;

/* loaded from: classes.dex */
public final class e implements w {

    /* renamed from: a  reason: collision with root package name */
    private final c f6304a;

    public e(c cVar) {
        this.f6304a = cVar;
    }

    @Override // b2.w
    public <T> v<T> a(b2.e eVar, a<T> aVar) {
        b bVar = (b) aVar.c().getAnnotation(b.class);
        if (bVar == null) {
            return null;
        }
        return (v<T>) b(this.f6304a, eVar, aVar, bVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public v<?> b(c cVar, b2.e eVar, a<?> aVar, b bVar) {
        v<?> vVar;
        Object a8 = cVar.a(a.a(bVar.value())).a();
        if (a8 instanceof v) {
            vVar = (v) a8;
        } else if (a8 instanceof w) {
            vVar = ((w) a8).a(eVar, aVar);
        } else {
            boolean z7 = a8 instanceof q;
            if (z7 || (a8 instanceof i)) {
                i iVar = null;
                q qVar = z7 ? (q) a8 : null;
                if (a8 instanceof i) {
                    iVar = (i) a8;
                }
                vVar = new l<>(qVar, iVar, eVar, aVar, null);
            } else {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a8.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
        }
        return (vVar == null || !bVar.nullSafe()) ? vVar : vVar.a();
    }
}

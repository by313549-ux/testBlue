package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import java.util.Map;

/* loaded from: classes.dex */
class FragmentManager$6 implements k {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f2312a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ s f2313b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ i f2314c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ n f2315d;

    @Override // androidx.lifecycle.k
    public void d(m mVar, i.b bVar) {
        Map map;
        Map map2;
        if (bVar == i.b.ON_START) {
            map2 = this.f2315d.f2475j;
            Bundle bundle = (Bundle) map2.get(this.f2312a);
            if (bundle != null) {
                this.f2313b.a(this.f2312a, bundle);
                this.f2315d.r(this.f2312a);
            }
        }
        if (bVar == i.b.ON_DESTROY) {
            this.f2314c.c(this);
            map = this.f2315d.f2476k;
            map.remove(this.f2312a);
        }
    }
}

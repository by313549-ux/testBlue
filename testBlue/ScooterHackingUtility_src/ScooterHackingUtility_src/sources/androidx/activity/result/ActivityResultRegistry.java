package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a  reason: collision with root package name */
    private Random f237a = new Random();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, String> f238b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final Map<String, Integer> f239c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, d> f240d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    ArrayList<String> f241e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    final transient Map<String, c<?>> f242f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    final Map<String, Object> f243g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    final Bundle f244h = new Bundle();

    /* loaded from: classes.dex */
    class a extends c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f249a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f250b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c.a f251c;

        a(String str, int i8, c.a aVar) {
            this.f249a = str;
            this.f250b = i8;
            this.f251c = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(I i8, androidx.core.app.b bVar) {
            ActivityResultRegistry.this.f241e.add(this.f249a);
            Integer num = ActivityResultRegistry.this.f239c.get(this.f249a);
            ActivityResultRegistry.this.f(num != null ? num.intValue() : this.f250b, this.f251c, i8, bVar);
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f249a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f253a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f254b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c.a f255c;

        b(String str, int i8, c.a aVar) {
            this.f253a = str;
            this.f254b = i8;
            this.f255c = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(I i8, androidx.core.app.b bVar) {
            ActivityResultRegistry.this.f241e.add(this.f253a);
            Integer num = ActivityResultRegistry.this.f239c.get(this.f253a);
            ActivityResultRegistry.this.f(num != null ? num.intValue() : this.f254b, this.f255c, i8, bVar);
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f253a);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c<O> {

        /* renamed from: a  reason: collision with root package name */
        final b<O> f257a;

        /* renamed from: b  reason: collision with root package name */
        final c.a<?, O> f258b;

        c(b<O> bVar, c.a<?, O> aVar) {
            this.f257a = bVar;
            this.f258b = aVar;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final i f259a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<k> f260b = new ArrayList<>();

        d(i iVar) {
            this.f259a = iVar;
        }

        void a(k kVar) {
            this.f259a.a(kVar);
            this.f260b.add(kVar);
        }

        void b() {
            Iterator<k> it = this.f260b.iterator();
            while (it.hasNext()) {
                this.f259a.c(it.next());
            }
            this.f260b.clear();
        }
    }

    private void a(int i8, String str) {
        this.f238b.put(Integer.valueOf(i8), str);
        this.f239c.put(str, Integer.valueOf(i8));
    }

    private <O> void d(String str, int i8, Intent intent, c<O> cVar) {
        b<O> bVar;
        if (cVar == null || (bVar = cVar.f257a) == null) {
            this.f243g.remove(str);
            this.f244h.putParcelable(str, new a(i8, intent));
            return;
        }
        bVar.a(cVar.f258b.c(i8, intent));
    }

    private int e() {
        int nextInt = this.f237a.nextInt(2147418112);
        while (true) {
            int i8 = nextInt + 65536;
            if (!this.f238b.containsKey(Integer.valueOf(i8))) {
                return i8;
            }
            nextInt = this.f237a.nextInt(2147418112);
        }
    }

    private int k(String str) {
        Integer num = this.f239c.get(str);
        if (num != null) {
            return num.intValue();
        }
        int e8 = e();
        a(e8, str);
        return e8;
    }

    public final boolean b(int i8, int i9, Intent intent) {
        String str = this.f238b.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        this.f241e.remove(str);
        d(str, i9, intent, this.f242f.get(str));
        return true;
    }

    public final <O> boolean c(int i8, @SuppressLint({"UnknownNullness"}) O o8) {
        b<?> bVar;
        String str = this.f238b.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        this.f241e.remove(str);
        c<?> cVar = this.f242f.get(str);
        if (cVar == null || (bVar = cVar.f257a) == null) {
            this.f244h.remove(str);
            this.f243g.put(str, o8);
            return true;
        }
        bVar.a(o8);
        return true;
    }

    public abstract <I, O> void f(int i8, c.a<I, O> aVar, @SuppressLint({"UnknownNullness"}) I i9, androidx.core.app.b bVar);

    public final void g(Bundle bundle) {
        if (bundle != null) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (!(stringArrayList == null || integerArrayList == null)) {
                this.f241e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                this.f237a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                this.f244h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                for (int i8 = 0; i8 < stringArrayList.size(); i8++) {
                    String str = stringArrayList.get(i8);
                    if (this.f239c.containsKey(str)) {
                        Integer remove = this.f239c.remove(str);
                        if (!this.f244h.containsKey(str)) {
                            this.f238b.remove(remove);
                        }
                    }
                    a(integerArrayList.get(i8).intValue(), stringArrayList.get(i8));
                }
            }
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f239c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f239c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f241e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f244h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f237a);
    }

    public final <I, O> c<I> i(final String str, m mVar, final c.a<I, O> aVar, final b<O> bVar) {
        i a8 = mVar.a();
        if (!a8.b().a(i.c.STARTED)) {
            int k8 = k(str);
            d dVar = this.f240d.get(str);
            if (dVar == null) {
                dVar = new d(a8);
            }
            dVar.a(new k() { // from class: androidx.activity.result.ActivityResultRegistry.1
                @Override // androidx.lifecycle.k
                public void d(m mVar2, i.b bVar2) {
                    if (i.b.ON_START.equals(bVar2)) {
                        ActivityResultRegistry.this.f242f.put(str, new c<>(bVar, aVar));
                        if (ActivityResultRegistry.this.f243g.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f243g.get(str);
                            ActivityResultRegistry.this.f243g.remove(str);
                            bVar.a(obj);
                        }
                        a aVar2 = (a) ActivityResultRegistry.this.f244h.getParcelable(str);
                        if (aVar2 != null) {
                            ActivityResultRegistry.this.f244h.remove(str);
                            bVar.a(aVar.c(aVar2.s(), aVar2.r()));
                        }
                    } else if (i.b.ON_STOP.equals(bVar2)) {
                        ActivityResultRegistry.this.f242f.remove(str);
                    } else if (i.b.ON_DESTROY.equals(bVar2)) {
                        ActivityResultRegistry.this.l(str);
                    }
                }
            });
            this.f240d.put(str, dVar);
            return new a(str, k8, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + mVar + " is attempting to register while current state is " + a8.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    /* WARN: Multi-variable type inference failed */
    public final <I, O> c<I> j(String str, c.a<I, O> aVar, b<O> bVar) {
        int k8 = k(str);
        this.f242f.put(str, new c<>(bVar, aVar));
        if (this.f243g.containsKey(str)) {
            Object obj = this.f243g.get(str);
            this.f243g.remove(str);
            bVar.a(obj);
        }
        a aVar2 = (a) this.f244h.getParcelable(str);
        if (aVar2 != null) {
            this.f244h.remove(str);
            bVar.a(aVar.c(aVar2.s(), aVar2.r()));
        }
        return new b(str, k8, aVar);
    }

    final void l(String str) {
        Integer remove;
        if (!this.f241e.contains(str) && (remove = this.f239c.remove(str)) != null) {
            this.f238b.remove(remove);
        }
        this.f242f.remove(str);
        if (this.f243g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f243g.get(str));
            this.f243g.remove(str);
        }
        if (this.f244h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f244h.getParcelable(str));
            this.f244h.remove(str);
        }
        d dVar = this.f240d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f240d.remove(str);
        }
    }
}

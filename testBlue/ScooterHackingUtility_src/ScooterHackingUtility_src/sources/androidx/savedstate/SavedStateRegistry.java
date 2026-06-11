package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import androidx.savedstate.Recreator;
import java.util.Map;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: b  reason: collision with root package name */
    private Bundle f3241b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3242c;

    /* renamed from: d  reason: collision with root package name */
    private Recreator.a f3243d;

    /* renamed from: a  reason: collision with root package name */
    private l.b<String, b> f3240a = new l.b<>();

    /* renamed from: e  reason: collision with root package name */
    boolean f3244e = true;

    /* loaded from: classes.dex */
    public interface a {
        void a(c cVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        Bundle a();
    }

    public Bundle a(String str) {
        if (this.f3242c) {
            Bundle bundle = this.f3241b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f3241b.remove(str);
            if (this.f3241b.isEmpty()) {
                this.f3241b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(i iVar, Bundle bundle) {
        if (!this.f3242c) {
            if (bundle != null) {
                this.f3241b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
            iVar.a(new k() { // from class: androidx.savedstate.SavedStateRegistry.1
                @Override // androidx.lifecycle.k
                public void d(m mVar, i.b bVar) {
                    SavedStateRegistry savedStateRegistry;
                    boolean z7;
                    if (bVar == i.b.ON_START) {
                        savedStateRegistry = SavedStateRegistry.this;
                        z7 = true;
                    } else if (bVar == i.b.ON_STOP) {
                        savedStateRegistry = SavedStateRegistry.this;
                        z7 = false;
                    } else {
                        return;
                    }
                    savedStateRegistry.f3244e = z7;
                }
            });
            this.f3242c = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3241b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        l.b<String, b>.d d8 = this.f3240a.d();
        while (d8.hasNext()) {
            Map.Entry next = d8.next();
            bundle2.putBundle((String) next.getKey(), ((b) next.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public void d(String str, b bVar) {
        if (this.f3240a.g(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void e(Class<? extends a> cls) {
        if (this.f3244e) {
            if (this.f3243d == null) {
                this.f3243d = new Recreator.a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f3243d.b(cls.getName());
            } catch (NoSuchMethodException e8) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e8);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }
}

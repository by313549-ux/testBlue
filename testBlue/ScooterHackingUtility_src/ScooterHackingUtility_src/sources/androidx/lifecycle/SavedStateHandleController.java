package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.c;

/* loaded from: classes.dex */
final class SavedStateHandleController implements k {

    /* renamed from: a  reason: collision with root package name */
    private final String f2679a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2680b = false;

    /* renamed from: c  reason: collision with root package name */
    private final w f2681c;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a implements SavedStateRegistry.a {
        a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.a
        public void a(c cVar) {
            if (cVar instanceof b0) {
                a0 q8 = ((b0) cVar).q();
                SavedStateRegistry d8 = cVar.d();
                for (String str : q8.c()) {
                    SavedStateHandleController.h(q8.b(str), d8, cVar.a());
                }
                if (!q8.c().isEmpty()) {
                    d8.e(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    SavedStateHandleController(String str, w wVar) {
        this.f2679a = str;
        this.f2681c = wVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void h(y yVar, SavedStateRegistry savedStateRegistry, i iVar) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) yVar.c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController != null && !savedStateHandleController.l()) {
            savedStateHandleController.i(savedStateRegistry, iVar);
            m(savedStateRegistry, iVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static SavedStateHandleController j(SavedStateRegistry savedStateRegistry, i iVar, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, w.a(savedStateRegistry.a(str), bundle));
        savedStateHandleController.i(savedStateRegistry, iVar);
        m(savedStateRegistry, iVar);
        return savedStateHandleController;
    }

    private static void m(final SavedStateRegistry savedStateRegistry, final i iVar) {
        i.c b8 = iVar.b();
        if (b8 == i.c.INITIALIZED || b8.a(i.c.STARTED)) {
            savedStateRegistry.e(a.class);
        } else {
            iVar.a(new k() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.k
                public void d(m mVar, i.b bVar) {
                    if (bVar == i.b.ON_START) {
                        i.this.c(this);
                        savedStateRegistry.e(a.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.k
    public void d(m mVar, i.b bVar) {
        if (bVar == i.b.ON_DESTROY) {
            this.f2680b = false;
            mVar.a().c(this);
        }
    }

    void i(SavedStateRegistry savedStateRegistry, i iVar) {
        if (!this.f2680b) {
            this.f2680b = true;
            iVar.a(this);
            savedStateRegistry.d(this.f2679a, this.f2681c.b());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    /* INFO: Access modifiers changed from: package-private */
    public w k() {
        return this.f2681c;
    }

    boolean l() {
        return this.f2680b;
    }
}

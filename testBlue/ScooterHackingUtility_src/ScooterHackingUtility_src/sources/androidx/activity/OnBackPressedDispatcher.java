package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f227a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayDeque<b> f228b = new ArrayDeque<>();

    /* loaded from: classes.dex */
    private class LifecycleOnBackPressedCancellable implements k, a {

        /* renamed from: a  reason: collision with root package name */
        private final i f229a;

        /* renamed from: b  reason: collision with root package name */
        private final b f230b;

        /* renamed from: c  reason: collision with root package name */
        private a f231c;

        LifecycleOnBackPressedCancellable(i iVar, b bVar) {
            this.f229a = iVar;
            this.f230b = bVar;
            iVar.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f229a.c(this);
            this.f230b.e(this);
            a aVar = this.f231c;
            if (aVar != null) {
                aVar.cancel();
                this.f231c = null;
            }
        }

        @Override // androidx.lifecycle.k
        public void d(m mVar, i.b bVar) {
            if (bVar == i.b.ON_START) {
                this.f231c = OnBackPressedDispatcher.this.b(this.f230b);
            } else if (bVar == i.b.ON_STOP) {
                a aVar = this.f231c;
                if (aVar != null) {
                    aVar.cancel();
                }
            } else if (bVar == i.b.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a implements a {

        /* renamed from: a  reason: collision with root package name */
        private final b f233a;

        a(b bVar) {
            this.f233a = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f228b.remove(this.f233a);
            this.f233a.e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f227a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    public void a(m mVar, b bVar) {
        i a8 = mVar.a();
        if (a8.b() != i.c.DESTROYED) {
            bVar.a(new LifecycleOnBackPressedCancellable(a8, bVar));
        }
    }

    a b(b bVar) {
        this.f228b.add(bVar);
        a aVar = new a(bVar);
        bVar.a(aVar);
        return aVar;
    }

    public void c() {
        Iterator<b> descendingIterator = this.f228b.descendingIterator();
        while (descendingIterator.hasNext()) {
            b next = descendingIterator.next();
            if (next.c()) {
                next.b();
                return;
            }
        }
        Runnable runnable = this.f227a;
        if (runnable != null) {
            runnable.run();
        }
    }
}

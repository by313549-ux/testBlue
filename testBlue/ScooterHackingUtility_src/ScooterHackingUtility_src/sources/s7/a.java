package s7;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.lifecycle.i;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import l7.b0;
import l7.e8;
import l7.g6;
import l7.l3;

/* loaded from: classes.dex */
public class a extends FragmentStateAdapter {

    /* renamed from: l  reason: collision with root package name */
    private boolean f9972l = false;

    public a(n nVar, i iVar) {
        super(nVar, iVar);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment G(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? new b0() : new l3() : new g6() : new e8();
    }

    public void Y(boolean z7) {
        this.f9972l = z7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g() {
        return this.f9972l ? 4 : 3;
    }
}

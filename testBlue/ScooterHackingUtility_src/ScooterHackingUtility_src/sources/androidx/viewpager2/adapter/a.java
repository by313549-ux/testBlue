package androidx.viewpager2.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class a extends RecyclerView.e0 {
    private a(FrameLayout frameLayout) {
        super(frameLayout);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static a O(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(a0.n());
        frameLayout.setSaveEnabled(false);
        return new a(frameLayout);
    }

    /* INFO: Access modifiers changed from: package-private */
    public FrameLayout P() {
        return (FrameLayout) this.f2895a;
    }
}

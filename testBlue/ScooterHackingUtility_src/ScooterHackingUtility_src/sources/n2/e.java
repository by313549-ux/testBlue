package n2;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import o2.g;
import p2.a;
import p2.b;
import p2.c;

/* loaded from: classes.dex */
public interface e<VHHeader extends RecyclerView.e0, VHRow extends RecyclerView.e0, VHMore extends RecyclerView.e0> extends Parcelable {
    void b(g gVar, Context context, VHHeader vhheader, b bVar, l2.b bVar2);

    VHRow d(LayoutInflater layoutInflater, ViewGroup viewGroup, l2.b bVar);

    VHHeader j(LayoutInflater layoutInflater, ViewGroup viewGroup, l2.b bVar);

    VHMore m(LayoutInflater layoutInflater, ViewGroup viewGroup, l2.b bVar);

    void n(g gVar, Context context, VHMore vhmore, a aVar, l2.b bVar);

    void o(g gVar, Context context, VHRow vhrow, c cVar, l2.b bVar);
}

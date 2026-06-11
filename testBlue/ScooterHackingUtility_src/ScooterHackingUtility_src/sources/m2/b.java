package m2;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import l2.f;
import l2.i;
import m2.b;
import n2.e;
import o2.g;

/* loaded from: classes.dex */
public class b implements e<C0123b, d, c> {
    public static final Parcelable.Creator CREATOR = new a();

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator {
        a() {
        }

        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b();
        }

        /* renamed from: b */
        public b[] newArray(int i8) {
            return new b[i8];
        }
    }

    /* renamed from: m2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0123b extends RecyclerView.e0 {

        /* renamed from: u  reason: collision with root package name */
        private final TextView f8210u;

        /* renamed from: v  reason: collision with root package name */
        private final TextView f8211v;

        public C0123b(View view, l2.b bVar) {
            super(view);
            this.f8210u = (TextView) view.findViewById(f.h_res_0x7f0a0304);
            this.f8211v = (TextView) view.findViewById(f.g_res_0x7f0a0303);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends RecyclerView.e0 {

        /* renamed from: u  reason: collision with root package name */
        private final TextView f8212u;

        public c(View view, l2.b bVar) {
            super(view);
            this.f8212u = (TextView) view.findViewById(f.f_res_0x7f0a0302);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends RecyclerView.e0 {

        /* renamed from: u  reason: collision with root package name */
        private final TextView f8213u;

        /* renamed from: v  reason: collision with root package name */
        private final TextView f8214v;

        public d(View view, l2.b bVar) {
            super(view);
            this.f8213u = (TextView) view.findViewById(f.i_res_0x7f0a0305);
            this.f8214v = (TextView) view.findViewById(f.e_res_0x7f0a0301);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(c cVar, g gVar, p2.a aVar, View view) {
        gVar.F(cVar.k(), aVar.a());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: s */
    public void b(g gVar, Context context, C0123b bVar, p2.b bVar2, l2.b bVar3) {
        if (bVar2 != null) {
            String str = "";
            int i8 = 0;
            bVar.f8210u.setText(context.getString(i.f_res_0x7f120046, bVar2.g() != null ? bVar2.g() : str));
            if (bVar2.e() != null) {
                str = bVar2.e();
            }
            bVar.f8211v.setText(str);
            TextView textView = bVar.f8211v;
            if (str.length() <= 0) {
                i8 = 8;
            }
            textView.setVisibility(i8);
        }
    }

    /* renamed from: t */
    public void n(final g gVar, Context context, final c cVar, final p2.a aVar, l2.b bVar) {
        if (aVar != null) {
            cVar.f8212u.setOnClickListener(new View.OnClickListener() { // from class: m2.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.y(b.c.this, gVar, aVar, view);
                }
            });
        }
    }

    /* renamed from: u */
    public void o(g gVar, Context context, d dVar, p2.c cVar, l2.b bVar) {
        if (cVar != null) {
            dVar.f8213u.setText(Html.fromHtml(cVar.d(context)));
            dVar.f8213u.setMovementMethod(LinkMovementMethod.getInstance());
            dVar.f8214v.setVisibility(bVar.A() ? 0 : 8);
        }
    }

    /* renamed from: v */
    public C0123b j(LayoutInflater layoutInflater, ViewGroup viewGroup, l2.b bVar) {
        return new C0123b(layoutInflater.inflate(l2.g.c_res_0x7f0d0025, viewGroup, false), bVar);
    }

    /* renamed from: w */
    public c m(LayoutInflater layoutInflater, ViewGroup viewGroup, l2.b bVar) {
        return new c(layoutInflater.inflate(l2.g.d_res_0x7f0d0026, viewGroup, false), bVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
    }

    /* renamed from: x */
    public d d(LayoutInflater layoutInflater, ViewGroup viewGroup, l2.b bVar) {
        return new d(layoutInflater.inflate(l2.g.e_res_0x7f0d0027, viewGroup, false), bVar);
    }
}

package i0;

import android.database.Cursor;
import android.widget.Filter;

/* loaded from: classes.dex */
class b extends Filter {

    /* renamed from: a  reason: collision with root package name */
    a f6977a;

    /* loaded from: classes.dex */
    interface a {
        CharSequence a(Cursor cursor);

        void b(Cursor cursor);

        Cursor c();

        Cursor d(CharSequence charSequence);
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.f6977a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f6977a.a((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor d8 = this.f6977a.d(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (d8 != null) {
            filterResults.count = d8.getCount();
        } else {
            filterResults.count = 0;
            d8 = null;
        }
        filterResults.values = d8;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor c8 = this.f6977a.c();
        Object obj = filterResults.values;
        if (obj != null && obj != c8) {
            this.f6977a.b((Cursor) obj);
        }
    }
}

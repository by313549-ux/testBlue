package i0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import i0.b;

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f6967a;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f6968c;

    /* renamed from: d  reason: collision with root package name */
    protected Cursor f6969d;

    /* renamed from: e  reason: collision with root package name */
    protected Context f6970e;

    /* renamed from: g  reason: collision with root package name */
    protected int f6971g;

    /* renamed from: h  reason: collision with root package name */
    protected C0105a f6972h;

    /* renamed from: j  reason: collision with root package name */
    protected DataSetObserver f6973j;

    /* renamed from: l  reason: collision with root package name */
    protected b f6974l;

    /* INFO: Access modifiers changed from: private */
    /* renamed from: i0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0105a extends ContentObserver {
        C0105a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z7) {
            a.this.i();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f6967a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f6967a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z7) {
        f(context, cursor, z7 ? 1 : 2);
    }

    public abstract CharSequence a(Cursor cursor);

    public void b(Cursor cursor) {
        Cursor j8 = j(cursor);
        if (j8 != null) {
            j8.close();
        }
    }

    @Override // i0.b.a
    public Cursor c() {
        return this.f6969d;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i8) {
        b bVar;
        boolean z7 = false;
        if ((i8 & 1) == 1) {
            i8 |= 2;
            this.f6968c = true;
        } else {
            this.f6968c = false;
        }
        if (cursor != null) {
            z7 = true;
        }
        this.f6969d = cursor;
        this.f6967a = z7;
        this.f6970e = context;
        this.f6971g = z7 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i8 & 2) == 2) {
            this.f6972h = new C0105a();
            bVar = new b();
        } else {
            bVar = null;
            this.f6972h = null;
        }
        this.f6973j = bVar;
        if (z7) {
            C0105a aVar = this.f6972h;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f6973j;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f6967a || (cursor = this.f6969d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i8, View view, ViewGroup viewGroup) {
        if (!this.f6967a) {
            return null;
        }
        this.f6969d.moveToPosition(i8);
        if (view == null) {
            view = g(this.f6970e, this.f6969d, viewGroup);
        }
        e(view, this.f6970e, this.f6969d);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f6974l == null) {
            this.f6974l = new b(this);
        }
        return this.f6974l;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i8) {
        Cursor cursor;
        if (!this.f6967a || (cursor = this.f6969d) == null) {
            return null;
        }
        cursor.moveToPosition(i8);
        return this.f6969d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        Cursor cursor;
        if (!this.f6967a || (cursor = this.f6969d) == null || !cursor.moveToPosition(i8)) {
            return 0L;
        }
        return this.f6969d.getLong(this.f6971g);
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        if (!this.f6967a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f6969d.moveToPosition(i8)) {
            if (view == null) {
                view = h(this.f6970e, this.f6969d, viewGroup);
            }
            e(view, this.f6970e, this.f6969d);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i8);
        }
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (this.f6968c && (cursor = this.f6969d) != null && !cursor.isClosed()) {
            this.f6967a = this.f6969d.requery();
        }
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f6969d;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0105a aVar = this.f6972h;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f6973j;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f6969d = cursor;
        if (cursor != null) {
            C0105a aVar2 = this.f6972h;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.f6973j;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f6971g = cursor.getColumnIndexOrThrow("_id");
            this.f6967a = true;
            notifyDataSetChanged();
        } else {
            this.f6971g = -1;
            this.f6967a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}

package o2;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.ProgressBar;
import java.util.List;
import l2.b;
import n2.h;

/* loaded from: classes.dex */
public class e extends AsyncTask<Void, Void, List<h>> {

    /* renamed from: a  reason: collision with root package name */
    private Context f8971a;

    /* renamed from: b  reason: collision with root package name */
    private ProgressBar f8972b;

    /* renamed from: c  reason: collision with root package name */
    private g f8973c;

    /* renamed from: d  reason: collision with root package name */
    private b f8974d;

    public e(Context context, ProgressBar progressBar, g gVar, b bVar) {
        this.f8971a = context;
        this.f8972b = progressBar;
        this.f8973c = gVar;
        this.f8974d = bVar;
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public List<h> doInBackground(Void... voidArr) {
        try {
            b bVar = this.f8974d;
            if (bVar != null) {
                return bVar.x(this.f8971a);
            }
            return null;
        } catch (Exception e8) {
            Log.e("Changelog Library", "Exception occured while building changelog's RecyclerView items", e8);
            return null;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void onPostExecute(List<h> list) {
        if (list != null) {
            this.f8973c.G(list);
        }
        ProgressBar progressBar = this.f8972b;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }
}

package a7;

import a7.c;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.m;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ScannerActivity;

/* loaded from: classes.dex */
public class c extends m<f, d> {

    /* renamed from: i  reason: collision with root package name */
    private static final h.f<f> f111i = new a();

    /* renamed from: f  reason: collision with root package name */
    private b f112f;

    /* renamed from: g  reason: collision with root package name */
    private AbstractC0008c f113g;

    /* renamed from: h  reason: collision with root package name */
    private final Context f114h;

    @FunctionalInterface
    /* loaded from: classes.dex */
    public interface b {
        void f(f fVar);
    }

    @FunctionalInterface
    /* renamed from: a7.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0008c {
        void r(f fVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class d extends RecyclerView.e0 {

        /* renamed from: u  reason: collision with root package name */
        private final j7.b f115u;

        private d(View view) {
            super(view);
            j7.b a8 = j7.b.a(view);
            this.f115u = a8;
            a8.f7239c.setOnClickListener(new View.OnClickListener() { // from class: a7.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.d.this.T(view2);
                }
            });
            a8.f7239c.setOnLongClickListener(new View.OnLongClickListener() { // from class: a7.e
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    boolean U;
                    U = c.d.this.U(view2);
                    return U;
                }
            });
        }

        /* INFO: Access modifiers changed from: private */
        public void R(f fVar) {
            String u8 = fVar.u();
            b7.m s8 = fVar.s();
            int v7 = fVar.v();
            if (!TextUtils.isEmpty(u8)) {
                this.f115u.f7240d.setText(u8);
            } else {
                this.f115u.f7240d.setText(R.string.unknown_device);
            }
            this.f115u.f7243g.setText(s8.b());
            this.f115u.f7238b.setText(fVar.r());
            this.f115u.f7241e.setImageBitmap(t7.a.i(c.this.f114h.getResources(), s8.c()));
            MaterialTextView materialTextView = this.f115u.f7242f;
            materialTextView.setText("RSSI: " + v7 + "dBm");
            this.f115u.f7242f.setTextColor(S(v7));
        }

        private int S(int i8) {
            return i8 <= -80 ? s2.b._500.a() : (i8 <= -70 || i8 < -55) ? s2.c._500.a() : s2.a._500.a();
        }

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ void T(View view) {
            if (c.this.f112f != null) {
                c.this.f112f.f((f) c.this.E(l()));
            }
        }

        /* INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean U(View view) {
            if (c.this.f113g == null) {
                return false;
            }
            c.this.f113g.r((f) c.this.E(l()));
            return false;
        }
    }

    public c(ScannerActivity scannerActivity, u7.d dVar, Context context) {
        super(f111i);
        C(true);
        dVar.f(scannerActivity, new s() { // from class: a7.b
            @Override // androidx.lifecycle.s
            public final void a(Object obj) {
                c.this.G((List) obj);
            }
        });
        this.f114h = context;
    }

    /* renamed from: M */
    public void t(d dVar, int i8) {
        dVar.R(E(i8));
    }

    /* renamed from: N */
    public d v(ViewGroup viewGroup, int i8) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.device_item, viewGroup, false));
    }

    public void O(b bVar) {
        this.f112f = bVar;
    }

    public void P(AbstractC0008c cVar) {
        this.f113g = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long h(int i8) {
        return E(i8).hashCode();
    }
}

package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import sh.cfw.utility.R;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f7227a;

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f7228b;

    /* renamed from: c  reason: collision with root package name */
    public final c f7229c;

    /* renamed from: d  reason: collision with root package name */
    public final d f7230d;

    /* renamed from: e  reason: collision with root package name */
    public final e f7231e;

    /* renamed from: f  reason: collision with root package name */
    public final f f7232f;

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f7233g;

    /* renamed from: h  reason: collision with root package name */
    public final SwipeRefreshLayout f7234h;

    /* renamed from: i  reason: collision with root package name */
    public final ProgressBar f7235i;

    /* renamed from: j  reason: collision with root package name */
    public final MaterialToolbar f7236j;

    private a(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, c cVar, d dVar, e eVar, f fVar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ProgressBar progressBar, MaterialToolbar materialToolbar) {
        this.f7227a = constraintLayout;
        this.f7228b = appBarLayout;
        this.f7229c = cVar;
        this.f7230d = dVar;
        this.f7231e = eVar;
        this.f7232f = fVar;
        this.f7233g = recyclerView;
        this.f7234h = swipeRefreshLayout;
        this.f7235i = progressBar;
        this.f7236j = materialToolbar;
    }

    public static a a(View view) {
        int i8 = R.id.appbar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) x0.a.a(view, R.id.appbar_layout);
        if (appBarLayout != null) {
            i8 = R.id.bluetooth_off;
            View a8 = x0.a.a(view, R.id.bluetooth_off);
            if (a8 != null) {
                c a9 = c.a(a8);
                i8 = R.id.no_bluetooth_permission;
                View a10 = x0.a.a(view, R.id.no_bluetooth_permission);
                if (a10 != null) {
                    d a11 = d.a(a10);
                    i8 = R.id.no_devices;
                    View a12 = x0.a.a(view, R.id.no_devices);
                    if (a12 != null) {
                        e a13 = e.a(a12);
                        i8 = R.id.no_location_permission;
                        View a14 = x0.a.a(view, R.id.no_location_permission);
                        if (a14 != null) {
                            f a15 = f.a(a14);
                            i8 = R.id.recycler_view_ble_devices;
                            RecyclerView recyclerView = (RecyclerView) x0.a.a(view, R.id.recycler_view_ble_devices);
                            if (recyclerView != null) {
                                i8 = R.id.refresh_layout;
                                SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) x0.a.a(view, R.id.refresh_layout);
                                if (swipeRefreshLayout != null) {
                                    i8 = R.id.state_scanning;
                                    ProgressBar progressBar = (ProgressBar) x0.a.a(view, R.id.state_scanning);
                                    if (progressBar != null) {
                                        i8 = R.id.d_res_0x7f0a02f1;
                                        MaterialToolbar materialToolbar = (MaterialToolbar) x0.a.a(view, R.id.d_res_0x7f0a02f1);
                                        if (materialToolbar != null) {
                                            return new a((ConstraintLayout) view, appBarLayout, a9, a11, a13, a15, recyclerView, swipeRefreshLayout, progressBar, materialToolbar);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i8)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z7) {
        View inflate = layoutInflater.inflate(R.layout.activity_scanner, viewGroup, false);
        if (z7) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.f7227a;
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.d;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.g;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class n0 extends l0 implements m0 {

    /* renamed from: d1  reason: collision with root package name */
    private static Method f1076d1;

    /* renamed from: c1  reason: collision with root package name */
    private m0 f1077c1;

    /* loaded from: classes.dex */
    public static class a extends h0 {
        final int H;
        private MenuItem K0;
        private m0 Q;

        /* renamed from: z  reason: collision with root package name */
        final int f1078z;

        public a(Context context, boolean z7) {
            super(context, z7);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.f1078z = 22;
                this.H = 21;
                return;
            }
            this.f1078z = 21;
            this.H = 22;
        }

        @Override // androidx.appcompat.widget.h0
        public /* bridge */ /* synthetic */ int d(int i8, int i9, int i10, int i11, int i12) {
            return super.d(i8, i9, i10, i11, i12);
        }

        @Override // androidx.appcompat.widget.h0
        public /* bridge */ /* synthetic */ boolean e(MotionEvent motionEvent, int i8) {
            return super.e(motionEvent, i8);
        }

        @Override // androidx.appcompat.widget.h0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.h0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.h0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.h0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.h0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i8;
            int pointToPosition;
            int i9;
            if (this.Q != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i8 = headerViewListAdapter.getHeadersCount();
                    adapter = headerViewListAdapter.getWrappedAdapter();
                } else {
                    i8 = 0;
                }
                d dVar = (d) adapter;
                g gVar = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i9 = pointToPosition - i8) >= 0 && i9 < dVar.getCount()) {
                    gVar = dVar.getItem(i9);
                }
                MenuItem menuItem = this.K0;
                if (menuItem != gVar) {
                    e b8 = dVar.b();
                    if (menuItem != null) {
                        this.Q.i(b8, menuItem);
                    }
                    this.K0 = gVar;
                    if (gVar != null) {
                        this.Q.a(b8, gVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i8, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i8 == this.f1078z) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i8 != this.H) {
                return super.onKeyDown(i8, keyEvent);
            } else {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                }
                ((d) adapter).b().e(false);
                return true;
            }
        }

        @Override // androidx.appcompat.widget.h0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(m0 m0Var) {
            this.Q = m0Var;
        }

        @Override // androidx.appcompat.widget.h0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f1076d1 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public n0(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
    }

    public void R(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.Y0.setEnterTransition((Transition) obj);
        }
    }

    public void S(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.Y0.setExitTransition((Transition) obj);
        }
    }

    public void T(m0 m0Var) {
        this.f1077c1 = m0Var;
    }

    public void U(boolean z7) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1076d1;
            if (method != null) {
                try {
                    method.invoke(this.Y0, Boolean.valueOf(z7));
                } catch (Exception unused) {
                    Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.Y0.setTouchModal(z7);
        }
    }

    @Override // androidx.appcompat.widget.m0
    public void a(e eVar, MenuItem menuItem) {
        m0 m0Var = this.f1077c1;
        if (m0Var != null) {
            m0Var.a(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.m0
    public void i(e eVar, MenuItem menuItem) {
        m0 m0Var = this.f1077c1;
        if (m0Var != null) {
            m0Var.i(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.l0
    h0 s(Context context, boolean z7) {
        a aVar = new a(context, z7);
        aVar.setHoverListener(this);
        return aVar;
    }
}

package androidx.core.view;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class e0 {
    public static boolean a(ViewParent viewParent, View view, float f8, float f9, boolean z7) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return viewParent.onNestedFling(view, f8, f9, z7);
            } catch (AbstractMethodError e8) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e8);
                return false;
            }
        } else if (viewParent instanceof r) {
            return ((r) viewParent).onNestedFling(view, f8, f9, z7);
        } else {
            return false;
        }
    }

    public static boolean b(ViewParent viewParent, View view, float f8, float f9) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return viewParent.onNestedPreFling(view, f8, f9);
            } catch (AbstractMethodError e8) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e8);
                return false;
            }
        } else if (viewParent instanceof r) {
            return ((r) viewParent).onNestedPreFling(view, f8, f9);
        } else {
            return false;
        }
    }

    public static void c(ViewParent viewParent, View view, int i8, int i9, int[] iArr, int i10) {
        if (viewParent instanceof p) {
            ((p) viewParent).j(view, i8, i9, iArr, i10);
        } else if (i10 != 0) {
        } else {
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    viewParent.onNestedPreScroll(view, i8, i9, iArr);
                } catch (AbstractMethodError e8) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e8);
                }
            } else if (viewParent instanceof r) {
                ((r) viewParent).onNestedPreScroll(view, i8, i9, iArr);
            }
        }
    }

    public static void d(ViewParent viewParent, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (viewParent instanceof q) {
            ((q) viewParent).m(view, i8, i9, i10, i11, i12, iArr);
            return;
        }
        iArr[0] = iArr[0] + i10;
        iArr[1] = iArr[1] + i11;
        if (viewParent instanceof p) {
            ((p) viewParent).n(view, i8, i9, i10, i11, i12);
        } else if (i12 != 0) {
        } else {
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    viewParent.onNestedScroll(view, i8, i9, i10, i11);
                } catch (AbstractMethodError e8) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e8);
                }
            } else if (viewParent instanceof r) {
                ((r) viewParent).onNestedScroll(view, i8, i9, i10, i11);
            }
        }
    }

    public static void e(ViewParent viewParent, View view, View view2, int i8, int i9) {
        if (viewParent instanceof p) {
            ((p) viewParent).d(view, view2, i8, i9);
        } else if (i9 != 0) {
        } else {
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    viewParent.onNestedScrollAccepted(view, view2, i8);
                } catch (AbstractMethodError e8) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e8);
                }
            } else if (viewParent instanceof r) {
                ((r) viewParent).onNestedScrollAccepted(view, view2, i8);
            }
        }
    }

    public static boolean f(ViewParent viewParent, View view, View view2, int i8, int i9) {
        if (viewParent instanceof p) {
            return ((p) viewParent).o(view, view2, i8, i9);
        }
        if (i9 != 0) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return viewParent.onStartNestedScroll(view, view2, i8);
            } catch (AbstractMethodError e8) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e8);
                return false;
            }
        } else if (viewParent instanceof r) {
            return ((r) viewParent).onStartNestedScroll(view, view2, i8);
        } else {
            return false;
        }
    }

    public static void g(ViewParent viewParent, View view, int i8) {
        if (viewParent instanceof p) {
            ((p) viewParent).i(view, i8);
        } else if (i8 != 0) {
        } else {
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    viewParent.onStopNestedScroll(view);
                } catch (AbstractMethodError e8) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e8);
                }
            } else if (viewParent instanceof r) {
                ((r) viewParent).onStopNestedScroll(view);
            }
        }
    }
}

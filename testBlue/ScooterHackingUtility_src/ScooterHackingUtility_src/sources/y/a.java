package y;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static Method f11139a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f11140b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f11141c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f11142d;

    public static void a(Drawable drawable, Resources.Theme theme) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.applyTheme(theme);
        }
    }

    public static boolean b(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    public static void c(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable a8;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23 && i8 >= 21) {
            drawable.clearColorFilter();
            if (drawable instanceof InsetDrawable) {
                a8 = ((InsetDrawable) drawable).getDrawable();
            } else if (drawable instanceof c) {
                a8 = ((c) drawable).a();
            } else if ((drawable instanceof DrawableContainer) && (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) != null) {
                int childCount = drawableContainerState.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    Drawable child = drawableContainerState.getChild(i9);
                    if (child != null) {
                        c(child);
                    }
                }
                return;
            } else {
                return;
            }
            c(a8);
            return;
        }
        drawable.clearColorFilter();
    }

    public static int d(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    public static ColorFilter e(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    public static int f(Drawable drawable) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            return drawable.getLayoutDirection();
        }
        if (i8 >= 17) {
            if (!f11142d) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                    f11141c = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e8) {
                    Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e8);
                }
                f11142d = true;
            }
            Method method = f11141c;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(drawable, new Object[0])).intValue();
                } catch (Exception e9) {
                    Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e9);
                    f11141c = null;
                }
            }
        }
        return 0;
    }

    public static void g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        } else {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        }
    }

    public static boolean h(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.isAutoMirrored();
        }
        return false;
    }

    @Deprecated
    public static void i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void j(Drawable drawable, boolean z7) {
        if (Build.VERSION.SDK_INT >= 19) {
            drawable.setAutoMirrored(z7);
        }
    }

    public static void k(Drawable drawable, float f8, float f9) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspot(f8, f9);
        }
    }

    public static void l(Drawable drawable, int i8, int i9, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspotBounds(i8, i9, i10, i11);
        }
    }

    public static boolean m(Drawable drawable, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23) {
            return drawable.setLayoutDirection(i8);
        }
        if (i9 >= 17) {
            if (!f11140b) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                    f11139a = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e8) {
                    Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e8);
                }
                f11140b = true;
            }
            Method method = f11139a;
            if (method != null) {
                try {
                    method.invoke(drawable, Integer.valueOf(i8));
                    return true;
                } catch (Exception e9) {
                    Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e9);
                    f11139a = null;
                }
            }
        }
        return false;
    }

    public static void n(Drawable drawable, int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i8);
        } else if (drawable instanceof b) {
            ((b) drawable).setTint(i8);
        }
    }

    public static void o(Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof b) {
            ((b) drawable).setTintList(colorStateList);
        }
    }

    public static void p(Drawable drawable, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof b) {
            ((b) drawable).setTintMode(mode);
        }
    }

    /* WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T q(Drawable drawable) {
        return drawable instanceof c ? (T) ((c) drawable).a() : drawable;
    }

    public static Drawable r(Drawable drawable) {
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 23 ? drawable : i8 >= 21 ? !(drawable instanceof b) ? new e(drawable) : drawable : !(drawable instanceof b) ? new d(drawable) : drawable;
    }
}

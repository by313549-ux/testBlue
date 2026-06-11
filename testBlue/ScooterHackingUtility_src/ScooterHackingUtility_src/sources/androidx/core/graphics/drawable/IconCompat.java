package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    static final PorterDuff.Mode f1960k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f1961a;

    /* renamed from: b  reason: collision with root package name */
    Object f1962b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f1963c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f1964d;

    /* renamed from: e  reason: collision with root package name */
    public int f1965e;

    /* renamed from: f  reason: collision with root package name */
    public int f1966f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f1967g;

    /* renamed from: h  reason: collision with root package name */
    PorterDuff.Mode f1968h;

    /* renamed from: i  reason: collision with root package name */
    public String f1969i;

    /* renamed from: j  reason: collision with root package name */
    public String f1970j;

    public IconCompat() {
        this.f1961a = -1;
        this.f1963c = null;
        this.f1964d = null;
        this.f1965e = 0;
        this.f1966f = 0;
        this.f1967g = null;
        this.f1968h = f1960k;
        this.f1969i = null;
    }

    private IconCompat(int i8) {
        this.f1961a = -1;
        this.f1963c = null;
        this.f1964d = null;
        this.f1965e = 0;
        this.f1966f = 0;
        this.f1967g = null;
        this.f1968h = f1960k;
        this.f1969i = null;
        this.f1961a = i8;
    }

    static Bitmap a(Bitmap bitmap, boolean z7) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f8 = min;
        float f9 = 0.5f * f8;
        float f10 = 0.9166667f * f9;
        if (z7) {
            float f11 = 0.010416667f * f8;
            paint.setColor(0);
            paint.setShadowLayer(f11, 0.0f, f8 * 0.020833334f, 1023410176);
            canvas.drawCircle(f9, f9, f10, paint);
            paint.setShadowLayer(f11, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f9, f9, f10, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2, (-(bitmap.getHeight() - min)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f9, f9, f10, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat b(Resources resources, String str, int i8) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        } else if (i8 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f1965e = i8;
            if (resources != null) {
                try {
                    iconCompat.f1962b = resources.getResourceName(i8);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f1962b = str;
            }
            iconCompat.f1970j = str;
            return iconCompat;
        } else {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
    }

    private static int d(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e8) {
            Log.e("IconCompat", "Unable to get icon resource", e8);
            return 0;
        } catch (NoSuchMethodException e9) {
            Log.e("IconCompat", "Unable to get icon resource", e9);
            return 0;
        } catch (InvocationTargetException e10) {
            Log.e("IconCompat", "Unable to get icon resource", e10);
            return 0;
        }
    }

    private static String f(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e8) {
            Log.e("IconCompat", "Unable to get icon package", e8);
            return null;
        } catch (NoSuchMethodException e9) {
            Log.e("IconCompat", "Unable to get icon package", e9);
            return null;
        } catch (InvocationTargetException e10) {
            Log.e("IconCompat", "Unable to get icon package", e10);
            return null;
        }
    }

    private static int h(Icon icon) {
        StringBuilder sb;
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e8) {
            e = e8;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        } catch (NoSuchMethodException e9) {
            e = e9;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        } catch (InvocationTargetException e10) {
            e = e10;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        }
    }

    private static Uri j(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e8) {
            Log.e("IconCompat", "Unable to get icon uri", e8);
            return null;
        } catch (NoSuchMethodException e9) {
            Log.e("IconCompat", "Unable to get icon uri", e9);
            return null;
        } catch (InvocationTargetException e10) {
            Log.e("IconCompat", "Unable to get icon uri", e10);
            return null;
        }
    }

    private static String p(int i8) {
        switch (i8) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public int c() {
        int i8 = this.f1961a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            return d((Icon) this.f1962b);
        }
        if (i8 == 2) {
            return this.f1965e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String e() {
        int i8 = this.f1961a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            return f((Icon) this.f1962b);
        }
        if (i8 == 2) {
            return TextUtils.isEmpty(this.f1970j) ? ((String) this.f1962b).split(":", -1)[0] : this.f1970j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i8 = this.f1961a;
        return (i8 != -1 || Build.VERSION.SDK_INT < 23) ? i8 : h((Icon) this.f1962b);
    }

    public Uri i() {
        int i8 = this.f1961a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            return j((Icon) this.f1962b);
        }
        if (i8 == 4 || i8 == 6) {
            return Uri.parse((String) this.f1962b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream k(Context context) {
        StringBuilder sb;
        String str;
        Uri i8 = i();
        String scheme = i8.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(i8);
            } catch (Exception e8) {
                e = e8;
                sb = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f1962b));
            } catch (FileNotFoundException e9) {
                e = e9;
                sb = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb.append(str);
        sb.append(i8);
        Log.w("IconCompat", sb.toString(), e);
        return null;
    }

    public void l() {
        Parcelable parcelable;
        this.f1968h = PorterDuff.Mode.valueOf(this.f1969i);
        switch (this.f1961a) {
            case -1:
                parcelable = this.f1964d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.f1964d;
                if (parcelable == null) {
                    byte[] bArr = this.f1963c;
                    this.f1962b = bArr;
                    this.f1961a = 3;
                    this.f1965e = 0;
                    this.f1966f = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f1963c, Charset.forName("UTF-16"));
                this.f1962b = str;
                if (this.f1961a == 2 && this.f1970j == null) {
                    this.f1970j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f1962b = this.f1963c;
                return;
        }
        this.f1962b = parcelable;
    }

    public void m(boolean z7) {
        this.f1969i = this.f1968h.name();
        switch (this.f1961a) {
            case -1:
                if (z7) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z7) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f1962b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f1963c = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f1963c = ((String) this.f1962b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f1963c = (byte[]) this.f1962b;
                return;
            case 4:
            case 6:
                this.f1963c = this.f1962b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.f1964d = (Parcelable) this.f1962b;
    }

    @Deprecated
    public Icon n() {
        return o(null);
    }

    /* WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
        if (r0 >= 26) goto L_0x006d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.drawable.Icon o(android.content.Context r5) {
        /*
            r4 = this;
            int r0 = r4.f1961a
            r1 = 0
            r2 = 26
            switch(r0) {
                case -1: goto L_0x00b5;
                case 0: goto L_0x0008;
                case 1: goto L_0x009c;
                case 2: goto L_0x0091;
                case 3: goto L_0x0084;
                case 4: goto L_0x007b;
                case 5: goto L_0x0065;
                case 6: goto L_0x0010;
                default: goto L_0x0008;
            }
        L_0x0008:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type"
            r5.<init>(r0)
            throw r5
        L_0x0010:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r0 < r3) goto L_0x0020
            android.net.Uri r5 = r4.i()
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(r5)
            goto L_0x00a4
        L_0x0020:
            if (r5 == 0) goto L_0x004a
            java.io.InputStream r5 = r4.k(r5)
            if (r5 == 0) goto L_0x002f
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)
            if (r0 < r2) goto L_0x0076
            goto L_0x006d
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Cannot load adaptive icon from uri: "
            r0.append(r1)
            android.net.Uri r1 = r4.i()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x004a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
            r0.append(r1)
            android.net.Uri r1 = r4.i()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x0065:
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r2) goto L_0x0072
            java.lang.Object r5 = r4.f1962b
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
        L_0x006d:
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(r5)
            goto L_0x00a4
        L_0x0072:
            java.lang.Object r5 = r4.f1962b
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
        L_0x0076:
            android.graphics.Bitmap r5 = a(r5, r1)
            goto L_0x00a0
        L_0x007b:
            java.lang.Object r5 = r4.f1962b
            java.lang.String r5 = (java.lang.String) r5
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithContentUri(r5)
            goto L_0x00a4
        L_0x0084:
            java.lang.Object r5 = r4.f1962b
            byte[] r5 = (byte[]) r5
            int r0 = r4.f1965e
            int r1 = r4.f1966f
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithData(r5, r0, r1)
            goto L_0x00a4
        L_0x0091:
            java.lang.String r5 = r4.e()
            int r0 = r4.f1965e
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithResource(r5, r0)
            goto L_0x00a4
        L_0x009c:
            java.lang.Object r5 = r4.f1962b
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
        L_0x00a0:
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithBitmap(r5)
        L_0x00a4:
            android.content.res.ColorStateList r0 = r4.f1967g
            if (r0 == 0) goto L_0x00ab
            r5.setTintList(r0)
        L_0x00ab:
            android.graphics.PorterDuff$Mode r0 = r4.f1968h
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f1960k
            if (r0 == r1) goto L_0x00b4
            r5.setTintMode(r0)
        L_0x00b4:
            return r5
        L_0x00b5:
            java.lang.Object r5 = r4.f1962b
            android.graphics.drawable.Icon r5 = (android.graphics.drawable.Icon) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.o(android.content.Context):android.graphics.drawable.Icon");
    }

    public String toString() {
        int i8;
        if (this.f1961a == -1) {
            return String.valueOf(this.f1962b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(p(this.f1961a));
        switch (this.f1961a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1962b).getWidth());
                sb.append("x");
                i8 = ((Bitmap) this.f1962b).getHeight();
                sb.append(i8);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1970j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1965e);
                if (this.f1966f != 0) {
                    sb.append(" off=");
                    i8 = this.f1966f;
                    sb.append(i8);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1962b);
                break;
        }
        if (this.f1967g != null) {
            sb.append(" tint=");
            sb.append(this.f1967g);
        }
        if (this.f1968h != f1960k) {
            sb.append(" mode=");
            sb.append(this.f1968h);
        }
        sb.append(")");
        return sb.toString();
    }
}

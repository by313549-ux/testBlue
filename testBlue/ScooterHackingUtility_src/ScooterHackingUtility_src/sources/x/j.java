package x;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import c0.f;
import java.io.IOException;
import java.io.InputStream;
import w.e;

/* loaded from: classes.dex */
public class j extends k {
    @Override // x.k
    public Typeface b(Context context, e.b bVar, Resources resources, int i8) {
        try {
            e.c[] a8 = bVar.a();
            int length = a8.length;
            int i9 = 0;
            FontFamily.Builder builder = null;
            int i10 = 0;
            while (true) {
                int i11 = 1;
                if (i10 >= length) {
                    break;
                }
                e.c cVar = a8[i10];
                try {
                    Font.Builder weight = new Font.Builder(resources, cVar.b()).setWeight(cVar.e());
                    if (!cVar.f()) {
                        i11 = 0;
                    }
                    Font build = weight.setSlant(i11).setTtcIndex(cVar.c()).setFontVariationSettings(cVar.d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
                i10++;
            }
            if (builder == null) {
                return null;
            }
            int i12 = (i8 & 1) != 0 ? 700 : 400;
            if ((i8 & 2) != 0) {
                i9 = 1;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(i12, i9)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // x.k
    public Typeface c(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = bVarArr.length;
            int i9 = 0;
            FontFamily.Builder builder = null;
            int i10 = 0;
            while (true) {
                int i11 = 1;
                if (i10 < length) {
                    f.b bVar = bVarArr[i10];
                    try {
                        openFileDescriptor = contentResolver.openFileDescriptor(bVar.d(), "r", cancellationSignal);
                    } catch (IOException unused) {
                    }
                    if (openFileDescriptor != null) {
                        try {
                            Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(bVar.e());
                            if (!bVar.f()) {
                                i11 = 0;
                            }
                            Font build = weight.setSlant(i11).setTtcIndex(bVar.c()).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(build);
                            } else {
                                builder.addFont(build);
                            }
                        } catch (Throwable th) {
                            try {
                                openFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                            break;
                        }
                    } else if (openFileDescriptor == null) {
                        i10++;
                    }
                    openFileDescriptor.close();
                    i10++;
                } else if (builder == null) {
                    return null;
                } else {
                    int i12 = (i8 & 1) != 0 ? 700 : 400;
                    if ((i8 & 2) != 0) {
                        i9 = 1;
                    }
                    return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(i12, i9)).build();
                }
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // x.k
    public Typeface d(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // x.k
    public Typeface e(Context context, Resources resources, int i8, String str, int i9) {
        try {
            Font build = new Font.Builder(resources, i8).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // x.k
    public f.b h(f.b[] bVarArr, int i8) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}

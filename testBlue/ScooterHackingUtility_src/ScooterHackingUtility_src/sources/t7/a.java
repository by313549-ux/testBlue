package t7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.b;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import sh.cfw.utility.R;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f10429a = 8777;

    /* renamed from: b  reason: collision with root package name */
    private b f10430b;

    /* renamed from: c  reason: collision with root package name */
    private final Activity f10431c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f10432d;

    public a(Activity activity, Context context) {
        this.f10431c = activity;
        this.f10432d = context;
    }

    public static boolean E(int i8, int i9) {
        return (i8 & (1 << i9)) != 0;
    }

    public static int f(int i8, int i9) {
        return i8 & (~(1 << i9));
    }

    public static Bitmap i(Resources resources, int i8) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inSampleSize = 1;
        options.inScaled = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return BitmapFactory.decodeResource(resources, i8, options);
    }

    public static final byte[] o(int i8) {
        return new byte[]{(byte) (i8 >>> 8), (byte) i8};
    }

    public static final byte[] p(int i8) {
        return new byte[]{(byte) i8, (byte) (i8 >>> 8)};
    }

    public static byte[] r(int i8) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i8);
        return allocate.array();
    }

    public static byte[] v(InputStream inputStream) {
        byte[] bArr = new byte[4096];
        IOException iOException = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = inputStream.read(bArr, 0, 4096);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return byteArray;
                        }
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            } catch (IOException e8) {
                throw e8;
            }
        } catch (Throwable th3) {
            if (0 == 0) {
                inputStream.close();
            } else {
                try {
                    inputStream.close();
                } catch (IOException e9) {
                    iOException.addSuppressed(e9);
                }
            }
            throw th3;
        }
    }

    public static float w(float f8, int i8) {
        return new BigDecimal(Float.toString(f8)).setScale(i8, 4).floatValue();
    }

    public static boolean x(boolean z7, int i8) {
        return !z7 || i8 >= 200 || i8 <= 100;
    }

    public static int y(int i8, int i9) {
        return i8 | (1 << i9);
    }

    public static boolean z(ListView listView, int i8) {
        ListAdapter adapter = listView.getAdapter();
        boolean z7 = false;
        if (adapter != null) {
            int count = adapter.getCount();
            int i9 = 0;
            for (int i10 = 0; i10 < count; i10++) {
                View view = adapter.getView(i10, null, listView);
                view.measure(0, 0);
                i9 += view.getMeasuredHeight();
            }
            z7 = true;
            int dividerHeight = listView.getDividerHeight() * (count - 1);
            ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
            int i11 = i9 + dividerHeight;
            if (i8 == -1 || i11 <= i8) {
                layoutParams.height = i11;
                listView.setLayoutParams(layoutParams);
                listView.requestLayout();
            }
        }
        return z7;
    }

    public b A(String str, Spanned spanned, boolean z7) {
        b bVar = this.f10430b;
        if (bVar != null) {
            bVar.dismiss();
        }
        this.f10430b = new m1.b(this.f10432d).v(this.f10432d.getResources().getDrawable(R.drawable.alert_dialog_bg)).a();
        TextView textView = new TextView(this.f10432d);
        textView.setText(str);
        textView.setGravity(17);
        textView.setPadding(0, 50, 0, 0);
        textView.setTextSize(18.0f);
        this.f10430b.j(textView);
        this.f10430b.k(spanned);
        this.f10430b.setCancelable(z7);
        this.f10430b.show();
        ((TextView) this.f10430b.findViewById(16908299)).setGravity(17);
        return this.f10430b;
    }

    public b B(String str, String str2, boolean z7) {
        b bVar = this.f10430b;
        if (bVar != null) {
            bVar.dismiss();
        }
        this.f10430b = new m1.b(this.f10432d).v(this.f10432d.getResources().getDrawable(R.drawable.alert_dialog_bg)).a();
        TextView textView = new TextView(this.f10432d);
        textView.setText(str);
        textView.setGravity(17);
        textView.setPadding(0, 50, 0, 0);
        textView.setTextSize(18.0f);
        this.f10430b.j(textView);
        this.f10430b.k(str2);
        this.f10430b.setCancelable(z7);
        this.f10430b.show();
        ((TextView) this.f10430b.findViewById(16908299)).setGravity(17);
        return this.f10430b;
    }

    public void C(String str) {
        Toast.makeText(this.f10432d, str, 0).show();
    }

    public void D(String str, boolean z7) {
        Toast.makeText(this.f10432d, str, 1).show();
    }

    public int a(int i8, byte[] bArr) {
        for (byte b8 : bArr) {
            i8 += b8 & 255;
        }
        return i8;
    }

    public byte[] b(int i8) {
        ByteBuffer order = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(i8);
        return order.array();
    }

    public void c(String str) {
        this.f10432d.getExternalFilesDir(null);
    }

    public int d(int i8, int i9) {
        return (i8 * 100) / i9;
    }

    public boolean e() {
        return this.f10431c.getSharedPreferences("shfw", 0).getBoolean("enrolled", false);
    }

    public void g() {
        b bVar = this.f10430b;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public String h(int i8, boolean z7) {
        byte[] bArr = new byte[256];
        new Random().nextBytes(bArr);
        String str = new String(bArr, StandardCharsets.UTF_8);
        StringBuffer stringBuffer = new StringBuffer();
        String replaceAll = str.replaceAll(!z7 ? "[^0-9]" : "[^A-Z0-9]", "");
        for (int i9 = 0; i9 < replaceAll.length(); i9++) {
            if ((Character.isLetter(replaceAll.charAt(i9)) && i8 > 0) || (Character.isDigit(replaceAll.charAt(i9)) && i8 > 0)) {
                stringBuffer.append(replaceAll.charAt(i9));
                i8--;
            }
        }
        return stringBuffer.toString();
    }

    public String j(int i8) {
        switch (i8) {
            case 10:
                return "BLE or ESC failure";
            case 11:
                return "Phase A sensor failure";
            case 12:
                return "Phase B sensor failure";
            case 13:
                return "Phase C sensor failure";
            case 14:
                return "Throttle handle failure";
            case 15:
                return "Brake handle failure";
            case 16:
            case 17:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 34:
            case 40:
            case 47:
            case 48:
            default:
                return "Unknown error code";
            case 18:
                return "Hall sensors failure";
            case 19:
                return "Wrong main battery voltage";
            case 20:
                return "Wrong ext battery voltage";
            case 21:
                return "No BMS data";
            case 22:
                return "Invalid BMS config";
            case 23:
                return "BMS has default S/N";
            case 24:
                return "Supply voltage out of range";
            case 27:
                return "ESC config invalid (change SN)";
            case 32:
                return "Missing IoT device";
            case 35:
                return "ESC has default S/N";
            case 36:
                return "eBMS connector or charging failure";
            case 37:
                return "BMS connector or charging failure";
            case 38:
                return "Charging over-current";
            case 39:
                return "Battery overheat";
            case 41:
                return "Ext battery overheat";
            case 42:
                return "No eBMS data";
            case 43:
                return "Invalid eBMS config";
            case 44:
                return "eBMS has default S/N";
            case 45:
                return "Battery cell deep discharge";
            case 46:
                return "Ext battery cell deep discharge";
            case 49:
                return "Wrong BMS firmware version";
            case 50:
                return "Wrong eBMS firmware version";
            case 51:
                return "Wrong BLE firmware version";
            case 52:
                return "BMS firmware incompatible with DRV";
            case 53:
                return "Incompatible external battery";
            case 54:
                return "Motor C phase disconnected";
        }
    }

    public String k(String str) {
        String str2;
        StringBuilder sb;
        PrintStream printStream;
        String str3 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new URL(str).openStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                str3 = readLine;
            }
            bufferedReader.close();
        } catch (MalformedURLException e8) {
            printStream = System.out;
            sb = new StringBuilder();
            sb.append("Malformed URL: ");
            str2 = e8.getMessage();
            sb.append(str2);
            printStream.println(sb.toString());
            return str3;
        } catch (IOException e9) {
            printStream = System.out;
            sb = new StringBuilder();
            sb.append("I/O Error: ");
            str2 = e9.getMessage();
            sb.append(str2);
            printStream.println(sb.toString());
            return str3;
        }
        return str3;
    }

    public String l(int i8) {
        switch (i8) {
            case 0:
                return "This shouldn't have failed";
            case 1:
                return "Firmware/chunk size error";
            case 2:
                return "Couldn't erase scooter memory";
            case 3:
                return "Couldn't write scooter memory";
            case 4:
                return "Scooter unlocked";
            case 5:
                return "Page index error";
            case 6:
                return "Scooter is busy";
            case 7:
                return "Data format error";
            case 8:
                return "CRC check failed";
            case 9:
            case 10:
            default:
                return "Unknown error";
            case 11:
                return "Update key seed mismatch";
            case 12:
                return "Update key mismatch";
        }
    }

    @SuppressLint({"Range"})
    public String m(Uri uri, Context context) {
        Cursor query = context.getContentResolver().query(uri, null, null, null, null);
        query.moveToFirst();
        return query.getString(query.getColumnIndex("_display_name"));
    }

    public byte[] n(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i8 = 0; i8 < length; i8 += 2) {
            bArr[i8 / 2] = (byte) ((Character.digit(str.charAt(i8), 16) << 4) + Character.digit(str.charAt(i8 + 1), 16));
        }
        return bArr;
    }

    public final byte[] q(int i8) {
        return new byte[]{(byte) (i8 >>> 24), (byte) (i8 >>> 16), (byte) (i8 >>> 8), (byte) i8};
    }

    public boolean s(int i8, boolean z7) {
        return i8 == 32 || (i8 == 35 && z7);
    }

    public void t(boolean z7) {
        SharedPreferences.Editor edit = this.f10431c.getSharedPreferences("shfw", 0).edit();
        edit.putBoolean("enrolled", z7);
        edit.commit();
    }

    public void u(Activity activity, String str) {
        Intent intent;
        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
        intent2.setType(str);
        intent2.addCategory("android.intent.category.OPENABLE");
        Intent intent3 = new Intent("com.sec.android.app.myfiles.PICK_DATA");
        intent3.putExtra("CONTENT_TYPE", str);
        intent3.addCategory("android.intent.category.DEFAULT");
        if (activity.getPackageManager().resolveActivity(intent3, 0) != null) {
            intent = Intent.createChooser(intent3, "Open file");
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2});
        } else {
            intent = Intent.createChooser(intent2, "Open file");
        }
        try {
            activity.startActivityForResult(intent, 8777);
        } catch (ActivityNotFoundException unused) {
            D("No suitable File Manager was found.", false);
        }
    }
}

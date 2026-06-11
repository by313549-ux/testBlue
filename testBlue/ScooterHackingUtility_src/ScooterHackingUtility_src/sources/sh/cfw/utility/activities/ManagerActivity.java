package sh.cfw.utility.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.Toolbar;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import m1.b;
import m7.m;
import sh.cfw.utility.R;
import sh.cfw.utility.activities.ManagerActivity;
import t7.a;
import z6.d;
import z6.x;
import z6.y;

/* loaded from: classes.dex */
public class ManagerActivity extends c implements AdapterView.OnItemSelectedListener {
    private static final char[] T0 = "0123456789ABCDEF".toCharArray();
    Spinner R0;
    String L0 = "unknown";
    String M0 = null;
    List<String> N0 = new ArrayList();
    List<String> O0 = new ArrayList();
    List<String> P0 = new ArrayList();
    List<String> Q0 = new ArrayList();
    boolean S0 = false;

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(String str, String str2) {
        try {
            if (!this.N0.contains(str)) {
                this.N0.add(str);
                this.O0.add(DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime()));
                this.P0.add(B0());
                this.Q0.add(str2);
            } else {
                int indexOf = this.N0.indexOf(str);
                this.O0.set(indexOf, DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime()));
                this.P0.set(indexOf, B0());
                this.Q0.set(indexOf, str2);
            }
            FileOutputStream openFileOutput = openFileOutput(this.L0 + "-" + y0(str.getBytes()) + ".zip", 0);
            openFileOutput.write(c1(m.b().a()));
            openFileOutput.close();
            h1();
        } catch (FileNotFoundException e8) {
            e8.printStackTrace();
        } catch (IOException e9) {
            e9.printStackTrace();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(DialogInterface dialogInterface, int i8) {
        if (this.N0.size() > 0 && this.N0.indexOf(this.M0) > -1) {
            this.P0.remove(this.N0.indexOf(this.M0));
            this.O0.remove(this.N0.indexOf(this.M0));
            this.Q0.remove(this.N0.indexOf(this.M0));
            this.N0.remove(this.M0);
            File filesDir = getFilesDir();
            new File(filesDir, this.L0 + "-" + y0(this.M0.getBytes()) + ".zip").delete();
        }
        if (this.N0.size() <= 0) {
            e1();
        }
        h1();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E0(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(EditText editText, int i8, String str, DialogInterface dialogInterface, int i9) {
        if (editText.getText().toString().length() <= i8) {
            x0(editText.getText().toString(), str);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G0(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(final String str, DialogInterface dialogInterface, int i8) {
        final EditText editText = new EditText(this);
        editText.setHint("");
        editText.setInputType(1);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(25)});
        b H = new b(this).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).o("Save preset as");
        H.A("Max 25 chars.").I(editText).E("Add preset", new DialogInterface.OnClickListener() { // from class: z6.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i9) {
                ManagerActivity.this.F0(editText, r3, str, dialogInterface2, i9);
            }
        }).B("Cancel", d.f11582a).q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(String[] strArr, String str, DialogInterface dialogInterface, int i8) {
        if (!strArr[i8].equals("Cancel")) {
            x0(strArr[i8], str);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(final String str, DialogInterface dialogInterface, int i8) {
        ArrayList arrayList = new ArrayList(this.N0);
        arrayList.add("Cancel");
        final String[] strArr = (String[]) arrayList.toArray(new String[0]);
        new b(this).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).o("Replace preset").z(strArr, new DialogInterface.OnClickListener() { // from class: z6.w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i9) {
                ManagerActivity.this.I0(strArr, str, dialogInterface2, i9);
            }
        }).q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(DialogInterface dialogInterface, int i8) {
        Intent intent = new Intent();
        intent.putExtra("type", "stream");
        intent.putExtra("name", "if you see this i fucked up");
        intent.putExtra("requestCode", 47791);
        setResult(-1, intent);
        finish();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(View view) {
        b1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(View view) {
        z0();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(View view) {
        d1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(View view) {
        f1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(View view) {
        j1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0(EditText editText, int i8, DialogInterface dialogInterface, int i9) {
        if (editText.getText().toString().length() <= i8 && !this.N0.contains(editText.getText().toString())) {
            File filesDir = getFilesDir();
            File file = new File(filesDir, this.L0 + "-" + y0(this.M0.getBytes()) + ".zip");
            file.renameTo(new File(filesDir, this.L0 + "-" + y0(editText.getText().toString().getBytes()) + ".zip"));
            List<String> list = this.N0;
            list.set(list.indexOf(this.M0), editText.getText().toString());
            h1();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R0(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0() {
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, (int) R.layout.params_listview, new String[0]);
        ListView listView = (ListView) findViewById(R.id.paramsList);
        listView.setAdapter((ListAdapter) arrayAdapter);
        a.z(listView, -1);
        ((TextView) findViewById(R.id.name_manager)).setText("N/C");
        ((TextView) findViewById(R.id.ts_manager)).setText("N/C");
        ((TextView) findViewById(R.id.prod_manager)).setText("N/C");
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0() {
        new b(this).o("Error").A("Please connect to your scooter and try again.").v(getResources().getDrawable(R.drawable.alert_dialog_bg)).q();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0() {
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, (int) R.layout.f11747t, new ArrayList(this.N0));
        arrayAdapter.setNotifyOnChange(true);
        arrayAdapter.setDropDownViewResource(17367049);
        this.R0.setAdapter((SpinnerAdapter) arrayAdapter);
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(String str, String[] strArr) {
        this.M0 = str;
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, (int) R.layout.params_listview, strArr);
        ListView listView = (ListView) findViewById(R.id.paramsList);
        listView.setAdapter((ListAdapter) arrayAdapter);
        a.z(listView, -1);
        ((TextView) findViewById(R.id.name_manager)).setText(str);
        ((TextView) findViewById(R.id.ts_manager)).setText(this.O0.get(this.N0.indexOf(str)));
        ((TextView) findViewById(R.id.prod_manager)).setText(this.P0.get(this.N0.indexOf(str)));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(final String str) {
        try {
            this.M0 = str;
            ZipInputStream zipInputStream = new ZipInputStream(openFileInput(this.L0 + "-" + y0(this.M0.getBytes()) + ".zip"));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(zipInputStream));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        Log.e("entry", name);
                        if (nextEntry.getSize() >= 0 && name.equals("params.txt")) {
                            StringBuilder sb = new StringBuilder();
                            Boolean bool = Boolean.TRUE;
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                } else if (bool.booleanValue()) {
                                    sb.append(readLine);
                                    bool = Boolean.FALSE;
                                } else {
                                    sb.append("\n");
                                    sb.append(readLine);
                                }
                            }
                            final String[] split = sb.toString().substring(1).split("\\n-");
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.q
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ManagerActivity.this.V0(str, split);
                                }
                            });
                        }
                    } else {
                        try {
                            bufferedReader.close();
                            return;
                        } catch (IOException e8) {
                            e = e8;
                            e.printStackTrace();
                            return;
                        }
                    }
                } catch (IOException e9) {
                    e9.printStackTrace();
                    try {
                        bufferedReader.close();
                        return;
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                        return;
                    }
                }
            }
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0() {
        try {
            FileOutputStream openFileOutput = openFileOutput(this.L0 + "-" + y0(this.M0.getBytes()) + ".zip", 0);
            openFileOutput.write(c1(new URL(this.Q0.get(this.N0.indexOf(this.M0))).openStream()));
            openFileOutput.close();
            this.P0.set(this.N0.indexOf(this.M0), B0());
            this.O0.set(this.N0.indexOf(this.M0), DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime()));
            h1();
        } catch (FileNotFoundException e8) {
            e8.printStackTrace();
        } catch (IOException e9) {
            e9.printStackTrace();
        }
        h1();
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0(DialogInterface dialogInterface, int i8) {
        new Thread(new Runnable() { // from class: z6.n
            @Override // java.lang.Runnable
            public final void run() {
                ManagerActivity.this.X0();
            }
        }).start();
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z0(DialogInterface dialogInterface, int i8) {
    }

    public static byte[] c1(InputStream inputStream) {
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

    public static String y0(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i8 = 0; i8 < bArr.length; i8++) {
            int i9 = bArr[i8] & 255;
            int i10 = i8 * 2;
            char[] cArr2 = T0;
            cArr[i10] = cArr2[i9 >>> 4];
            cArr[i10 + 1] = cArr2[i9 & 15];
        }
        return new String(cArr);
    }

    public ArrayList<String> A0(String str) {
        SharedPreferences sharedPreferences = getSharedPreferences(str, 0);
        int i8 = sharedPreferences.getInt("size", 0);
        String[] strArr = new String[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            strArr[i9] = sharedPreferences.getString(String.valueOf(i9), null);
        }
        return new ArrayList<>(Arrays.asList(strArr));
    }

    public String B0() {
        StringBuilder sb;
        PrintStream printStream;
        String str;
        String str2 = "";
        try {
            String str3 = this.L0;
            if (Arrays.asList("pro", "pro2", "1s", "lite", "m365", "mi3").contains(str3)) {
                str3 = "mi";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new URL("https://api.cfw.sh/" + str3 + "?get_rev=on").openStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                str2 = readLine;
            }
            bufferedReader.close();
        } catch (MalformedURLException e8) {
            printStream = System.out;
            sb = new StringBuilder();
            sb.append("Malformed URL: ");
            str = e8.getMessage();
            sb.append(str);
            printStream.println(sb.toString());
            return str2;
        } catch (IOException e9) {
            printStream = System.out;
            sb = new StringBuilder();
            sb.append("I/O Error: ");
            str = e9.getMessage();
            sb.append(str);
            printStream.println(sb.toString());
            return str2;
        }
        return str2;
    }

    public void a1() {
        this.N0 = A0(this.L0);
        this.O0 = A0(this.L0 + "_modified");
        this.Q0 = A0(this.L0 + "_address");
        this.P0 = A0(this.L0 + "_rev");
        if (this.N0.size() > 0) {
            this.M0 = this.N0.get(0);
        }
    }

    public void b1() {
        Intent intent = new Intent(this, BuilderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("model", this.L0);
        intent.putExtras(bundle);
        startActivityForResult(intent, 64175);
    }

    public void d1() {
        if (this.M0 != null) {
            final EditText editText = new EditText(this);
            editText.setHint("");
            editText.setText(this.M0);
            editText.setInputType(1);
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(25)});
            b bVar = new b(this);
            b H = bVar.o("Rename preset " + this.M0);
            H.A("Enter new name, max 25 chars.").I(editText).E("Rename", new DialogInterface.OnClickListener() { // from class: z6.s
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    ManagerActivity.this.Q0(editText, r3, dialogInterface, i8);
                }
            }).B("Cancel", x.f11668a).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).q();
        }
    }

    void e1() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.j
            @Override // java.lang.Runnable
            public final void run() {
                ManagerActivity.this.S0();
            }
        });
    }

    public void f1() {
        if (this.S0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.l
                @Override // java.lang.Runnable
                public final void run() {
                    ManagerActivity.this.T0();
                }
            });
            return;
        }
        String str = this.M0;
        if (str != null && !str.equals("")) {
            Intent intent = new Intent();
            intent.putExtra("result", this.L0 + "-" + y0(this.M0.getBytes()) + ".zip");
            intent.putExtra("name", this.M0);
            intent.putExtra("type", "preset");
            intent.putExtra("requestCode", 47791);
            setResult(-1, intent);
            finish();
        }
    }

    public void g1(String str, List<String> list) {
        SharedPreferences.Editor edit = getSharedPreferences(str, 0).edit();
        edit.putInt("size", list.size());
        for (int i8 = 0; i8 < list.size(); i8++) {
            edit.putString(String.valueOf(i8), list.get(i8));
        }
        edit.apply();
    }

    public void h1() {
        g1(this.L0, this.N0);
        g1(this.L0 + "_modified", this.O0);
        g1(this.L0 + "_rev", this.P0);
        g1(this.L0 + "_address", this.Q0);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: z6.k
            @Override // java.lang.Runnable
            public final void run() {
                ManagerActivity.this.U0();
            }
        });
    }

    public void i1(final String str) {
        new Thread(new Runnable() { // from class: z6.o
            @Override // java.lang.Runnable
            public final void run() {
                ManagerActivity.this.W0(str);
            }
        }).start();
    }

    public void j1() {
        if (this.M0 != null) {
            b bVar = new b(this);
            bVar.o("Update preset " + this.M0).A("The cached file will be updated to latest patcher version. This cannot be undone.").E("Update", new DialogInterface.OnClickListener() { // from class: z6.r
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    ManagerActivity.this.Y0(dialogInterface, i8);
                }
            }).B("Cancel", y.f11671a).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).q();
        }
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i8, int i9, Intent intent) {
        final String stringExtra;
        super.onActivityResult(i8, i9, intent);
        if (i8 == 64175 && intent != null && (stringExtra = intent.getStringExtra("result")) != null && stringExtra.startsWith("https://api.cfw.sh/")) {
            try {
                new URL(stringExtra);
                Log.e("got it", stringExtra);
                String str = "Would like to flash now, or create/replace a preset?";
                if (this.S0) {
                    str = "Would like to create a preset, or replace an existing one?";
                }
                b bVar = new b(this);
                bVar.A("You've made a new CFW! \n" + str).w(true).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).B("Create", new DialogInterface.OnClickListener() { // from class: z6.u
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        ManagerActivity.this.H0(stringExtra, dialogInterface, i10);
                    }
                });
                if (this.N0.size() > 0) {
                    bVar.E("Replace", new DialogInterface.OnClickListener() { // from class: z6.v
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            ManagerActivity.this.J0(stringExtra, dialogInterface, i10);
                        }
                    });
                }
                if (!this.S0) {
                    bVar.C("Flash", new DialogInterface.OnClickListener() { // from class: z6.b
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            ManagerActivity.this.K0(dialogInterface, i10);
                        }
                    });
                }
                bVar.q();
            } catch (Exception unused) {
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(R.style.AppTheme);
        setContentView(R.layout.activity_manager);
        W((Toolbar) findViewById(R.id.toolbar_manager));
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.L0 = extras.getString("model");
            this.S0 = extras.getBoolean("offline");
        }
        if (O() != null) {
            String str = "CFW Manager";
            if (this.S0) {
                str = str + " (detached)";
            }
            O().v(str);
            O().s(true);
            O().t(true);
        }
        View findViewById = findViewById(R.id.createCFW);
        View findViewById2 = findViewById(R.id.deletePreset);
        View findViewById3 = findViewById(R.id.renamePreset);
        View findViewById4 = findViewById(R.id.returnPreset);
        View findViewById5 = findViewById(R.id.updCached);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: z6.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManagerActivity.this.L0(view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: z6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManagerActivity.this.M0(view);
            }
        });
        findViewById3.setOnClickListener(new View.OnClickListener() { // from class: z6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManagerActivity.this.N0(view);
            }
        });
        findViewById4.setOnClickListener(new View.OnClickListener() { // from class: z6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManagerActivity.this.O0(view);
            }
        });
        findViewById5.setOnClickListener(new View.OnClickListener() { // from class: z6.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManagerActivity.this.P0(view);
            }
        });
        a1();
        Spinner spinner = (Spinner) findViewById(R.id.spinnerpresets);
        this.R0 = spinner;
        spinner.setOnItemSelectedListener(this);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, (int) R.layout.f11747t, new ArrayList(this.N0));
        arrayAdapter.setNotifyOnChange(true);
        arrayAdapter.setDropDownViewResource(17367049);
        this.R0.setAdapter((SpinnerAdapter) arrayAdapter);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
        i1((String) adapterView.getItemAtPosition(i8));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void x0(final String str, final String str2) {
        new Thread(new Runnable() { // from class: z6.p
            @Override // java.lang.Runnable
            public final void run() {
                ManagerActivity.this.C0(str, str2);
            }
        }).start();
    }

    public void z0() {
        if (this.M0 != null) {
            b bVar = new b(this);
            bVar.o("Delete preset " + this.M0).A("Are you sure? This cannot be undone.").E("I'm sure", new DialogInterface.OnClickListener() { // from class: z6.m
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    ManagerActivity.this.D0(dialogInterface, i8);
                }
            }).B("No", z6.c.f11578a).v(getResources().getDrawable(R.drawable.alert_dialog_bg)).q();
        }
    }
}

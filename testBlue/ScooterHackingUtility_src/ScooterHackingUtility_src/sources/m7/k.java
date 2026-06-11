package m7;

import a1.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.widget.TextView;
import m1.b;
import sh.cfw.utility.R;
import z0.b;

/* loaded from: classes.dex */
public class k {
    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(DialogInterface dialogInterface, int i8) {
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(String[] strArr, Context context, DialogInterface dialogInterface, int i8) {
        String str = strArr[i8];
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case -1524957564:
                if (str.equals("App contributions")) {
                    c8 = 0;
                    break;
                }
                break;
            case -860841559:
                if (str.equals("SHFW contributions")) {
                    c8 = 1;
                    break;
                }
                break;
            case -361267093:
                if (str.equals("Special thanks to")) {
                    c8 = 2;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                m(context);
                return;
            case 1:
                n(context);
                return;
            case 2:
                o("Special thanks to", "CamiAlfa, BotoX, K Toffel, Kenny, Knocker, m0zz, schorlescooter, Topol, Osbert\n... and to all our testers!", true, context);
                return;
            default:
                return;
        }
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Context context, DialogInterface dialogInterface, int i8) {
        Intent makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
        makeMainSelectorActivity.setData(Uri.parse("https://scooterhack.in/discord"));
        context.startActivity(makeMainSelectorActivity);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Context context, DialogInterface dialogInterface, int i8) {
        Intent makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
        makeMainSelectorActivity.setData(Uri.parse("https://scooterhack.in/donate"));
        context.startActivity(makeMainSelectorActivity);
    }

    /* INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Context context, DialogInterface dialogInterface, int i8) {
        Intent makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
        makeMainSelectorActivity.setData(Uri.parse("https://scooterhack.in/tgchat"));
        context.startActivity(makeMainSelectorActivity);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static void k(final Context context) {
        final String[] strArr = {"App contributions", "SHFW contributions", "Special thanks to"};
        new b(context).v(context.getResources().getDrawable(R.drawable.alert_dialog_bg)).o("Contributions").B("Cancel", j.f8489a).z(strArr, new DialogInterface.OnClickListener() { // from class: m7.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                k.g(strArr, context, dialogInterface, i8);
            }
        }).q();
    }

    public static void l(final Context context) {
        SpannableString spannableString = new SpannableString("App version: 2.0.4\n\nThis app is considered intellectual property of ScooterHacking.org. Redistributing the app without prior authorization is prohibited and will result in takedown requests and/or legal actions.\nThis app is free to download/use, and while we do support donations, they should be sent directly to https://donate.scooterhacking.org\nApp distributed without any warranty. Use at your own risks!\nAlthough most firmware versions are supported, we strongly encourage you to avoid official updates.\n\nIf you need a dashboard app or a replacement for the Ninebot app, please use NineDash (Ninebot) or M365 Dashboard (Xiaomi)\nhttp://scooterhack.in/ninedash - http://scooterhack.in/m365dashboard\n");
        Linkify.addLinks(spannableString, 15);
        androidx.appcompat.app.b a8 = new b(context).v(context.getResources().getDrawable(R.drawable.alert_dialog_bg)).o("About ScooterHacking Utility").A(spannableString).E("Discord", new DialogInterface.OnClickListener() { // from class: m7.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                k.h(context, dialogInterface, i8);
            }
        }).C("Donate", new DialogInterface.OnClickListener() { // from class: m7.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                k.i(context, dialogInterface, i8);
            }
        }).B("Telegram", new DialogInterface.OnClickListener() { // from class: m7.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                k.j(context, dialogInterface, i8);
            }
        }).a();
        a8.show();
        ((TextView) a8.findViewById(16908299)).setMovementMethod(LinkMovementMethod.getInstance());
    }

    private static void m(Context context) {
        new b.C0163b(context).a(new a.b("Charles/Lothean | ScooterHacking.org owner").a("App back-end, UX/UI, scooter communication, firmware integration").c("https://www.scooterhacking.org").b(), new a.b("Bastian/Basse | ScooterHacking.org & Scootbatt developer").a("App back-end & UX/UI").c("http://basse.surge.sh").b(), new a.b("paulederbaus | ScooterHacking.org developer").a("UX/UI & SHFW integration").c("https://www.scooterhacking.org").b(), new a.b("majsi | ScooterHacking.org co-admin").a("Crypto & protocol reverse-engineering and integrations, firmware dumps").c("https://www.scooterhacking.org").b(), new a.b("Fox Master | ScooterHacking.org co-admin").a("Data mining & firmware dumps").c("https://www.scooterhacking.org").b(), new a.b("Buho | M365 Dashboard/Ninedash").a("Crypto integration").b(), new a.b("kai-morich").a("BLE service").b(), new a.b("jjoe64").a("Graph library").b()).b().b("App contributions");
    }

    private static void n(Context context) {
        new b.C0163b(context).a(new a.b("majsi | ScooterHacking.org co-admin").a("Doing the hard work: coming up with technical solutions that we use as a base").b(), new a.b("Charles/Lothean | ScooterHacking.org owner").a("Project coordinator, developer").b(), new a.b("paulederbaus | ScooterHacking.org developer").a("developer").b()).b().b("SHFW contributions");
    }

    private static androidx.appcompat.app.b o(String str, String str2, boolean z7, Context context) {
        androidx.appcompat.app.b a8 = new m1.b(context).v(context.getResources().getDrawable(R.drawable.alert_dialog_bg)).a();
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setGravity(17);
        textView.setPadding(0, 50, 0, 0);
        textView.setTextSize(18.0f);
        a8.j(textView);
        a8.k(str2);
        a8.setCancelable(z7);
        a8.show();
        ((TextView) a8.findViewById(16908299)).setGravity(17);
        return a8;
    }
}

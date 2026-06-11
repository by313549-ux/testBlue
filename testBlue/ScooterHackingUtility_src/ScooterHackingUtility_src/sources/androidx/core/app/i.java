package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.h;
import androidx.core.graphics.drawable.IconCompat;
import b0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n.b;

/* loaded from: classes.dex */
class i {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1930a;

    /* renamed from: b  reason: collision with root package name */
    private final Notification.Builder f1931b;

    /* renamed from: c  reason: collision with root package name */
    private final h.c f1932c;

    /* renamed from: d  reason: collision with root package name */
    private RemoteViews f1933d;

    /* renamed from: e  reason: collision with root package name */
    private RemoteViews f1934e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Bundle> f1935f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f1936g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    private int f1937h;

    /* renamed from: i  reason: collision with root package name */
    private RemoteViews f1938i;

    /* INFO: Access modifiers changed from: package-private */
    public i(h.c cVar) {
        int i8;
        Icon icon;
        List<String> d8;
        String str;
        Bundle bundle;
        this.f1932c = cVar;
        this.f1930a = cVar.f1904a;
        int i9 = Build.VERSION.SDK_INT;
        Context context = cVar.f1904a;
        this.f1931b = i9 >= 26 ? new Notification.Builder(context, cVar.K) : new Notification.Builder(context);
        Notification notification = cVar.S;
        this.f1931b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, cVar.f1912i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(cVar.f1908e).setContentText(cVar.f1909f).setContentInfo(cVar.f1914k).setContentIntent(cVar.f1910g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(cVar.f1911h, (notification.flags & 128) != 0).setLargeIcon(cVar.f1913j).setNumber(cVar.f1915l).setProgress(cVar.f1923t, cVar.f1924u, cVar.f1925v);
        if (i9 < 21) {
            this.f1931b.setSound(notification.sound, notification.audioStreamType);
        }
        if (i9 >= 16) {
            this.f1931b.setSubText(cVar.f1920q).setUsesChronometer(cVar.f1918o).setPriority(cVar.f1916m);
            Iterator<h.a> it = cVar.f1905b.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            Bundle bundle2 = cVar.D;
            if (bundle2 != null) {
                this.f1936g.putAll(bundle2);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (cVar.f1929z) {
                    this.f1936g.putBoolean("android.support.localOnly", true);
                }
                String str2 = cVar.f1926w;
                if (str2 != null) {
                    this.f1936g.putString("android.support.groupKey", str2);
                    if (cVar.f1927x) {
                        bundle = this.f1936g;
                        str = "android.support.isGroupSummary";
                    } else {
                        bundle = this.f1936g;
                        str = "android.support.useSideChannel";
                    }
                    bundle.putBoolean(str, true);
                }
                String str3 = cVar.f1928y;
                if (str3 != null) {
                    this.f1936g.putString("android.support.sortKey", str3);
                }
            }
            this.f1933d = cVar.H;
            this.f1934e = cVar.I;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 17) {
            this.f1931b.setShowWhen(cVar.f1917n);
        }
        if (i10 >= 19 && i10 < 21 && (d8 = d(e(cVar.f1906c), cVar.V)) != null && !d8.isEmpty()) {
            this.f1936g.putStringArray("android.people", (String[]) d8.toArray(new String[d8.size()]));
        }
        if (i10 >= 20) {
            this.f1931b.setLocalOnly(cVar.f1929z).setGroup(cVar.f1926w).setGroupSummary(cVar.f1927x).setSortKey(cVar.f1928y);
            this.f1937h = cVar.O;
        }
        if (i10 >= 21) {
            this.f1931b.setCategory(cVar.C).setColor(cVar.E).setVisibility(cVar.F).setPublicVersion(cVar.G).setSound(notification.sound, notification.audioAttributes);
            List<String> d9 = i10 < 28 ? d(e(cVar.f1906c), cVar.V) : cVar.V;
            if (d9 != null && !d9.isEmpty()) {
                for (String str4 : d9) {
                    this.f1931b.addPerson(str4);
                }
            }
            this.f1938i = cVar.J;
            if (cVar.f1907d.size() > 0) {
                Bundle bundle3 = cVar.c().getBundle("android.car.EXTENSIONS");
                bundle3 = bundle3 == null ? new Bundle() : bundle3;
                Bundle bundle4 = new Bundle(bundle3);
                Bundle bundle5 = new Bundle();
                for (int i11 = 0; i11 < cVar.f1907d.size(); i11++) {
                    bundle5.putBundle(Integer.toString(i11), j.b(cVar.f1907d.get(i11)));
                }
                bundle3.putBundle("invisible_actions", bundle5);
                bundle4.putBundle("invisible_actions", bundle5);
                cVar.c().putBundle("android.car.EXTENSIONS", bundle3);
                this.f1936g.putBundle("android.car.EXTENSIONS", bundle4);
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23 && (icon = cVar.U) != null) {
            this.f1931b.setSmallIcon(icon);
        }
        if (i12 >= 24) {
            this.f1931b.setExtras(cVar.D).setRemoteInputHistory(cVar.f1922s);
            RemoteViews remoteViews = cVar.H;
            if (remoteViews != null) {
                this.f1931b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = cVar.I;
            if (remoteViews2 != null) {
                this.f1931b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = cVar.J;
            if (remoteViews3 != null) {
                this.f1931b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i12 >= 26) {
            this.f1931b.setBadgeIconType(cVar.L).setSettingsText(cVar.f1921r).setShortcutId(cVar.M).setTimeoutAfter(cVar.N).setGroupAlertBehavior(cVar.O);
            if (cVar.B) {
                this.f1931b.setColorized(cVar.A);
            }
            if (!TextUtils.isEmpty(cVar.K)) {
                this.f1931b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i12 >= 28) {
            Iterator<k> it2 = cVar.f1906c.iterator();
            while (it2.hasNext()) {
                this.f1931b.addPerson(it2.next().h());
            }
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 29) {
            this.f1931b.setAllowSystemGeneratedContextualActions(cVar.Q);
            this.f1931b.setBubbleMetadata(h.b.a(cVar.R));
        }
        if (a.c() && (i8 = cVar.P) != 0) {
            this.f1931b.setForegroundServiceBehavior(i8);
        }
        if (cVar.T) {
            if (this.f1932c.f1927x) {
                this.f1937h = 2;
            } else {
                this.f1937h = 1;
            }
            this.f1931b.setVibrate(null);
            this.f1931b.setSound(null);
            int i14 = notification.defaults & (-2);
            notification.defaults = i14;
            int i15 = i14 & (-3);
            notification.defaults = i15;
            this.f1931b.setDefaults(i15);
            if (i13 >= 26) {
                if (TextUtils.isEmpty(this.f1932c.f1926w)) {
                    this.f1931b.setGroup("silent");
                }
                this.f1931b.setGroupAlertBehavior(this.f1937h);
            }
        }
    }

    private void a(h.a aVar) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 20) {
            IconCompat e8 = aVar.e();
            Notification.Action.Builder builder = i8 >= 23 ? new Notification.Action.Builder(e8 != null ? e8.n() : null, aVar.i(), aVar.a()) : new Notification.Action.Builder(e8 != null ? e8.c() : 0, aVar.i(), aVar.a());
            if (aVar.f() != null) {
                for (RemoteInput remoteInput : l.b(aVar.f())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            Bundle bundle = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
            bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 24) {
                builder.setAllowGeneratedReplies(aVar.b());
            }
            bundle.putInt("android.support.action.semanticAction", aVar.g());
            if (i9 >= 28) {
                builder.setSemanticAction(aVar.g());
            }
            if (i9 >= 29) {
                builder.setContextual(aVar.j());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", aVar.h());
            builder.addExtras(bundle);
            this.f1931b.addAction(builder.build());
        } else if (i8 >= 16) {
            this.f1935f.add(j.f(this.f1931b, aVar));
        }
    }

    private static List<String> d(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        b bVar = new b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> e(List<k> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (k kVar : list) {
            arrayList.add(kVar.g());
        }
        return arrayList;
    }

    private void f(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        int i8 = notification.defaults & (-2);
        notification.defaults = i8;
        notification.defaults = i8 & (-3);
    }

    public Notification b() {
        h.d dVar = this.f1932c.f1919p;
        Notification c8 = c();
        RemoteViews remoteViews = this.f1932c.H;
        if (remoteViews != null) {
            c8.contentView = remoteViews;
        }
        return c8;
    }

    protected Notification c() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            return this.f1931b.build();
        }
        if (i8 >= 24) {
            Notification build = this.f1931b.build();
            if (this.f1937h != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f1937h != 2)) {
                    f(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f1937h == 1) {
                    f(build);
                }
            }
            return build;
        } else if (i8 >= 21) {
            this.f1931b.setExtras(this.f1936g);
            Notification build2 = this.f1931b.build();
            RemoteViews remoteViews = this.f1933d;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f1934e;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f1938i;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.f1937h != 0) {
                if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.f1937h != 2)) {
                    f(build2);
                }
                if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f1937h == 1) {
                    f(build2);
                }
            }
            return build2;
        } else if (i8 >= 20) {
            this.f1931b.setExtras(this.f1936g);
            Notification build3 = this.f1931b.build();
            RemoteViews remoteViews4 = this.f1933d;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f1934e;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.f1937h != 0) {
                if (!(build3.getGroup() == null || (build3.flags & 512) == 0 || this.f1937h != 2)) {
                    f(build3);
                }
                if (build3.getGroup() != null && (build3.flags & 512) == 0 && this.f1937h == 1) {
                    f(build3);
                }
            }
            return build3;
        } else if (i8 >= 19) {
            SparseArray<Bundle> a8 = j.a(this.f1935f);
            if (a8 != null) {
                this.f1936g.putSparseParcelableArray("android.support.actionExtras", a8);
            }
            this.f1931b.setExtras(this.f1936g);
            Notification build4 = this.f1931b.build();
            RemoteViews remoteViews6 = this.f1933d;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f1934e;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (i8 < 16) {
            return this.f1931b.getNotification();
        } else {
            Notification build5 = this.f1931b.build();
            Bundle a9 = h.a(build5);
            Bundle bundle = new Bundle(this.f1936g);
            for (String str : this.f1936g.keySet()) {
                if (a9.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            a9.putAll(bundle);
            SparseArray<Bundle> a10 = j.a(this.f1935f);
            if (a10 != null) {
                h.a(build5).putSparseParcelableArray("android.support.actionExtras", a10);
            }
            RemoteViews remoteViews8 = this.f1933d;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f1934e;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }
}

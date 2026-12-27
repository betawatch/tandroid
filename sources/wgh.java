// default package

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wgh {
    public static final lr6 u = new lr6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final k48 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final jq2 i;
    public final Resources j;
    public t11 k;
    public x5b l;
    public g38 m;
    public g38 n;
    public g38 o;
    public g38 p;
    public g38 q;
    public g38 r;
    public g38 s;
    public g38 t;

    public wgh(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        lr6 lr6Var = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        g4h.h(hg1Var);
        g4h.e("Must be called from the main thread.");
        kg1 kg1Var = hg1Var.e;
        g4h.h(kg1Var);
        ig1 ig1Var = kg1Var.f;
        g4h.h(ig1Var);
        k48 k48Var = ig1Var.d;
        g4h.h(k48Var);
        this.c = k48Var;
        ig1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ig1Var.a);
        String str = k48Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = k48Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(k48Var.L);
        this.i = new jq2(context.getApplicationContext(), new my5(1, dimensionPixelSize, dimensionPixelSize));
        if (c4h.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        chh.a(edh.y0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final g38 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        k48 k48Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    g38 g38Var = this.r;
                    if (g38Var != null) {
                        return g38Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    lr6 lr6Var = qsh.a;
                    int i3 = k48Var.H;
                    if (j == 10000) {
                        i3 = k48Var.I;
                    } else if (j == 30000) {
                        i3 = k48Var.J;
                    }
                    int i4 = k48Var.V;
                    if (j == 10000) {
                        i4 = k48Var.W;
                    } else if (j == 30000) {
                        i4 = k48Var.X;
                    }
                    g38 b = new f38(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    g38 g38Var2 = this.o;
                    if (g38Var2 != null) {
                        return g38Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    g38 b2 = new f38(k48Var.r, pendingIntent, resources.getString(k48Var.Q)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    g38 g38Var3 = this.p;
                    if (g38Var3 != null) {
                        return g38Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    g38 b3 = new f38(k48Var.s, pendingIntent, resources.getString(k48Var.R)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    g38 g38Var4 = this.t;
                    if (g38Var4 != null) {
                        return g38Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    g38 b4 = new f38(k48Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(k48Var.Y)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    g38 g38Var5 = this.s;
                    if (g38Var5 != null) {
                        return g38Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    g38 b5 = new f38(k48Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(k48Var.Y, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    t11 t11Var = this.k;
                    int i5 = t11Var.b;
                    if (!t11Var.a) {
                        g38 g38Var6 = this.m;
                        if (g38Var6 != null) {
                            return g38Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        g38 b6 = new f38(k48Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(k48Var.P)).b();
                        this.m = b6;
                        return b6;
                    }
                    g38 g38Var7 = this.n;
                    if (g38Var7 != null) {
                        return g38Var7;
                    }
                    if (i5 == 2) {
                        i = k48Var.f;
                        i2 = k48Var.N;
                    } else {
                        i = k48Var.h;
                        i2 = k48Var.O;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    g38 b7 = new f38(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    g38 g38Var8 = this.q;
                    if (g38Var8 != null) {
                        return g38Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    lr6 lr6Var2 = qsh.a;
                    int i6 = k48Var.w;
                    if (j == 10000) {
                        i6 = k48Var.x;
                    } else if (j == 30000) {
                        i6 = k48Var.y;
                    }
                    int i7 = k48Var.S;
                    if (j == 10000) {
                        i7 = k48Var.T;
                    } else if (j == 30000) {
                        i7 = k48Var.U;
                    }
                    g38 b8 = new f38(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        lr6 lr6Var3 = u;
        Log.e(lr6Var3.a, lr6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        g38 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        x5b x5bVar = this.l;
        Bitmap bitmap = x5bVar == null ? null : (Bitmap) x5bVar.c;
        Context context = this.a;
        r38 r38Var = new r38(context, "cast_media_notification");
        r38Var.g(bitmap);
        k48 k48Var = this.c;
        r38Var.F.icon = k48Var.e;
        r38Var.e = r38.c((String) this.k.f);
        int i = 0;
        r38Var.f = r38.c(this.j.getString(k48Var.M, (String) this.k.g));
        r38Var.f(2, true);
        r38Var.k = false;
        r38Var.x = 1;
        ComponentName componentName = this.e;
        if (componentName == null) {
            activities = null;
        } else {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            intent.setComponent(componentName);
            ArrayList arrayList = new ArrayList();
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(context.getPackageManager());
            }
            if (component != null) {
                int size = arrayList.size();
                try {
                    for (Intent a2 = g2h.a(context, component); a2 != null; a2 = g2h.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                dld.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            r38Var.g = activities;
        }
        b5g b5gVar = k48Var.Z;
        lr6 lr6Var = u;
        if (b5gVar != null) {
            lr6Var.b("actionsProvider != null", new Object[0]);
            int[] b = qsh.b(b5gVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = qsh.a(b5gVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    p28 p28Var = (p28) obj;
                    String str = p28Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new f38(p28Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), p28Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            lr6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = k48Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                g38 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = k48Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            g38 g38Var = (g38) obj3;
            if (g38Var != null) {
                r38Var.b.add(g38Var);
            }
        }
        s38 s38Var = new s38();
        s38Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            s38Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            s38Var.f = mediaSessionCompat$Token;
        }
        r38Var.i(s38Var);
        notificationManager.notify("castMediaNotification", 1, r38Var.b());
    }
}

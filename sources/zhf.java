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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zhf {
    public static final ui6 u = new ui6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final xu7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final rn2 i;
    public final Resources j;
    public zz0 k;
    public wqb l;
    public tt7 m;
    public tt7 n;
    public tt7 o;
    public tt7 p;
    public tt7 q;
    public tt7 r;
    public tt7 s;
    public tt7 t;

    public zhf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        ui6 ui6Var = je1.l;
        n4f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        n4f.h(je1Var);
        n4f.e("Must be called from the main thread.");
        me1 me1Var = je1Var.e;
        n4f.h(me1Var);
        ke1 ke1Var = me1Var.f;
        n4f.h(ke1Var);
        xu7 xu7Var = ke1Var.d;
        n4f.h(xu7Var);
        this.c = xu7Var;
        ke1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ke1Var.a);
        String str = xu7Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = xu7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(xu7Var.I);
        this.i = new rn2(context.getApplicationContext(), new jq5(1, dimensionPixelSize, dimensionPixelSize));
        if (i4f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        fif.a(hef.v0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final tt7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        xu7 xu7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    tt7 tt7Var = this.r;
                    if (tt7Var != null) {
                        return tt7Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    ui6 ui6Var = ttf.a;
                    int i3 = xu7Var.E;
                    if (j == 10000) {
                        i3 = xu7Var.F;
                    } else if (j == 30000) {
                        i3 = xu7Var.G;
                    }
                    int i4 = xu7Var.S;
                    if (j == 10000) {
                        i4 = xu7Var.T;
                    } else if (j == 30000) {
                        i4 = xu7Var.U;
                    }
                    tt7 b = new st7(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.c;
                    tt7 tt7Var2 = this.o;
                    if (tt7Var2 != null) {
                        return tt7Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                    }
                    tt7 b2 = new st7(xu7Var.r, pendingIntent, resources.getString(xu7Var.N)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.d;
                    tt7 tt7Var3 = this.p;
                    if (tt7Var3 != null) {
                        return tt7Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    tt7 b3 = new st7(xu7Var.s, pendingIntent, resources.getString(xu7Var.O)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    tt7 tt7Var4 = this.t;
                    if (tt7Var4 != null) {
                        return tt7Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    tt7 b4 = new st7(xu7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(xu7Var.V)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    tt7 tt7Var5 = this.s;
                    if (tt7Var5 != null) {
                        return tt7Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    tt7 b5 = new st7(xu7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(xu7Var.V, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    zz0 zz0Var = this.k;
                    int i5 = zz0Var.b;
                    if (!zz0Var.a) {
                        tt7 tt7Var6 = this.m;
                        if (tt7Var6 != null) {
                            return tt7Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        tt7 b6 = new st7(xu7Var.n, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(xu7Var.M)).b();
                        this.m = b6;
                        return b6;
                    }
                    tt7 tt7Var7 = this.n;
                    if (tt7Var7 != null) {
                        return tt7Var7;
                    }
                    if (i5 == 2) {
                        i = xu7Var.f;
                        i2 = xu7Var.K;
                    } else {
                        i = xu7Var.h;
                        i2 = xu7Var.L;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    tt7 b7 = new st7(i, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    tt7 tt7Var8 = this.q;
                    if (tt7Var8 != null) {
                        return tt7Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    ui6 ui6Var2 = ttf.a;
                    int i6 = xu7Var.w;
                    if (j == 10000) {
                        i6 = xu7Var.x;
                    } else if (j == 30000) {
                        i6 = xu7Var.y;
                    }
                    int i7 = xu7Var.P;
                    if (j == 10000) {
                        i7 = xu7Var.Q;
                    } else if (j == 30000) {
                        i7 = xu7Var.R;
                    }
                    tt7 b8 = new st7(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        ui6 ui6Var3 = u;
        Log.e(ui6Var3.a, ui6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        tt7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        wqb wqbVar = this.l;
        Bitmap bitmap = wqbVar == null ? null : (Bitmap) wqbVar.c;
        Context context = this.a;
        eu7 eu7Var = new eu7(context, "cast_media_notification");
        eu7Var.g(bitmap);
        xu7 xu7Var = this.c;
        eu7Var.F.icon = xu7Var.e;
        eu7Var.e = eu7.c((String) this.k.f);
        int i = 0;
        eu7Var.f = eu7.c(this.j.getString(xu7Var.J, (String) this.k.g));
        eu7Var.f(2, true);
        eu7Var.k = false;
        eu7Var.x = 1;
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
                    for (Intent a2 = v2f.a(context, component); a2 != null; a2 = v2f.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                xob.c("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            eu7Var.g = activities;
        }
        c6e c6eVar = xu7Var.W;
        ui6 ui6Var = u;
        if (c6eVar != null) {
            ui6Var.b("actionsProvider != null", new Object[0]);
            int[] b = ttf.b(c6eVar);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = ttf.a(c6eVar);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    dt7 dt7Var = (dt7) obj;
                    String str = dt7Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new st7(dt7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), dt7Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            ui6Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = xu7Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                tt7 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = xu7Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            tt7 tt7Var = (tt7) obj3;
            if (tt7Var != null) {
                eu7Var.b.add(tt7Var);
            }
        }
        fu7 fu7Var = new fu7();
        fu7Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            fu7Var.e = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
        if (mediaSessionCompat$Token != null) {
            fu7Var.f = mediaSessionCompat$Token;
        }
        eu7Var.i(fu7Var);
        notificationManager.notify("castMediaNotification", 1, eu7Var.b());
    }
}

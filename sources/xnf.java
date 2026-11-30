// default package

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xnf {
    public static final mf6 v = new mf6("MediaSessionManager", null);
    public final Context a;
    public final nd1 b;
    public final ekd c;
    public final oca d;
    public final kq7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final jm2 h;
    public final jm2 i;
    public final qcf j;
    public final jb9 k;
    public final ake l;
    public final pif m;
    public dc9 n;
    public CastDevice o;
    public vy6 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public xnf(Context context, nd1 nd1Var, ekd ekdVar) {
        kq7 kq7Var;
        this.a = context;
        this.b = nd1Var;
        this.c = ekdVar;
        mf6 mf6Var = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        qcf qcfVar = null;
        this.d = kd1Var != null ? kd1Var.b() : null;
        ld1 ld1Var = nd1Var.f;
        this.e = ld1Var == null ? null : ld1Var.d;
        this.m = new pif(this, (byte) 2);
        String str = ld1Var == null ? null : ld1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ld1Var == null ? null : ld1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        jm2 jm2Var = new jm2(context);
        this.h = jm2Var;
        jm2Var.f = new ude(this);
        jm2 jm2Var2 = new jm2(context);
        this.i = jm2Var2;
        jm2Var2.f = new ltd(this);
        byte b = 3;
        this.k = new jb9(Looper.getMainLooper(), (byte) 3);
        mf6 mf6Var2 = qcf.u;
        ld1 ld1Var2 = nd1Var.f;
        if (ld1Var2 != null && (kq7Var = ld1Var2.d) != null) {
            r0e r0eVar = kq7Var.W;
            if (r0eVar != null) {
                ArrayList a = kof.a(r0eVar);
                int[] b2 = kof.b(r0eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b2 == null || (b2.length) == 0) {
                    Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b2) {
                        if (i < 0 || i >= size) {
                            Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            qcfVar = new qcf(context);
        }
        this.j = qcfVar;
        this.l = new ake(this, b);
    }

    public final void a(dc9 dc9Var, CastDevice castDevice) {
        ComponentName componentName;
        nd1 nd1Var = this.b;
        ld1 ld1Var = nd1Var == null ? null : nd1Var.f;
        if (this.q || nd1Var == null || ld1Var == null || this.e == null || dc9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = dc9Var;
        dc9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ld1Var.f;
        byte b = 1;
        if (z) {
            vy6 vy6Var = new vy6(context, "CastMediaSession", componentName, broadcast);
            this.p = vy6Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ps psVar = MediaMetadataCompat.d;
                if (psVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) psVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    kr5.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    vy6Var.r0(new MediaMetadataCompat(bundle));
                }
            }
            vy6Var.p0(new xk7(this, b), null);
            vy6Var.n0(true);
            this.c.T(vy6Var);
        }
        this.q = true;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        MediaInfo d;
        qu6 qu6Var;
        boolean z;
        boolean z2;
        bz0 bz0Var;
        Uri uri;
        z9b z9bVar;
        iv6 c;
        MediaInfo mediaInfo;
        dc9 dc9Var = this.n;
        if (dc9Var != null) {
            int s = dc9Var.s();
            MediaInfo d2 = dc9Var.d();
            if (dc9Var.k() && (c = dc9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!dc9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                qcf qcfVar = this.j;
                if (qcfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    dc9 dc9Var2 = this.n;
                    vy6 vy6Var = this.p;
                    if (castDevice != null && dc9Var2 != null && vy6Var != null && (d = dc9Var2.d()) != null && (qu6Var = d.d) != null) {
                        ArrayList arrayList = qu6Var.a;
                        n17 e = dc9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = dc9Var2.f() == 2;
                                int i2 = d.b;
                                qu6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = qu6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                bz0 bz0Var2 = new bz0(z3, i2, string, str, ((iy6) vy6Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                bz0Var = qcfVar.k;
                                if (bz0Var != null || z4 != bz0Var.a || i2 != bz0Var.b || !sd1.d(string, (String) bz0Var.f) || !sd1.d(str, (String) bz0Var.g) || z5 != bz0Var.c || z6 != bz0Var.d) {
                                    qcfVar.k = bz0Var2;
                                    qcfVar.b();
                                }
                                z9b z9bVar2 = new z9b((arrayList != null || arrayList.isEmpty()) ? null : (h0d) arrayList.get(0));
                                uri = (Uri) z9bVar2.b;
                                z9bVar = qcfVar.l;
                                if (z9bVar != null || !sd1.d(uri, (Uri) z9bVar.b)) {
                                    jm2 jm2Var = qcfVar.i;
                                    jm2Var.f = new qkc(qcfVar, z9bVar2, (byte) 16);
                                    jm2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (dc9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    qu6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = qu6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    bz0 bz0Var22 = new bz0(z3, i22, string2, str2, ((iy6) vy6Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    bz0Var = qcfVar.k;
                                    if (bz0Var != null) {
                                    }
                                    qcfVar.k = bz0Var22;
                                    qcfVar.b();
                                    z9b z9bVar22 = new z9b((arrayList != null || arrayList.isEmpty()) ? null : (h0d) arrayList.get(0));
                                    uri = (Uri) z9bVar22.b;
                                    z9bVar = qcfVar.l;
                                    if (z9bVar != null) {
                                    }
                                    jm2 jm2Var2 = qcfVar.i;
                                    jm2Var2.f = new qkc(qcfVar, z9bVar22, (byte) 16);
                                    jm2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (dc9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        qu6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = qu6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        bz0 bz0Var222 = new bz0(z3, i222, string22, str22, ((iy6) vy6Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        bz0Var = qcfVar.k;
                        if (bz0Var != null) {
                        }
                        qcfVar.k = bz0Var222;
                        qcfVar.b();
                        z9b z9bVar222 = new z9b((arrayList != null || arrayList.isEmpty()) ? null : (h0d) arrayList.get(0));
                        uri = (Uri) z9bVar222.b;
                        z9bVar = qcfVar.l;
                        if (z9bVar != null) {
                        }
                        jm2 jm2Var22 = qcfVar.i;
                        jm2Var22.f = new qkc(qcfVar, z9bVar222, (byte) 16);
                        jm2Var22.I(uri);
                    }
                }
                if (dc9Var.k()) {
                    return;
                }
                g(true);
            }
        }
    }

    public final long c(String str, int i, Bundle bundle) {
        long j;
        int hashCode = str.hashCode();
        if (hashCode != -945151566) {
            if (hashCode != -945080078) {
                if (hashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    int i2 = 3;
                    if (i == 3) {
                        j = 514;
                    } else {
                        i2 = i;
                        j = 512;
                    }
                    if (i2 != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                dc9 dc9Var = this.n;
                if (dc9Var != null && dc9Var.h()) {
                    n17 e = dc9Var.e();
                    vye.h(e);
                    if ((e.n & 128) != 0 || e.G != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) e.O.get(e.c);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            dc9 dc9Var2 = this.n;
            if (dc9Var2 != null && dc9Var2.h()) {
                n17 e2 = dc9Var2.e();
                vye.h(e2);
                if ((e2.n & 64) != 0 || e2.G != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) e2.O.get(e2.c);
                if (num2 != null && num2.intValue() < e2.H.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(qu6 qu6Var) {
        ld1 ld1Var = this.b.f;
        if (ld1Var != null) {
            ld1Var.b();
        }
        ArrayList arrayList = qu6Var.a;
        h0d h0dVar = (arrayList == null || arrayList.isEmpty()) ? null : (h0d) qu6Var.a.get(0);
        if (h0dVar == null) {
            return null;
        }
        return h0dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        vy6 vy6Var = this.p;
        if (vy6Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        vy6 vy6Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (vy6Var2 != null && (metadata = ((a) ((rn4) vy6Var2.c).b).a.getMetadata()) != null) {
            ps psVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        e44 e44Var = mediaMetadataCompat == null ? new e44((byte) 16) : new e44(mediaMetadataCompat);
        e44Var.Q(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        vy6Var.r0(new MediaMetadataCompat((Bundle) e44Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, qo7 qo7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        kq7 kq7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && kq7Var != null) {
                        long j = kq7Var.c;
                        mf6 mf6Var = kof.a;
                        int i = kq7Var.S;
                        if (j == 10000) {
                            i = kq7Var.T;
                        } else if (j == 30000) {
                            i = kq7Var.U;
                        }
                        int i2 = kq7Var.E;
                        if (j == 10000) {
                            i2 = kq7Var.F;
                        } else if (j == 30000) {
                            i2 = kq7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                kr5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string, i2, null);
                                this.s = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                    fVar.a(customAction4);
                                    break;
                                }
                            }
                        } else {
                            kr5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qo7Var != null) {
                    String str2 = qo7Var.c;
                    int i3 = qo7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                kr5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            kr5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        kr5.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && kq7Var != null) {
                        String string2 = context.getResources().getString(kq7Var.V);
                        int i4 = kq7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                kr5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            kr5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qo7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && kq7Var != null) {
                        String string3 = context.getResources().getString(kq7Var.V);
                        int i5 = kq7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                kr5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            kr5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qo7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && kq7Var != null) {
                        long j2 = kq7Var.c;
                        mf6 mf6Var2 = kof.a;
                        int i6 = kq7Var.P;
                        if (j2 == 10000) {
                            i6 = kq7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = kq7Var.R;
                        }
                        int i7 = kq7Var.w;
                        if (j2 == 10000) {
                            i7 = kq7Var.x;
                        } else if (j2 == 30000) {
                            i7 = kq7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                kr5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            kr5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qo7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (qo7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            jb9 jb9Var = this.k;
            ake akeVar = this.l;
            if (akeVar != null) {
                jb9Var.removeCallbacks(akeVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    jb9Var.postDelayed(akeVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        qcf qcfVar = this.j;
        if (qcfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            jm2 jm2Var = qcfVar.i;
            jm2Var.J();
            jm2Var.f = null;
            NotificationManager notificationManager = qcfVar.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (this.b.h) {
            this.k.removeCallbacks(this.l);
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat b;
        vy6 vy6Var;
        qu6 qu6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        vy6 vy6Var2 = this.p;
        if (vy6Var2 != null) {
            iy6 iy6Var = (iy6) vy6Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            dc9 dc9Var = this.n;
            kq7 kq7Var = this.e;
            if (dc9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (dc9Var.s() == 0 || dc9Var.j()) ? 0L : dc9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    r0e r0eVar = kq7Var != null ? kq7Var.W : null;
                    dc9 dc9Var2 = this.n;
                    long j = (dc9Var2 == null || dc9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (r0eVar != null) {
                        ArrayList a = kof.a(r0eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                qo7 qo7Var = (qo7) obj;
                                int i4 = size;
                                String str = qo7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, qo7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (kq7Var != null) {
                        ArrayList arrayList2 = kq7Var.a;
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            ArrayList arrayList3 = arrayList2;
                            String str2 = (String) obj2;
                            if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                i2 = size2;
                                j |= c(str2, i, bundle);
                            } else {
                                i2 = size2;
                                f(fVar, str2, null);
                            }
                            size2 = i2;
                            arrayList2 = arrayList3;
                        }
                    }
                    fVar.e = j;
                    b = fVar.b();
                }
            }
            vy6Var2.s0(b);
            if (kq7Var != null && kq7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (kq7Var != null && kq7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                iy6Var.a.setExtras(bundle);
            }
            if (i == 0) {
                vy6Var2.r0(new MediaMetadataCompat(new Bundle()));
                return;
            }
            if (this.n != null) {
                ComponentName componentName = this.f;
                if (componentName == null) {
                    activity = null;
                } else {
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
                }
                if (activity != null) {
                    iy6Var.a.setSessionActivity(activity);
                }
            }
            dc9 dc9Var3 = this.n;
            if (dc9Var3 == null || (vy6Var = this.p) == null || mediaInfo == null || (qu6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = qu6Var.b;
            long j2 = dc9Var3.j() ? 0L : mediaInfo.e;
            qu6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            qu6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            vy6 vy6Var3 = this.p;
            if (vy6Var3 == null || (metadata = ((a) ((rn4) vy6Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ps psVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            e44 e44Var = mediaMetadataCompat == null ? new e44((byte) 16) : new e44(mediaMetadataCompat);
            e44Var.R(j2);
            if (string != null) {
                e44Var.S("android.media.metadata.TITLE", string);
                e44Var.S("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                e44Var.S("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            vy6Var.r0(new MediaMetadataCompat((Bundle) e44Var.b));
            Uri d = d(qu6Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(qu6Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

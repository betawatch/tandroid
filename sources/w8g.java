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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w8g {
    public static final sr6 v = new sr6("MediaSessionManager", null);
    public final Context a;
    public final qg1 b;
    public final h5e c;
    public final xsa d;
    public final p48 e;
    public final ComponentName f;
    public final ComponentName g;
    public final rq2 h;
    public final rq2 i;
    public final qxf j;
    public final rq9 k;
    public final f5e l;
    public final o3g m;
    public lr9 n;
    public CastDevice o;
    public bb7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public w8g(Context context, qg1 qg1Var, h5e h5eVar) {
        p48 p48Var;
        this.a = context;
        this.b = qg1Var;
        this.c = h5eVar;
        sr6 sr6Var = ng1.l;
        zkf.e("Must be called from the main thread.");
        ng1 ng1Var = ng1.n;
        qxf qxfVar = null;
        this.d = ng1Var != null ? ng1Var.b() : null;
        og1 og1Var = qg1Var.f;
        this.e = og1Var == null ? null : og1Var.d;
        this.m = new o3g(this, (byte) 2);
        String str = og1Var == null ? null : og1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = og1Var == null ? null : og1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        rq2 rq2Var = new rq2(context);
        this.h = rq2Var;
        rq2Var.f = new tld((Object) this, (byte) 12);
        rq2 rq2Var2 = new rq2(context);
        this.i = rq2Var2;
        rq2Var2.f = new vld(this, (byte) 13);
        this.k = new rq9(Looper.getMainLooper(), (byte) 3);
        sr6 sr6Var2 = qxf.u;
        og1 og1Var2 = qg1Var.f;
        if (og1Var2 != null && (p48Var = og1Var2.d) != null) {
            vle vleVar = p48Var.Z;
            if (vleVar != null) {
                ArrayList a = j9g.a(vleVar);
                int[] b = j9g.b(vleVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            qxfVar = new qxf(context);
        }
        this.j = qxfVar;
        this.l = new f5e((Object) this, (byte) 6);
    }

    public final void a(lr9 lr9Var, CastDevice castDevice) {
        ComponentName componentName;
        qg1 qg1Var = this.b;
        og1 og1Var = qg1Var == null ? null : qg1Var.f;
        if (this.q || qg1Var == null || og1Var == null || this.e == null || lr9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = lr9Var;
        lr9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = og1Var.f;
        byte b = 1;
        if (z) {
            bb7 bb7Var = new bb7(context, "CastMediaSession", componentName, broadcast);
            this.p = bb7Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ru ruVar = MediaMetadataCompat.d;
                if (ruVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ruVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    wo6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    bb7Var.u0(new MediaMetadataCompat(bundle));
                }
            }
            bb7Var.s0(new mx7(this, b), null);
            bb7Var.q0(true);
            this.c.T(bb7Var);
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
        z67 z67Var;
        boolean z;
        boolean z2;
        z11 z11Var;
        Uri uri;
        e6b e6bVar;
        p77 c;
        MediaInfo mediaInfo;
        lr9 lr9Var = this.n;
        if (lr9Var != null) {
            int s = lr9Var.s();
            MediaInfo d2 = lr9Var.d();
            if (lr9Var.k() && (c = lr9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!lr9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                qxf qxfVar = this.j;
                if (qxfVar != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    lr9 lr9Var2 = this.n;
                    bb7 bb7Var = this.p;
                    if (castDevice != null && lr9Var2 != null && bb7Var != null && (d = lr9Var2.d()) != null && (z67Var = d.d) != null) {
                        ArrayList arrayList = z67Var.a;
                        td7 e = lr9Var2.e();
                        if (e != null) {
                            int i = e.J;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = lr9Var2.f() == 2;
                                int i2 = d.b;
                                z67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = z67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                z11 z11Var2 = new z11(z4, i2, string, str, ((oa7) bb7Var.b).c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                z11Var = qxfVar.k;
                                if (z11Var != null || z5 != z11Var.a || i2 != z11Var.b || !vg1.d(string, (String) z11Var.f) || !vg1.d(str, (String) z11Var.g) || z6 != z11Var.c || z7 != z11Var.d) {
                                    qxfVar.k = z11Var2;
                                    qxfVar.b();
                                }
                                e6b e6bVar2 = new e6b((arrayList != null || arrayList.isEmpty()) ? null : (lld) arrayList.get(0));
                                uri = (Uri) e6bVar2.b;
                                e6bVar = qxfVar.l;
                                if (e6bVar != null || !vg1.d(uri, (Uri) e6bVar.b)) {
                                    rq2 rq2Var = qxfVar.i;
                                    rq2Var.f = new s8b(qxfVar, e6bVar2, z3, (byte) 23);
                                    rq2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.R.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.K.size() + (-1);
                                    z2 = z8;
                                    if (lr9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    z67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = z67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    z11 z11Var22 = new z11(z4, i22, string2, str2, ((oa7) bb7Var.b).c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    z11Var = qxfVar.k;
                                    if (z11Var != null) {
                                    }
                                    qxfVar.k = z11Var22;
                                    qxfVar.b();
                                    e6b e6bVar22 = new e6b((arrayList != null || arrayList.isEmpty()) ? null : (lld) arrayList.get(0));
                                    uri = (Uri) e6bVar22.b;
                                    e6bVar = qxfVar.l;
                                    if (e6bVar != null) {
                                    }
                                    rq2 rq2Var2 = qxfVar.i;
                                    rq2Var2.f = new s8b(qxfVar, e6bVar22, z3, (byte) 23);
                                    rq2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (lr9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        z67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = z67Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        z11 z11Var222 = new z11(z4, i222, string22, str22, ((oa7) bb7Var.b).c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        z11Var = qxfVar.k;
                        if (z11Var != null) {
                        }
                        qxfVar.k = z11Var222;
                        qxfVar.b();
                        e6b e6bVar222 = new e6b((arrayList != null || arrayList.isEmpty()) ? null : (lld) arrayList.get(0));
                        uri = (Uri) e6bVar222.b;
                        e6bVar = qxfVar.l;
                        if (e6bVar != null) {
                        }
                        rq2 rq2Var22 = qxfVar.i;
                        rq2Var22.f = new s8b(qxfVar, e6bVar222, z3, (byte) 23);
                        rq2Var22.J(uri);
                    }
                }
                if (lr9Var.k()) {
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
                lr9 lr9Var = this.n;
                if (lr9Var != null && lr9Var.h()) {
                    td7 e = lr9Var.e();
                    zkf.h(e);
                    if ((e.n & 128) != 0 || e.J != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) e.R.get(e.c);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            lr9 lr9Var2 = this.n;
            if (lr9Var2 != null && lr9Var2.h()) {
                td7 e2 = lr9Var2.e();
                zkf.h(e2);
                if ((e2.n & 64) != 0 || e2.J != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) e2.R.get(e2.c);
                if (num2 != null && num2.intValue() < e2.K.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(z67 z67Var) {
        og1 og1Var = this.b.f;
        if (og1Var != null) {
            og1Var.b();
        }
        ArrayList arrayList = z67Var.a;
        lld lldVar = (arrayList == null || arrayList.isEmpty()) ? null : (lld) z67Var.a.get(0);
        if (lldVar == null) {
            return null;
        }
        return lldVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        bb7 bb7Var = this.p;
        if (bb7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        bb7 bb7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (bb7Var2 != null && (metadata = ((a) ((aj4) bb7Var2.c).b).a.getMetadata()) != null) {
            ru ruVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        ei3 ei3Var = mediaMetadataCompat == null ? new ei3((byte) 23) : new ei3(mediaMetadataCompat);
        ei3Var.Q0(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        bb7Var.u0(new MediaMetadataCompat((Bundle) ei3Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, u28 u28Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        p48 p48Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && p48Var != null) {
                        long j = p48Var.c;
                        sr6 sr6Var = j9g.a;
                        int i = p48Var.V;
                        if (j == 10000) {
                            i = p48Var.W;
                        } else if (j == 30000) {
                            i = p48Var.X;
                        }
                        int i2 = p48Var.H;
                        if (j == 10000) {
                            i2 = p48Var.I;
                        } else if (j == 30000) {
                            i2 = p48Var.J;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                wo6.j("You must specify an icon resource id to build a CustomAction");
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
                            wo6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (u28Var != null) {
                    String str2 = u28Var.c;
                    int i3 = u28Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                wo6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            wo6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        wo6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && p48Var != null) {
                        String string2 = context.getResources().getString(p48Var.Y);
                        int i4 = p48Var.K;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                wo6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            wo6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (u28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && p48Var != null) {
                        String string3 = context.getResources().getString(p48Var.Y);
                        int i5 = p48Var.K;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                wo6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            wo6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (u28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && p48Var != null) {
                        long j2 = p48Var.c;
                        sr6 sr6Var2 = j9g.a;
                        int i6 = p48Var.S;
                        if (j2 == 10000) {
                            i6 = p48Var.T;
                        } else if (j2 == 30000) {
                            i6 = p48Var.U;
                        }
                        int i7 = p48Var.w;
                        if (j2 == 10000) {
                            i7 = p48Var.x;
                        } else if (j2 == 30000) {
                            i7 = p48Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                wo6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            wo6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (u28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (u28Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            rq9 rq9Var = this.k;
            f5e f5eVar = this.l;
            if (f5eVar != null) {
                rq9Var.removeCallbacks(f5eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    rq9Var.postDelayed(f5eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        qxf qxfVar = this.j;
        if (qxfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            rq2 rq2Var = qxfVar.i;
            rq2Var.K();
            rq2Var.f = null;
            NotificationManager notificationManager = qxfVar.b;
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
        bb7 bb7Var;
        z67 z67Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        bb7 bb7Var2 = this.p;
        if (bb7Var2 != null) {
            oa7 oa7Var = (oa7) bb7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            lr9 lr9Var = this.n;
            p48 p48Var = this.e;
            if (lr9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(1.0f, i, (lr9Var.s() == 0 || lr9Var.j()) ? 0L : lr9Var.a());
                if (i == 0) {
                    b = fVar.b();
                } else {
                    vle vleVar = p48Var != null ? p48Var.Z : null;
                    lr9 lr9Var2 = this.n;
                    long j = (lr9Var2 == null || lr9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (vleVar != null) {
                        ArrayList a = j9g.a(vleVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                u28 u28Var = (u28) obj;
                                int i4 = size;
                                String str = u28Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, u28Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (p48Var != null) {
                        ArrayList arrayList2 = p48Var.a;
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
            bb7Var2.v0(b);
            if (p48Var != null && p48Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (p48Var != null && p48Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                oa7Var.a.setExtras(bundle);
            }
            if (i == 0) {
                bb7Var2.u0(new MediaMetadataCompat(new Bundle()));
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
                    oa7Var.a.setSessionActivity(activity);
                }
            }
            lr9 lr9Var3 = this.n;
            if (lr9Var3 == null || (bb7Var = this.p) == null || mediaInfo == null || (z67Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = z67Var.b;
            long j2 = lr9Var3.j() ? 0L : mediaInfo.e;
            z67.d(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            z67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            bb7 bb7Var3 = this.p;
            if (bb7Var3 == null || (metadata = ((a) ((aj4) bb7Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ru ruVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            ei3 ei3Var = mediaMetadataCompat == null ? new ei3((byte) 23) : new ei3(mediaMetadataCompat);
            ei3Var.R0(j2);
            if (string != null) {
                ei3Var.S0("android.media.metadata.TITLE", string);
                ei3Var.S0("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                ei3Var.S0("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            bb7Var.u0(new MediaMetadataCompat((Bundle) ei3Var.a));
            Uri d = d(z67Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(z67Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}

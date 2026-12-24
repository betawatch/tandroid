// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z57 extends n47 {
    public static final int B;
    public mq8 A;
    public final b57 g;
    public final pt h;
    public final pt i;
    public final i57 j;
    public final vx9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final a57 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public lv5 x;
    public lv5 y;
    public mka z;

    static {
        B = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z57(i57 i57Var, Uri uri, Handler handler, Bundle bundle, gk9 gk9Var, gk9 gk9Var2, mka mkaVar, mq8 mq8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        a57 a57Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = i57Var;
        boolean z2 = true;
        this.s = true;
        this.x = gk9Var;
        this.y = gk9Var2;
        this.z = mkaVar;
        this.A = mq8Var;
        this.w = new Bundle(bundle2);
        this.h = new pt(0);
        this.i = new pt(0);
        Context context = i57Var.f;
        this.k = vx9.b0(context);
        this.l = new j80(this);
        b57 b57Var = new b57(i57Var);
        this.g = b57Var;
        this.t = 300000;
        this.m = new d1(i57Var.l.getLooper(), b57Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = spc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!gk9Var2.isEmpty()) {
                        o0();
                    }
                    PackageManager packageManager = context.getPackageManager();
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() != 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else {
                        if (queryBroadcastReceivers.size() > 1) {
                            rtd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
                        }
                        componentName = null;
                    }
                    this.r = componentName;
                    if (componentName != null || i < 31) {
                        i0 = i0(context, "androidx.media3.session.MediaLibraryService");
                        i0 = i0 == null ? i0(context, "androidx.media3.session.MediaSessionService") : i0;
                        if (i0 != null || i0.equals(componentName)) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                        i0 = componentName;
                    }
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
                    if (i0 != null) {
                        uk ukVar = new uk(this, (byte) 9);
                        this.q = ukVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = spc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(ukVar, intentFilter);
                        } else {
                            context.registerReceiver(ukVar, intentFilter, 4);
                        }
                        intent2.setPackage(context.getPackageName());
                        foregroundService = PendingIntent.getBroadcast(context, 0, intent2, B);
                        i0 = new ComponentName(context, context.getClass());
                    } else {
                        intent2.setComponent(i0);
                        int i2 = B;
                        foregroundService = z2 ? i >= 26 ? PendingIntent.getForegroundService(context, 0, intent2, i2) : PendingIntent.getService(context, 0, intent2, i2) : PendingIntent.getBroadcast(context, 0, intent2, i2);
                        this.q = null;
                    }
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", i57Var.i});
                    if (i >= 31) {
                        pendingIntent = foregroundService;
                        componentName2 = i0;
                        bundle3 = bundle;
                        str = join;
                    } else {
                        componentName2 = null;
                        pendingIntent = null;
                        str = join;
                        bundle3 = bundle;
                    }
                    a57Var = new a57(context, str, componentName2, pendingIntent, bundle3);
                    this.p = a57Var;
                    if (i >= 31 && componentName != null) {
                        fz.B(a57Var, componentName);
                    }
                    a57Var.R(this, handler);
                    this.o = z ? new vk(context, new j57(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!gk9Var2.isEmpty()) {
        }
        PackageManager packageManager2 = context.getPackageManager();
        Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent3.setPackage(context.getPackageName());
        queryBroadcastReceivers = packageManager2.queryBroadcastReceivers(intent3, 0);
        if (queryBroadcastReceivers.size() != 1) {
        }
        this.r = componentName;
        if (componentName != null) {
        }
        i0 = i0(context, "androidx.media3.session.MediaLibraryService");
        if (i0 == null) {
        }
        if (i0 != null) {
        }
        z2 = false;
        Intent intent22 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (i0 != null) {
        }
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", i57Var.i});
        if (i >= 31) {
        }
        a57Var = new a57(context, str, componentName2, pendingIntent, bundle3);
        this.p = a57Var;
        if (i >= 31) {
            fz.B(a57Var, componentName);
        }
        a57Var.R(this, handler);
        this.o = z ? new vk(context, new j57(this, (byte) 0)) : null;
    }

    public static p07 e0(String str, Uri uri, String str2, Bundle bundle) {
        c07 c07Var = new c07();
        if (str == null) {
            str = "";
        }
        c07Var.a = str;
        ue3 ue3Var = new ue3((byte) 18, false);
        ue3Var.b = uri;
        ue3Var.c = str2;
        ue3Var.d = bundle;
        c07Var.i = new l07(ue3Var);
        return c07Var.a();
    }

    public static ComponentName i0(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // n47
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // n47
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // n47
    public final void E(xz6 xz6Var) {
        if (xz6Var == null) {
            return;
        }
        g0(20, new r57(this, xz6Var, (byte) 1), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void F() {
        g0(11, new m57(this, (byte) 4), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void G(long j) {
        g0(5, new l57(this, j, (byte) 1), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new y57() { // from class: v57
            @Override // y57
            public final void a(g47 g47Var) {
                i57 i57Var = z57.this.j;
                i57Var.t();
                i57Var.t.e(f);
            }
        }, ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void K(vd9 vd9Var) {
        L(vd9Var);
    }

    @Override // n47
    public final void L(vd9 vd9Var) {
        td9 c = r96.c(vd9Var);
        if (c != null) {
            h0(null, 40010, new m57(this, c), ((q47) this.p.b).c());
            return;
        }
        rtd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + vd9Var);
    }

    @Override // n47
    public final void M(int i) {
        g0(15, new o57(this, i, (byte) 0), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void P(int i) {
        g0(14, new o57(this, i, (byte) 1), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void S() {
        i57 i57Var = this.j;
        i57Var.t();
        boolean m0 = i57Var.t.m0(9);
        a57 a57Var = this.p;
        if (m0) {
            g0(9, new m57(this, (byte) 10), ((q47) a57Var.b).c(), true);
        } else {
            g0(8, new m57(this, (byte) 11), ((q47) a57Var.b).c(), true);
        }
    }

    @Override // n47
    public final void V() {
        i57 i57Var = this.j;
        i57Var.t();
        boolean m0 = i57Var.t.m0(7);
        a57 a57Var = this.p;
        if (m0) {
            g0(7, new m57(this, (byte) 2), ((q47) a57Var.b).c(), true);
        } else {
            g0(6, new m57(this, (byte) 3), ((q47) a57Var.b).c(), true);
        }
    }

    @Override // n47
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new l57(this, j, (byte) 0), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void b0() {
        g0(3, new m57(this, (byte) 8), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void c(xz6 xz6Var) {
        if (xz6Var != null) {
            g0(20, new n57(this, xz6Var, -1), ((q47) this.p.b).c(), false);
        }
    }

    @Override // n47
    public final void d(xz6 xz6Var, int i) {
        if (xz6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new n57(this, xz6Var, i), ((q47) this.p.b).c(), false);
            }
        }
    }

    @Override // n47
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final lka lkaVar = new lka(str, Bundle.EMPTY);
            h0(lkaVar, 0, new y57(lkaVar, bundle, resultReceiver) { // from class: p57
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // y57
                public final void a(g47 g47Var) {
                    i57 i57Var = z57.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    zu5 m = i57Var.m(g47Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new xo6(m, resultReceiver2, (byte) 19), pr3.a);
                    }
                }
            }, ((q47) this.p.b).c());
            return;
        }
        qla qlaVar = this.j.j;
        qlaVar.getClass();
        Bundle bundle2 = new Bundle();
        rla rlaVar = qlaVar.a;
        bundle2.putInt(qla.b, 0);
        String str2 = qla.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(rla.f, rlaVar.a);
        bundle3.putInt(rla.g, 0);
        bundle3.putInt(rla.h, 1011001300);
        bundle3.putString(rla.i, rlaVar.b);
        bundle3.putString(rla.j, "");
        bundle3.putBinder(rla.l, rlaVar.c);
        bundle3.putParcelable(rla.k, null);
        bundle3.putBundle(rla.m, rlaVar.d);
        bundle3.putInt(rla.n, 10);
        MediaSession.Token token = rlaVar.e;
        if (token != null) {
            bundle3.putParcelable(rla.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fq8 f0(br8 br8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        a94 U = br8Var.U();
        boolean z = br8Var.m0(16) && !br8Var.P0();
        boolean z2 = U != null || spc.d0(br8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = r96.a;
            if (br8Var.U() != null) {
                i = 7;
            } else {
                int h = br8Var.h();
                if (h == 1) {
                    i = 0;
                } else if (h == 2) {
                    if (!z2) {
                        i = 6;
                    }
                    i = 2;
                } else if (h == 3) {
                    if (!z2) {
                        i = 3;
                    }
                    i = 2;
                } else {
                    if (h != 4) {
                        vi6.i(nu9.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        mq8 a = e8f.a(this.A, br8Var.q());
        long j4 = 128;
        int i7 = 0;
        while (i7 < a.a.a.size()) {
            int a2 = a.a.a(i7);
            Object obj2 = obj;
            if (a2 == 1) {
                j3 = z2 ? 516L : 514L;
            } else if (a2 == 2) {
                j3 = 16384;
            } else if (a2 == 3) {
                j3 = 1;
            } else if (a2 != 31) {
                switch (a2) {
                    case 5:
                        j3 = 256;
                        break;
                    case 6:
                    case 7:
                        j3 = 16;
                        break;
                    case 8:
                    case 9:
                        j3 = 32;
                        break;
                    case 10:
                        j3 = 4096;
                        break;
                    case 11:
                        j3 = 8;
                        break;
                    case 12:
                        j3 = 64;
                        break;
                    case 13:
                        j3 = 4194304;
                        break;
                    case 14:
                        j3 = 2621440;
                        break;
                    case 15:
                        j3 = 262144;
                        break;
                    default:
                        j3 = 0;
                        break;
                }
            } else {
                j3 = 240640;
            }
            j4 |= j3;
            i7++;
            obj = obj2;
        }
        fq8 fq8Var = obj;
        if (!this.y.isEmpty() && lp2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && lp2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (br8Var.m0(17)) {
            int l0 = br8Var.l0();
            int i8 = r96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = br8Var.f().a;
        float f2 = (br8Var.i() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        p07 S0 = br8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = br8Var.k();
            j6 = br8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            lp2 lp2Var = (lp2) this.x.get(i9);
            lka lkaVar = lp2Var.a;
            Bundle bundle2 = lp2Var.d;
            if (lkaVar != null) {
                Bundle bundle3 = lkaVar.c;
                String str3 = lkaVar.b;
                if (lp2Var.f && lkaVar.a == 0) {
                    mka mkaVar = this.z;
                    if ((lkaVar != null && mkaVar.a.contains(lkaVar)) || (((i5 = lp2Var.b) != -1 && a.a(i5)) || lp2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            vi6.i("You must specify an action to build a CustomAction");
                            return fq8Var;
                        }
                        vi6.i("You must specify a name to build a CustomAction");
                        return fq8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = r96.a;
            int i11 = U.a;
            if (i11 == -110) {
                i4 = 8;
            } else if (i11 == -109) {
                i4 = 11;
            } else if (i11 == -6) {
                i4 = 2;
            } else if (i11 == -2) {
                i4 = 1;
            } else if (i11 != 1) {
                switch (i11) {
                    case -107:
                        i4 = 9;
                        break;
                    case -106:
                        i4 = 7;
                        break;
                    case -105:
                        i4 = 6;
                        break;
                    case -104:
                        i4 = 5;
                        break;
                    case -103:
                        i4 = 4;
                        break;
                    case -102:
                        i4 = 3;
                        break;
                    default:
                        i4 = 0;
                        break;
                }
            } else {
                i4 = 10;
            }
            i3 = i4;
            str = U.getMessage();
        } else {
            str = fq8Var;
            i3 = 0;
        }
        return new fq8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // n47
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, Bundle bundle) {
        boolean z;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        lka lkaVar = new lka(str, bundle);
        boolean i = lp2.i(str);
        a57 a57Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(lkaVar, 0, new m57(this, lkaVar, bundle), ((q47) a57Var.b).c());
            return;
        }
        try {
            lp2 c = lp2.c(lkaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                rtd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            lka lkaVar2 = c.a;
            if (lkaVar2 != null) {
                uaf.p(lkaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new m57(this, (td9) obj), ((q47) a57Var.b).c());
                return;
            }
            i57 i57Var = this.j;
            i57Var.t();
            br8 br8Var = i57Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!br8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new m57(this, (byte) 6), ((q47) a57Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new r57(this, c, objArr == true ? 1 : 0), ((q47) a57Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((p07) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            rtd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(lkaVar.b), e);
        }
    }

    public final void g0(int i, y57 y57Var, a67 a67Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (a67Var != null) {
            m0(new an3(this, a67Var, i, y57Var, z));
            return;
        }
        rtd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // n47
    public final void h() {
        g0(12, new m57(this, (byte) 5), ((q47) this.p.b).c(), true);
    }

    public final void h0(final lka lkaVar, final int i, final y57 y57Var, final a67 a67Var) {
        if (a67Var != null) {
            m0(new Runnable() { // from class: q57
                @Override // java.lang.Runnable
                public final void run() {
                    final z57 z57Var = z57.this;
                    final lka lkaVar2 = lkaVar;
                    final char c = i;
                    final y57 y57Var2 = y57Var;
                    z57Var.j0(a67Var, new y57() { // from class: t57
                        @Override // y57
                        public final void a(g47 g47Var) {
                            y57 y57Var3 = y57Var2;
                            b57 b57Var = z57.this.g;
                            lka lkaVar3 = lkaVar2;
                            if (lkaVar3 != null) {
                                if (!b57Var.d0(g47Var, lkaVar3)) {
                                    return;
                                }
                            } else if (!b57Var.c0(g47Var, c)) {
                                return;
                            }
                            try {
                                y57Var3.a(g47Var);
                            } catch (RemoteException e) {
                                rtd.g("MediaSessionLegacyStub", "Exception in " + g47Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = lkaVar;
        if (lkaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        rtd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // n47
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        a67 c = ((q47) this.p.b).c();
        c.getClass();
        g47 g47Var = new g47(c, 0, 0, false, null, Bundle.EMPTY);
        i57 i57Var = this.j;
        z57 z57Var = i57Var.h;
        Context context = i57Var.f;
        f57 f57Var = i57Var.d;
        KeyEvent a = lwe.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            i57Var.t();
            i57Var.e.getClass();
            if (a.getAction() != 0) {
                int keyCode = a.getKeyCode();
                if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                    switch (keyCode) {
                    }
                    return true;
                }
                return true;
            }
            int keyCode2 = a.getKeyCode();
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
            vn6 vn6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                vn6 vn6Var2 = f57Var.a;
                if (vn6Var2 != null) {
                    f57Var.removeCallbacks(vn6Var2);
                    vn6 vn6Var3 = f57Var.a;
                    f57Var.a = null;
                    vn6Var = vn6Var3;
                }
                if (vn6Var != null) {
                    spc.X(f57Var, vn6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                vn6 vn6Var4 = f57Var.a;
                if (vn6Var4 != null) {
                    f57Var.removeCallbacks(vn6Var4);
                    vn6 vn6Var5 = f57Var.a;
                    f57Var.a = null;
                    vn6Var = vn6Var5;
                }
                if (vn6Var != null) {
                    spc.X(f57Var, vn6Var);
                }
            } else {
                vn6 vn6Var6 = f57Var.a;
                if (vn6Var6 == null) {
                    vn6 vn6Var7 = new vn6(f57Var, g47Var, a, (byte) 15);
                    f57Var.a = vn6Var7;
                    f57Var.postDelayed(vn6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (vn6Var6 != null) {
                    f57Var.removeCallbacks(vn6Var6);
                    f57Var.a = null;
                }
                z = true;
                if (!i57Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || i57Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    z57Var.S();
                    return true;
                }
            }
            z = false;
            if (!i57Var.x) {
            }
        }
        return false;
    }

    public final void j0(a67 a67Var, y57 y57Var) {
        if (this.j.i()) {
            return;
        }
        if (!((q47) this.p.b).a.isActive()) {
            rtd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + a67Var.a.b);
            return;
        }
        g47 N = this.g.N(a67Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                y57Var.a(N);
                return;
            } catch (RemoteException e) {
                rtd.g("MediaSessionLegacyStub", "Exception in " + N, e);
                return;
            }
        }
        if (this.h.containsKey(a67Var)) {
            List list = (List) this.i.get(a67Var);
            list.getClass();
            list.add(y57Var);
            return;
        }
        x57 x57Var = new x57(a67Var);
        g47 g47Var = new g47(a67Var, 0, 0, this.k.c0(a67Var), x57Var, Bundle.EMPTY);
        cf6 l = this.j.l(g47Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(y57Var);
        this.i.put(a67Var, arrayList);
        l.b(new dx4((Object) l, (Object) new ue3(this, a67Var, x57Var, g47Var), (byte) 0), new wg2(this, (byte) 4));
    }

    @Override // n47
    public final void k() {
        g0(1, new m57(this, (byte) 12), ((q47) this.p.b).c(), true);
    }

    public final void k0(final p07 p07Var, final boolean z, final boolean z2) {
        g0(31, new y57() { // from class: k57
            @Override // y57
            public final void a(g47 g47Var) {
                z57 z57Var = z57.this;
                mma o = z57Var.j.o(g47Var, lv5.u(p07Var), -1, -9223372036854775807L);
                b64 b64Var = new b64();
                b64Var.d = z57Var;
                b64Var.c = g47Var;
                b64Var.a = z;
                b64Var.b = z2;
                o.b(new dx4(o, b64Var, (byte) 0), new wg2(z57Var, (byte) 4));
            }
        }, ((q47) this.p.b).c(), false);
    }

    public final boolean l0() {
        i57 i57Var = this.j;
        i57Var.t();
        return this.A.a(17) && i57Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        spc.X(this.j.l, runnable);
    }

    @Override // n47
    public final void n() {
        g0(1, new m57(this, (byte) 6), ((q47) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        i57 i57Var = this.j;
        a57 a57Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((q47) a57Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", i57Var.b);
                intent.setComponent(componentName);
                ((q47) a57Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(i57Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            i57Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        q47 q47Var = (q47) a57Var.b;
        MediaSession mediaSession = q47Var.a;
        q47Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                rtd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        q47Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        lv5 lv5Var = this.y;
        mka mkaVar = this.z;
        mq8 mq8Var = this.A;
        String str = lp2.h;
        iv5 iv5Var = new iv5(4);
        for (int i2 = 0; i2 < lv5Var.size(); i2++) {
            lp2 lp2Var = (lp2) lv5Var.get(i2);
            lka lkaVar = lp2Var.a;
            if ((lkaVar == null || !mkaVar.a.contains(lkaVar)) && ((i = lp2Var.b) == -1 || !mq8Var.a(i))) {
                if (lp2Var.f) {
                    lp2Var = new lp2(lp2Var.a, lp2Var.b, lp2Var.c, new Bundle(lp2Var.d), false, lp2Var.e, lp2Var.g);
                }
                iv5Var.c(lp2Var);
            } else {
                iv5Var.c(lp2Var);
            }
        }
        this.x = lp2.f(iv5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((vkVar = this.o) != null && vkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !lp2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !lp2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || lp2.b(2, this.x)) ? false : true);
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        }
    }

    public final void p0() {
        Bundle bundle = this.w;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        o0();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((q47) this.p.b).a.setExtras(bundle);
    }

    @Override // n47
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(br8 br8Var) {
        m0(new u57(this, br8Var, (byte) 1));
    }

    @Override // n47
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // n47
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // n47
    public final void w() {
        g0(2, new m57(this, (byte) 7), ((q47) this.p.b).c(), true);
    }

    @Override // n47
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}

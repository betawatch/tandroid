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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x47 extends k37 {
    public static final int B;
    public wo8 A;
    public final y37 g;
    public final pt h;
    public final pt i;
    public final g47 j;
    public final bw9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final x37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public bv5 x;
    public bv5 y;
    public qia z;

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
    public x47(g47 g47Var, Uri uri, Handler handler, Bundle bundle, li9 li9Var, li9 li9Var2, qia qiaVar, wo8 wo8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        x37 x37Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = g47Var;
        boolean z2 = true;
        this.s = true;
        this.x = li9Var;
        this.y = li9Var2;
        this.z = qiaVar;
        this.A = wo8Var;
        this.w = new Bundle(bundle2);
        this.h = new pt(0);
        this.i = new pt(0);
        Context context = g47Var.f;
        this.k = bw9.C(context);
        this.l = new j80(this);
        y37 y37Var = new y37(g47Var);
        this.g = y37Var;
        this.t = 300000;
        this.m = new d1(g47Var.l.getLooper(), y37Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = smc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!li9Var2.isEmpty()) {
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
                            nqd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = smc.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", g47Var.i});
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
                    x37Var = new x37(context, str, componentName2, pendingIntent, bundle3);
                    this.p = x37Var;
                    if (i >= 31 && componentName != null) {
                        fz.B(x37Var, componentName);
                    }
                    x37Var.P(this, handler);
                    this.o = z ? new vk(context, new h47(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!li9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", g47Var.i});
        if (i >= 31) {
        }
        x37Var = new x37(context, str, componentName2, pendingIntent, bundle3);
        this.p = x37Var;
        if (i >= 31) {
            fz.B(x37Var, componentName);
        }
        x37Var.P(this, handler);
        this.o = z ? new vk(context, new h47(this, (byte) 0)) : null;
    }

    public static nz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        az6 az6Var = new az6();
        if (str == null) {
            str = "";
        }
        az6Var.a = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = uri;
        lp3Var.c = str2;
        lp3Var.d = bundle;
        az6Var.i = new jz6(lp3Var);
        return az6Var.a();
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

    @Override // k37
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // k37
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // k37
    public final void E(vy6 vy6Var) {
        if (vy6Var == null) {
            return;
        }
        g0(20, new p47(this, vy6Var, (byte) 1), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void F() {
        g0(11, new k47(this, (byte) 4), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void G(long j) {
        g0(5, new j47(this, j, (byte) 1), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new w47() { // from class: t47
            @Override // w47
            public final void a(d37 d37Var) {
                g47 g47Var = x47.this.j;
                g47Var.t();
                g47Var.t.c(f);
            }
        }, ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void K(zb9 zb9Var) {
        L(zb9Var);
    }

    @Override // k37
    public final void L(zb9 zb9Var) {
        xb9 c = f96.c(zb9Var);
        if (c != null) {
            h0(null, 40010, new k47(this, c), ((n37) this.p.b).c());
            return;
        }
        nqd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + zb9Var);
    }

    @Override // k37
    public final void M(int i) {
        g0(15, new m47(this, i, (byte) 0), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void P(int i) {
        g0(14, new m47(this, i, (byte) 1), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void S() {
        g47 g47Var = this.j;
        g47Var.t();
        boolean m0 = g47Var.t.m0(9);
        x37 x37Var = this.p;
        if (m0) {
            g0(9, new k47(this, (byte) 10), ((n37) x37Var.b).c(), true);
        } else {
            g0(8, new k47(this, (byte) 11), ((n37) x37Var.b).c(), true);
        }
    }

    @Override // k37
    public final void V() {
        g47 g47Var = this.j;
        g47Var.t();
        boolean m0 = g47Var.t.m0(7);
        x37 x37Var = this.p;
        if (m0) {
            g0(7, new k47(this, (byte) 2), ((n37) x37Var.b).c(), true);
        } else {
            g0(6, new k47(this, (byte) 3), ((n37) x37Var.b).c(), true);
        }
    }

    @Override // k37
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new j47(this, j, (byte) 0), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void b0() {
        g0(3, new k47(this, (byte) 8), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void c(vy6 vy6Var) {
        if (vy6Var != null) {
            g0(20, new l47(this, vy6Var, -1), ((n37) this.p.b).c(), false);
        }
    }

    @Override // k37
    public final void d(vy6 vy6Var, int i) {
        if (vy6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new l47(this, vy6Var, i), ((n37) this.p.b).c(), false);
            }
        }
    }

    @Override // k37
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final pia piaVar = new pia(str, Bundle.EMPTY);
            h0(piaVar, 0, new w47(piaVar, bundle, resultReceiver) { // from class: n47
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // w47
                public final void a(d37 d37Var) {
                    g47 g47Var = x47.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    pu5 m = g47Var.m(d37Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new qo6(m, resultReceiver2, (byte) 17), mr3.a);
                    }
                }
            }, ((n37) this.p.b).c());
            return;
        }
        tja tjaVar = this.j.j;
        tjaVar.getClass();
        Bundle bundle2 = new Bundle();
        uja ujaVar = tjaVar.a;
        bundle2.putInt(tja.b, 0);
        String str2 = tja.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(uja.f, ujaVar.a);
        bundle3.putInt(uja.g, 0);
        bundle3.putInt(uja.h, 1011001300);
        bundle3.putString(uja.i, ujaVar.b);
        bundle3.putString(uja.j, "");
        bundle3.putBinder(uja.l, ujaVar.c);
        bundle3.putParcelable(uja.k, null);
        bundle3.putBundle(uja.m, ujaVar.d);
        bundle3.putInt(uja.n, 10);
        MediaSession.Token token = ujaVar.e;
        if (token != null) {
            bundle3.putParcelable(uja.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final po8 f0(lp8 lp8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        d94 U = lp8Var.U();
        boolean z = lp8Var.m0(16) && !lp8Var.P0();
        boolean z2 = U != null || smc.d0(lp8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = f96.a;
            if (lp8Var.U() != null) {
                i = 7;
            } else {
                int h = lp8Var.h();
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
                        ji6.j(ss9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        wo8 a = a5f.a(this.A, lp8Var.q());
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
        po8 po8Var = obj;
        if (!this.y.isEmpty() && np2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && np2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (lp8Var.m0(17)) {
            int l0 = lp8Var.l0();
            int i8 = f96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = lp8Var.e().a;
        float f2 = (lp8Var.k() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        nz6 S0 = lp8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long n = lp8Var.n();
            j6 = lp8Var.b0();
            j2 = n;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            pia piaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (piaVar != null) {
                Bundle bundle3 = piaVar.c;
                String str3 = piaVar.b;
                if (np2Var.f && piaVar.a == 0) {
                    qia qiaVar = this.z;
                    if ((piaVar != null && qiaVar.a.contains(piaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ji6.j("You must specify an action to build a CustomAction");
                            return po8Var;
                        }
                        ji6.j("You must specify a name to build a CustomAction");
                        return po8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = f96.a;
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
            str = po8Var;
            i3 = 0;
        }
        return new po8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // k37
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
        pia piaVar = new pia(str, bundle);
        boolean i = np2.i(str);
        x37 x37Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(piaVar, 0, new k47(this, piaVar, bundle), ((n37) x37Var.b).c());
            return;
        }
        try {
            np2 c = np2.c(piaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                nqd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            pia piaVar2 = c.a;
            if (piaVar2 != null) {
                o7f.p(piaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new k47(this, (xb9) obj), ((n37) x37Var.b).c());
                return;
            }
            g47 g47Var = this.j;
            g47Var.t();
            lp8 lp8Var = g47Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!lp8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new k47(this, (byte) 6), ((n37) x37Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new p47(this, c, objArr == true ? 1 : 0), ((n37) x37Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((nz6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            nqd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(piaVar.b), e);
        }
    }

    public final void g0(int i, w47 w47Var, y47 y47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (y47Var != null) {
            m0(new zm3(this, y47Var, i, w47Var, z));
            return;
        }
        nqd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // k37
    public final void h() {
        g0(12, new k47(this, (byte) 5), ((n37) this.p.b).c(), true);
    }

    public final void h0(final pia piaVar, final int i, final w47 w47Var, final y47 y47Var) {
        if (y47Var != null) {
            m0(new Runnable() { // from class: o47
                @Override // java.lang.Runnable
                public final void run() {
                    final x47 x47Var = x47.this;
                    final pia piaVar2 = piaVar;
                    final char c = i;
                    final w47 w47Var2 = w47Var;
                    x47Var.j0(y47Var, new w47() { // from class: r47
                        @Override // w47
                        public final void a(d37 d37Var) {
                            w47 w47Var3 = w47Var2;
                            y37 y37Var = x47.this.g;
                            pia piaVar3 = piaVar2;
                            if (piaVar3 != null) {
                                if (!y37Var.b0(d37Var, piaVar3)) {
                                    return;
                                }
                            } else if (!y37Var.a0(d37Var, c)) {
                                return;
                            }
                            try {
                                w47Var3.a(d37Var);
                            } catch (RemoteException e) {
                                nqd.g("MediaSessionLegacyStub", "Exception in " + d37Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = piaVar;
        if (piaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        nqd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // k37
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        y47 c = ((n37) this.p.b).c();
        c.getClass();
        d37 d37Var = new d37(c, 0, 0, false, null, Bundle.EMPTY);
        g47 g47Var = this.j;
        x47 x47Var = g47Var.h;
        Context context = g47Var.f;
        d47 d47Var = g47Var.d;
        KeyEvent a = hte.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            g47Var.t();
            g47Var.e.getClass();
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
            wn6 wn6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                wn6 wn6Var2 = d47Var.a;
                if (wn6Var2 != null) {
                    d47Var.removeCallbacks(wn6Var2);
                    wn6 wn6Var3 = d47Var.a;
                    d47Var.a = null;
                    wn6Var = wn6Var3;
                }
                if (wn6Var != null) {
                    smc.X(d47Var, wn6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                wn6 wn6Var4 = d47Var.a;
                if (wn6Var4 != null) {
                    d47Var.removeCallbacks(wn6Var4);
                    wn6 wn6Var5 = d47Var.a;
                    d47Var.a = null;
                    wn6Var = wn6Var5;
                }
                if (wn6Var != null) {
                    smc.X(d47Var, wn6Var);
                }
            } else {
                wn6 wn6Var6 = d47Var.a;
                if (wn6Var6 == null) {
                    wn6 wn6Var7 = new wn6((Object) d47Var, (Object) d37Var, (Object) a, (byte) 12);
                    d47Var.a = wn6Var7;
                    d47Var.postDelayed(wn6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (wn6Var6 != null) {
                    d47Var.removeCallbacks(wn6Var6);
                    d47Var.a = null;
                }
                z = true;
                if (!g47Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || g47Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    x47Var.S();
                    return true;
                }
            }
            z = false;
            if (!g47Var.x) {
            }
        }
        return false;
    }

    public final void j0(y47 y47Var, w47 w47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((n37) this.p.b).a.isActive()) {
            nqd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + y47Var.a.b);
            return;
        }
        d37 M = this.g.M(y47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                w47Var.a(M);
                return;
            } catch (RemoteException e) {
                nqd.g("MediaSessionLegacyStub", "Exception in " + M, e);
                return;
            }
        }
        if (this.h.containsKey(y47Var)) {
            List list = (List) this.i.get(y47Var);
            list.getClass();
            list.add(w47Var);
            return;
        }
        v47 v47Var = new v47(y47Var);
        d37 d37Var = new d37(y47Var, 0, 0, this.k.F(y47Var), v47Var, Bundle.EMPTY);
        qe6 l = this.j.l(d37Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(w47Var);
        this.i.put(y47Var, arrayList);
        l.b(new yw4((Object) l, (Object) new lp3(this, y47Var, v47Var, d37Var), (byte) 0), new wg2(this, (byte) 4));
    }

    @Override // k37
    public final void k() {
        g0(1, new k47(this, (byte) 12), ((n37) this.p.b).c(), true);
    }

    public final void k0(final nz6 nz6Var, final boolean z, final boolean z2) {
        g0(31, new w47() { // from class: i47
            @Override // w47
            public final void a(d37 d37Var) {
                x47 x47Var = x47.this;
                pka o = x47Var.j.o(d37Var, bv5.u(nz6Var), -1, -9223372036854775807L);
                d64 d64Var = new d64();
                d64Var.d = x47Var;
                d64Var.c = d37Var;
                d64Var.a = z;
                d64Var.b = z2;
                o.b(new yw4(o, d64Var, (byte) 0), new wg2(x47Var, (byte) 4));
            }
        }, ((n37) this.p.b).c(), false);
    }

    public final boolean l0() {
        g47 g47Var = this.j;
        g47Var.t();
        return this.A.a(17) && g47Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        smc.X(this.j.l, runnable);
    }

    @Override // k37
    public final void n() {
        g0(1, new k47(this, (byte) 6), ((n37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        g47 g47Var = this.j;
        x37 x37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((n37) x37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", g47Var.b);
                intent.setComponent(componentName);
                ((n37) x37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(g47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            g47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        n37 n37Var = (n37) x37Var.b;
        MediaSession mediaSession = n37Var.a;
        n37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                nqd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        n37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        bv5 bv5Var = this.y;
        qia qiaVar = this.z;
        wo8 wo8Var = this.A;
        String str = np2.h;
        yu5 yu5Var = new yu5(4);
        for (int i2 = 0; i2 < bv5Var.size(); i2++) {
            np2 np2Var = (np2) bv5Var.get(i2);
            pia piaVar = np2Var.a;
            if ((piaVar == null || !qiaVar.a.contains(piaVar)) && ((i = np2Var.b) == -1 || !wo8Var.a(i))) {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                yu5Var.c(np2Var);
            } else {
                yu5Var.c(np2Var);
            }
        }
        this.x = np2.f(yu5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((vkVar = this.o) != null && vkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !np2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !np2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || np2.b(2, this.x)) ? false : true);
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
        ((n37) this.p.b).a.setExtras(bundle);
    }

    @Override // k37
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(lp8 lp8Var) {
        m0(new s47(this, lp8Var, (byte) 1));
    }

    @Override // k37
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // k37
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // k37
    public final void w() {
        g0(2, new k47(this, (byte) 7), ((n37) this.p.b).c(), true);
    }

    @Override // k37
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}

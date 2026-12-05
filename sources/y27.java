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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y27 extends l17 {
    public static final int B;
    public mm8 A;
    public final z17 g;
    public final ct h;
    public final ct i;
    public final g27 j;
    public final qt9 k;
    public final y70 l;
    public final d1 m;
    public final boolean n;
    public final jk o;
    public final y17 p;
    public final ik q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public y70 u;
    public byte v;
    public final Bundle w;
    public rs5 x;
    public rs5 y;
    public cga z;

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
    public y27(g27 g27Var, Uri uri, Handler handler, Bundle bundle, yf9 yf9Var, yf9 yf9Var2, cga cgaVar, mm8 mm8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        y17 y17Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = g27Var;
        boolean z2 = true;
        this.s = true;
        this.x = yf9Var;
        this.y = yf9Var2;
        this.z = cgaVar;
        this.A = mm8Var;
        this.w = new Bundle(bundle2);
        this.h = new ct(0);
        this.i = new ct(0);
        Context context = g27Var.f;
        this.k = qt9.A(context);
        this.l = new y70(this);
        z17 z17Var = new z17(g27Var);
        this.g = z17Var;
        this.t = 300000;
        this.m = new d1(g27Var.l.getLooper(), z17Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = wjc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!yf9Var2.isEmpty()) {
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
                            qnd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        ik ikVar = new ik(this, (byte) 9);
                        this.q = ikVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = wjc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(ikVar, intentFilter);
                        } else {
                            context.registerReceiver(ikVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", g27Var.i});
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
                    y17Var = new y17(context, str, componentName2, pendingIntent, bundle3);
                    this.p = y17Var;
                    if (i >= 31 && componentName != null) {
                        vy.B(y17Var, componentName);
                    }
                    y17Var.R(this, handler);
                    this.o = z ? new jk(context, new h27(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!yf9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", g27Var.i});
        if (i >= 31) {
        }
        y17Var = new y17(context, str, componentName2, pendingIntent, bundle3);
        this.p = y17Var;
        if (i >= 31) {
            vy.B(y17Var, componentName);
        }
        y17Var.R(this, handler);
        this.o = z ? new jk(context, new h27(this, (byte) 0)) : null;
    }

    public static nx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        ax6 ax6Var = new ax6();
        if (str == null) {
            str = "";
        }
        ax6Var.a = str;
        oo3 oo3Var = new oo3((byte) 17, false);
        oo3Var.b = uri;
        oo3Var.c = str2;
        oo3Var.d = bundle;
        ax6Var.i = new jx6(oo3Var);
        return ax6Var.a();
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

    @Override // l17
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // l17
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // l17
    public final void E(vw6 vw6Var) {
        if (vw6Var == null) {
            return;
        }
        g0(20, new p27(this, vw6Var, (byte) 1), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void F() {
        g0(11, new k27(this, (byte) 4), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void G(long j) {
        g0(5, new j27(this, j, (byte) 1), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new x27() { // from class: t27
            @Override // x27
            public final void a(f17 f17Var) {
                g27 g27Var = y27.this.j;
                g27Var.t();
                g27Var.t.e(f);
            }
        }, ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void K(n99 n99Var) {
        L(n99Var);
    }

    @Override // l17
    public final void L(n99 n99Var) {
        l99 c = u66.c(n99Var);
        if (c != null) {
            h0(null, 40010, new k27(this, c), ((o17) this.p.b).c());
            return;
        }
        qnd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + n99Var);
    }

    @Override // l17
    public final void M(int i) {
        g0(15, new m27(this, i, (byte) 0), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void P(int i) {
        g0(14, new m27(this, i, (byte) 1), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void S() {
        g27 g27Var = this.j;
        g27Var.t();
        boolean m0 = g27Var.t.m0(9);
        y17 y17Var = this.p;
        if (m0) {
            g0(9, new k27(this, (byte) 10), ((o17) y17Var.b).c(), true);
        } else {
            g0(8, new k27(this, (byte) 11), ((o17) y17Var.b).c(), true);
        }
    }

    @Override // l17
    public final void V() {
        g27 g27Var = this.j;
        g27Var.t();
        boolean m0 = g27Var.t.m0(7);
        y17 y17Var = this.p;
        if (m0) {
            g0(7, new k27(this, (byte) 2), ((o17) y17Var.b).c(), true);
        } else {
            g0(6, new k27(this, (byte) 3), ((o17) y17Var.b).c(), true);
        }
    }

    @Override // l17
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new j27(this, j, (byte) 0), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void b0() {
        g0(3, new k27(this, (byte) 8), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void c(vw6 vw6Var) {
        if (vw6Var != null) {
            g0(20, new l27(this, vw6Var, -1), ((o17) this.p.b).c(), false);
        }
    }

    @Override // l17
    public final void d(vw6 vw6Var, int i) {
        if (vw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new l27(this, vw6Var, i), ((o17) this.p.b).c(), false);
            }
        }
    }

    @Override // l17
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final bga bgaVar = new bga(str, Bundle.EMPTY);
            h0(bgaVar, 0, new x27(bgaVar, bundle, resultReceiver) { // from class: n27
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // x27
                public final void a(f17 f17Var) {
                    g27 g27Var = y27.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    fs5 m = g27Var.m(f17Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new kq6(m, resultReceiver2, (byte) 15), oq3.a);
                    }
                }
            }, ((o17) this.p.b).c());
            return;
        }
        eha ehaVar = this.j.j;
        ehaVar.getClass();
        Bundle bundle2 = new Bundle();
        fha fhaVar = ehaVar.a;
        bundle2.putInt(eha.b, 0);
        String str2 = eha.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(fha.f, fhaVar.a);
        bundle3.putInt(fha.g, 0);
        bundle3.putInt(fha.h, 1011001300);
        bundle3.putString(fha.i, fhaVar.b);
        bundle3.putString(fha.j, "");
        bundle3.putBinder(fha.l, fhaVar.c);
        bundle3.putParcelable(fha.k, null);
        bundle3.putBundle(fha.m, fhaVar.d);
        bundle3.putInt(fha.n, 10);
        MediaSession.Token token = fhaVar.e;
        if (token != null) {
            bundle3.putParcelable(fha.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fm8 f0(bn8 bn8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        f84 U = bn8Var.U();
        boolean z = bn8Var.m0(16) && !bn8Var.P0();
        boolean z2 = U != null || wjc.d0(bn8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = u66.a;
            if (bn8Var.U() != null) {
                i = 7;
            } else {
                int h = bn8Var.h();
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
                        zf6.i(io9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        mm8 a = a2f.a(this.A, bn8Var.q());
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
        fm8 fm8Var = obj;
        if (!this.y.isEmpty() && so2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && so2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (bn8Var.m0(17)) {
            int l0 = bn8Var.l0();
            int i8 = u66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = bn8Var.i().a;
        float f2 = (bn8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        nx6 S0 = bn8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = bn8Var.k();
            j6 = bn8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            so2 so2Var = (so2) this.x.get(i9);
            bga bgaVar = so2Var.a;
            Bundle bundle2 = so2Var.d;
            if (bgaVar != null) {
                Bundle bundle3 = bgaVar.c;
                String str3 = bgaVar.b;
                if (so2Var.f && bgaVar.a == 0) {
                    cga cgaVar = this.z;
                    if ((bgaVar != null && cgaVar.a.contains(bgaVar)) || (((i5 = so2Var.b) != -1 && a.a(i5)) || so2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            zf6.i("You must specify an action to build a CustomAction");
                            return fm8Var;
                        }
                        zf6.i("You must specify a name to build a CustomAction");
                        return fm8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = u66.a;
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
            str = fm8Var;
            i3 = 0;
        }
        return new fm8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // l17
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
        bga bgaVar = new bga(str, bundle);
        boolean i = so2.i(str);
        y17 y17Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(bgaVar, 0, new k27(this, bgaVar, bundle), ((o17) y17Var.b).c());
            return;
        }
        try {
            so2 c = so2.c(bgaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                qnd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            bga bgaVar2 = c.a;
            if (bgaVar2 != null) {
                q4f.p(bgaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new k27(this, (l99) obj), ((o17) y17Var.b).c());
                return;
            }
            g27 g27Var = this.j;
            g27Var.t();
            bn8 bn8Var = g27Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!bn8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new k27(this, (byte) 6), ((o17) y17Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new p27(this, c, objArr == true ? 1 : 0), ((o17) y17Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((nx6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            qnd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(bgaVar.b), e);
        }
    }

    public final void g0(int i, x27 x27Var, z27 z27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (z27Var != null) {
            m0(new dm3(this, z27Var, i, x27Var, z));
            return;
        }
        qnd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // l17
    public final void h() {
        g0(12, new k27(this, (byte) 5), ((o17) this.p.b).c(), true);
    }

    public final void h0(final bga bgaVar, final int i, final x27 x27Var, final z27 z27Var) {
        if (z27Var != null) {
            m0(new Runnable() { // from class: o27
                @Override // java.lang.Runnable
                public final void run() {
                    final y27 y27Var = y27.this;
                    final bga bgaVar2 = bgaVar;
                    final char c = i;
                    final x27 x27Var2 = x27Var;
                    y27Var.j0(z27Var, new x27() { // from class: r27
                        @Override // x27
                        public final void a(f17 f17Var) {
                            x27 x27Var3 = x27Var2;
                            z17 z17Var = y27.this.g;
                            bga bgaVar3 = bgaVar2;
                            if (bgaVar3 != null) {
                                if (!z17Var.d0(f17Var, bgaVar3)) {
                                    return;
                                }
                            } else if (!z17Var.c0(f17Var, c)) {
                                return;
                            }
                            try {
                                x27Var3.a(f17Var);
                            } catch (RemoteException e) {
                                qnd.g("MediaSessionLegacyStub", "Exception in " + f17Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = bgaVar;
        if (bgaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        qnd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // l17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        z27 c = ((o17) this.p.b).c();
        c.getClass();
        f17 f17Var = new f17(c, 0, 0, false, null, Bundle.EMPTY);
        g27 g27Var = this.j;
        y27 y27Var = g27Var.h;
        Context context = g27Var.f;
        d27 d27Var = g27Var.d;
        KeyEvent a = jqe.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            g27Var.t();
            g27Var.e.getClass();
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
            ll6 ll6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                ll6 ll6Var2 = d27Var.a;
                if (ll6Var2 != null) {
                    d27Var.removeCallbacks(ll6Var2);
                    ll6 ll6Var3 = d27Var.a;
                    d27Var.a = null;
                    ll6Var = ll6Var3;
                }
                if (ll6Var != null) {
                    wjc.X(d27Var, ll6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                ll6 ll6Var4 = d27Var.a;
                if (ll6Var4 != null) {
                    d27Var.removeCallbacks(ll6Var4);
                    ll6 ll6Var5 = d27Var.a;
                    d27Var.a = null;
                    ll6Var = ll6Var5;
                }
                if (ll6Var != null) {
                    wjc.X(d27Var, ll6Var);
                }
            } else {
                ll6 ll6Var6 = d27Var.a;
                if (ll6Var6 == null) {
                    ll6 ll6Var7 = new ll6(d27Var, f17Var, a, (byte) 11);
                    d27Var.a = ll6Var7;
                    d27Var.postDelayed(ll6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (ll6Var6 != null) {
                    d27Var.removeCallbacks(ll6Var6);
                    d27Var.a = null;
                }
                z = true;
                if (!g27Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || g27Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    y27Var.S();
                    return true;
                }
            }
            z = false;
            if (!g27Var.x) {
            }
        }
        return false;
    }

    public final void j0(z27 z27Var, x27 x27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((o17) this.p.b).a.isActive()) {
            qnd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + z27Var.a.b);
            return;
        }
        f17 O = this.g.O(z27Var);
        if (O != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, O);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, O), j);
            try {
                x27Var.a(O);
                return;
            } catch (RemoteException e) {
                qnd.g("MediaSessionLegacyStub", "Exception in " + O, e);
                return;
            }
        }
        if (this.h.containsKey(z27Var)) {
            List list = (List) this.i.get(z27Var);
            list.getClass();
            list.add(x27Var);
            return;
        }
        v27 v27Var = new v27(z27Var);
        f17 f17Var = new f17(z27Var, 0, 0, this.k.B(z27Var), v27Var, Bundle.EMPTY);
        gc6 l = this.j.l(f17Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(x27Var);
        this.i.put(z27Var, arrayList);
        l.b(new yv4((Object) l, (Object) new oo3(this, z27Var, v27Var, f17Var), (byte) 0), new fg2(this, (byte) 4));
    }

    @Override // l17
    public final void k() {
        g0(1, new k27(this, (byte) 12), ((o17) this.p.b).c(), true);
    }

    public final void k0(final nx6 nx6Var, final boolean z, final boolean z2) {
        g0(31, new x27() { // from class: i27
            @Override // x27
            public final void a(f17 f17Var) {
                y27 y27Var = y27.this;
                aia o = y27Var.j.o(f17Var, rs5.u(nx6Var), -1, -9223372036854775807L);
                g54 g54Var = new g54();
                g54Var.d = y27Var;
                g54Var.c = f17Var;
                g54Var.a = z;
                g54Var.b = z2;
                o.b(new yv4(o, g54Var, (byte) 0), new fg2(y27Var, (byte) 4));
            }
        }, ((o17) this.p.b).c(), false);
    }

    public final boolean l0() {
        g27 g27Var = this.j;
        g27Var.t();
        return this.A.a(17) && g27Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        wjc.X(this.j.l, runnable);
    }

    @Override // l17
    public final void n() {
        g0(1, new k27(this, (byte) 6), ((o17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        g27 g27Var = this.j;
        y17 y17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((o17) y17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", g27Var.b);
                intent.setComponent(componentName);
                ((o17) y17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(g27Var.f, 0, intent, B));
            }
        }
        ik ikVar = this.q;
        if (ikVar != null) {
            g27Var.f.unregisterReceiver(ikVar);
        }
        jk jkVar = this.o;
        if (jkVar != null && !jkVar.f.getAndSet(true)) {
            jkVar.c.execute(new hk(jkVar, (byte) 0));
        }
        o17 o17Var = (o17) y17Var.b;
        MediaSession mediaSession = o17Var.a;
        o17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                qnd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        o17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        jk jkVar;
        int i;
        rs5 rs5Var = this.y;
        cga cgaVar = this.z;
        mm8 mm8Var = this.A;
        String str = so2.h;
        os5 os5Var = new os5(4);
        for (int i2 = 0; i2 < rs5Var.size(); i2++) {
            so2 so2Var = (so2) rs5Var.get(i2);
            bga bgaVar = so2Var.a;
            if ((bgaVar == null || !cgaVar.a.contains(bgaVar)) && ((i = so2Var.b) == -1 || !mm8Var.a(i))) {
                if (so2Var.f) {
                    so2Var = new so2(so2Var.a, so2Var.b, so2Var.c, new Bundle(so2Var.d), false, so2Var.e, so2Var.g);
                }
                os5Var.c(so2Var);
            } else {
                os5Var.c(so2Var);
            }
        }
        this.x = so2.f(os5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((jkVar = this.o) != null && jkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !so2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !so2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || so2.b(2, this.x)) ? false : true);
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
        ((o17) this.p.b).a.setExtras(bundle);
    }

    @Override // l17
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(bn8 bn8Var) {
        m0(new s27(this, bn8Var, (byte) 1));
    }

    @Override // l17
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // l17
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // l17
    public final void w() {
        g0(2, new k27(this, (byte) 7), ((o17) this.p.b).c(), true);
    }

    @Override // l17
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yz6 extends ky6 {
    public static final int B;
    public pi8 A;
    public final qg2 g;
    public final cu h;
    public final cu i;
    public final gz6 j;
    public final mm9 k;
    public final w80 l;
    public final c1 m;
    public final boolean n;
    public final jl o;
    public final xy6 p;
    public final il q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public w80 u;
    public byte v;
    public final Bundle w;
    public xp5 x;
    public xp5 y;
    public n8a z;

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
    public yz6(gz6 gz6Var, Uri uri, Handler handler, Bundle bundle, da9 da9Var, da9 da9Var2, n8a n8aVar, pi8 pi8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        xy6 xy6Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = gz6Var;
        boolean z2 = true;
        this.s = true;
        this.x = da9Var;
        this.y = da9Var2;
        this.z = n8aVar;
        this.A = pi8Var;
        this.w = new Bundle(bundle2);
        this.h = new cu(0);
        this.i = new cu(0);
        Context context = gz6Var.f;
        this.k = mm9.G1(context);
        this.l = new w80(this);
        qg2 qg2Var = new qg2(gz6Var);
        this.g = qg2Var;
        this.t = 300000;
        this.m = new c1(gz6Var.l.getLooper(), qg2Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = ojf.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!da9Var2.isEmpty()) {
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
                            dog.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        il ilVar = new il(this, (byte) 9);
                        this.q = ilVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = ojf.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(ilVar, intentFilter);
                        } else {
                            context.registerReceiver(ilVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", gz6Var.i});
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
                    xy6Var = new xy6(context, str, componentName2, pendingIntent, bundle3);
                    this.p = xy6Var;
                    if (i >= 31 && componentName != null) {
                        qz.C(xy6Var, componentName);
                    }
                    xy6Var.R(this, handler);
                    this.o = z ? new jl(context, new hz6(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!da9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", gz6Var.i});
        if (i >= 31) {
        }
        xy6Var = new xy6(context, str, componentName2, pendingIntent, bundle3);
        this.p = xy6Var;
        if (i >= 31) {
            qz.C(xy6Var, componentName);
        }
        xy6Var.R(this, handler);
        this.o = z ? new jl(context, new hz6(this, (byte) 0)) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pu6 e0(String str, Uri uri, String str2, Bundle bundle) {
        cu6 cu6Var = new cu6();
        if (str == null) {
            str = "";
        }
        cu6Var.b = str;
        lu6 lu6Var = new lu6((byte) 0, (boolean) (0 == true ? 1 : 0));
        lu6Var.b = uri;
        lu6Var.c = str2;
        lu6Var.d = bundle;
        cu6Var.m = new mu6(lu6Var);
        return cu6Var.a();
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

    @Override // ky6
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // ky6
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // ky6
    public final void E(xt6 xt6Var) {
        if (xt6Var == null) {
            return;
        }
        g0(20, new pz6(this, xt6Var, (byte) 1), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void F() {
        g0(11, new kz6(this, (byte) 4), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void G(long j) {
        g0(5, new jz6(this, j, (byte) 1), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new xz6() { // from class: uz6
            @Override // xz6
            public final void a(ey6 ey6Var) {
                gz6 gz6Var = yz6.this.j;
                gz6Var.t();
                gz6Var.t.c(f);
            }
        }, ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void K(g49 g49Var) {
        L(g49Var);
    }

    @Override // ky6
    public final void L(g49 g49Var) {
        e49 c = w36.c(g49Var);
        if (c != null) {
            h0(null, 40010, new kz6(this, c), ((ny6) this.p.b).c());
            return;
        }
        dog.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + g49Var);
    }

    @Override // ky6
    public final void M(int i) {
        g0(15, new mz6(this, i, (byte) 0), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void P(int i) {
        g0(14, new mz6(this, i, (byte) 1), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void S() {
        gz6 gz6Var = this.j;
        gz6Var.t();
        boolean m0 = gz6Var.t.m0(9);
        xy6 xy6Var = this.p;
        if (m0) {
            g0(9, new kz6(this, (byte) 10), ((ny6) xy6Var.b).c(), true);
        } else {
            g0(8, new kz6(this, (byte) 11), ((ny6) xy6Var.b).c(), true);
        }
    }

    @Override // ky6
    public final void V() {
        gz6 gz6Var = this.j;
        gz6Var.t();
        boolean m0 = gz6Var.t.m0(7);
        xy6 xy6Var = this.p;
        if (m0) {
            g0(7, new kz6(this, (byte) 2), ((ny6) xy6Var.b).c(), true);
        } else {
            g0(6, new kz6(this, (byte) 3), ((ny6) xy6Var.b).c(), true);
        }
    }

    @Override // ky6
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new jz6(this, j, (byte) 0), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void b0() {
        g0(3, new kz6(this, (byte) 8), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void c(xt6 xt6Var) {
        if (xt6Var != null) {
            g0(20, new lz6(this, xt6Var, -1), ((ny6) this.p.b).c(), false);
        }
    }

    @Override // ky6
    public final void d(xt6 xt6Var, int i) {
        if (xt6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new lz6(this, xt6Var, i), ((ny6) this.p.b).c(), false);
            }
        }
    }

    @Override // ky6
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final m8a m8aVar = new m8a(str, Bundle.EMPTY);
            h0(m8aVar, 0, new xz6(m8aVar, bundle, resultReceiver) { // from class: nz6
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // xz6
                public final void a(ey6 ey6Var) {
                    gz6 gz6Var = yz6.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    np5 m = gz6Var.m(ey6Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new tz6(m, resultReceiver2, (byte) 0), dp3.a);
                    }
                }
            }, ((ny6) this.p.b).c());
            return;
        }
        p9a p9aVar = this.j.j;
        p9aVar.getClass();
        Bundle bundle2 = new Bundle();
        q9a q9aVar = p9aVar.a;
        bundle2.putInt(p9a.b, 0);
        String str2 = p9a.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(q9a.f, q9aVar.a);
        bundle3.putInt(q9a.g, 0);
        bundle3.putInt(q9a.h, 1011001300);
        bundle3.putString(q9a.i, q9aVar.b);
        bundle3.putString(q9a.j, "");
        bundle3.putBinder(q9a.l, q9aVar.c);
        bundle3.putParcelable(q9a.k, null);
        bundle3.putBundle(q9a.m, q9aVar.d);
        bundle3.putInt(q9a.n, 10);
        MediaSession.Token token = q9aVar.e;
        if (token != null) {
            bundle3.putParcelable(q9a.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hi8 f0(ej8 ej8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        v54 U = ej8Var.U();
        boolean z = ej8Var.m0(16) && !ej8Var.P0();
        boolean z2 = U != null || ojf.i0(ej8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = w36.a;
            if (ej8Var.U() != null) {
                i = 7;
            } else {
                int h = ej8Var.h();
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
                        ld6.l(dja.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        pi8 a = c4i.a(this.A, ej8Var.q());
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
        hi8 hi8Var = obj;
        if (!this.y.isEmpty() && om2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && om2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ej8Var.m0(17)) {
            int l0 = ej8Var.l0();
            int i8 = w36.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = ej8Var.g().a;
        float f2 = (ej8Var.j() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        pu6 S0 = ej8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long l = ej8Var.l();
            j6 = ej8Var.b0();
            j2 = l;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            om2 om2Var = (om2) this.x.get(i9);
            m8a m8aVar = om2Var.a;
            Bundle bundle2 = om2Var.d;
            if (m8aVar != null) {
                Bundle bundle3 = m8aVar.c;
                String str3 = m8aVar.b;
                if (om2Var.f && m8aVar.a == 0) {
                    n8a n8aVar = this.z;
                    if ((m8aVar != null && n8aVar.a.contains(m8aVar)) || (((i5 = om2Var.b) != -1 && a.a(i5)) || om2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ld6.l("You must specify an action to build a CustomAction");
                            return hi8Var;
                        }
                        ld6.l("You must specify a name to build a CustomAction");
                        return hi8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = w36.a;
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
            str = hi8Var;
            i3 = 0;
        }
        return new hi8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // ky6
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
        m8a m8aVar = new m8a(str, bundle);
        boolean i = om2.i(str);
        xy6 xy6Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(m8aVar, 0, new kz6(this, m8aVar, bundle), ((ny6) xy6Var.b).c());
            return;
        }
        try {
            om2 c = om2.c(m8aVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                dog.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            m8a m8aVar2 = c.a;
            if (m8aVar2 != null) {
                d7i.q(m8aVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new kz6(this, (e49) obj), ((ny6) xy6Var.b).c());
                return;
            }
            gz6 gz6Var = this.j;
            gz6Var.t();
            ej8 ej8Var = gz6Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!ej8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new kz6(this, (byte) 6), ((ny6) xy6Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new pz6(this, c, objArr == true ? 1 : 0), ((ny6) xy6Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((pu6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            dog.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(m8aVar.b), e);
        }
    }

    public final void g0(int i, xz6 xz6Var, zz6 zz6Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (zz6Var != null) {
            m0(new qk3(this, zz6Var, i, xz6Var, z));
            return;
        }
        dog.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // ky6
    public final void h() {
        g0(12, new kz6(this, (byte) 5), ((ny6) this.p.b).c(), true);
    }

    public final void h0(final m8a m8aVar, final int i, final xz6 xz6Var, final zz6 zz6Var) {
        if (zz6Var != null) {
            m0(new Runnable() { // from class: oz6
                @Override // java.lang.Runnable
                public final void run() {
                    final yz6 yz6Var = yz6.this;
                    final m8a m8aVar2 = m8aVar;
                    final char c = i;
                    final xz6 xz6Var2 = xz6Var;
                    yz6Var.j0(zz6Var, new xz6() { // from class: rz6
                        @Override // xz6
                        public final void a(ey6 ey6Var) {
                            xz6 xz6Var3 = xz6Var2;
                            qg2 qg2Var = yz6.this.g;
                            m8a m8aVar3 = m8aVar2;
                            if (m8aVar3 != null) {
                                if (!qg2Var.D(ey6Var, m8aVar3)) {
                                    return;
                                }
                            } else if (!qg2Var.C(ey6Var, c)) {
                                return;
                            }
                            try {
                                xz6Var3.a(ey6Var);
                            } catch (RemoteException e) {
                                dog.h("MediaSessionLegacyStub", "Exception in " + ey6Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = m8aVar;
        if (m8aVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        dog.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // ky6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        zz6 c = ((ny6) this.p.b).c();
        c.getClass();
        ey6 ey6Var = new ey6(c, 0, 0, false, null, Bundle.EMPTY);
        gz6 gz6Var = this.j;
        yz6 yz6Var = gz6Var.h;
        Context context = gz6Var.f;
        dz6 dz6Var = gz6Var.d;
        KeyEvent a = vsh.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            gz6Var.t();
            gz6Var.e.getClass();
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
            yh6 yh6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                yh6 yh6Var2 = dz6Var.a;
                if (yh6Var2 != null) {
                    dz6Var.removeCallbacks(yh6Var2);
                    yh6 yh6Var3 = dz6Var.a;
                    dz6Var.a = null;
                    yh6Var = yh6Var3;
                }
                if (yh6Var != null) {
                    ojf.c0(dz6Var, yh6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                yh6 yh6Var4 = dz6Var.a;
                if (yh6Var4 != null) {
                    dz6Var.removeCallbacks(yh6Var4);
                    yh6 yh6Var5 = dz6Var.a;
                    dz6Var.a = null;
                    yh6Var = yh6Var5;
                }
                if (yh6Var != null) {
                    ojf.c0(dz6Var, yh6Var);
                }
            } else {
                yh6 yh6Var6 = dz6Var.a;
                if (yh6Var6 == null) {
                    yh6 yh6Var7 = new yh6(dz6Var, ey6Var, a, (byte) 17);
                    dz6Var.a = yh6Var7;
                    dz6Var.postDelayed(yh6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (yh6Var6 != null) {
                    dz6Var.removeCallbacks(yh6Var6);
                    dz6Var.a = null;
                }
                z = true;
                if (!gz6Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || gz6Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    yz6Var.S();
                    return true;
                }
            }
            z = false;
            if (!gz6Var.x) {
            }
        }
        return false;
    }

    public final void j0(zz6 zz6Var, xz6 xz6Var) {
        if (this.j.i()) {
            return;
        }
        if (!((ny6) this.p.b).a.isActive()) {
            dog.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + zz6Var.a.b);
            return;
        }
        ey6 t = this.g.t(zz6Var);
        if (t != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, t);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, t), j);
            try {
                xz6Var.a(t);
                return;
            } catch (RemoteException e) {
                dog.h("MediaSessionLegacyStub", "Exception in " + t, e);
                return;
            }
        }
        if (this.h.containsKey(zz6Var)) {
            List list = (List) this.i.get(zz6Var);
            list.getClass();
            list.add(xz6Var);
            return;
        }
        wz6 wz6Var = new wz6(zz6Var);
        ey6 ey6Var = new ey6(zz6Var, 0, 0, this.k.H1(zz6Var), wz6Var, Bundle.EMPTY);
        f96 l = this.j.l(ey6Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(xz6Var);
        this.i.put(zz6Var, arrayList);
        l.b(new qt4((Object) l, (Object) new lu6(this, zz6Var, wz6Var, ey6Var), (byte) 0), new ce2(this, (byte) 3));
    }

    @Override // ky6
    public final void k() {
        g0(1, new kz6(this, (byte) 12), ((ny6) this.p.b).c(), true);
    }

    public final void k0(final pu6 pu6Var, final boolean z, final boolean z2) {
        g0(31, new xz6() { // from class: iz6
            @Override // xz6
            public final void a(ey6 ey6Var) {
                yz6 yz6Var = yz6.this;
                kaa o = yz6Var.j.o(ey6Var, xp5.u(pu6Var), -1, -9223372036854775807L);
                s24 s24Var = new s24(yz6Var, ey6Var, z, z2);
                o.b(new qt4(o, s24Var, (byte) 0), new ce2(yz6Var, (byte) 3));
            }
        }, ((ny6) this.p.b).c(), false);
    }

    public final boolean l0() {
        gz6 gz6Var = this.j;
        gz6Var.t();
        return this.A.a(17) && gz6Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        ojf.c0(this.j.l, runnable);
    }

    @Override // ky6
    public final void n() {
        g0(1, new kz6(this, (byte) 6), ((ny6) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        gz6 gz6Var = this.j;
        xy6 xy6Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((ny6) xy6Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", gz6Var.b);
                intent.setComponent(componentName);
                ((ny6) xy6Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(gz6Var.f, 0, intent, B));
            }
        }
        il ilVar = this.q;
        if (ilVar != null) {
            gz6Var.f.unregisterReceiver(ilVar);
        }
        jl jlVar = this.o;
        if (jlVar != null && !jlVar.f.getAndSet(true)) {
            jlVar.c.execute(new hl(jlVar, (byte) 0));
        }
        ny6 ny6Var = (ny6) xy6Var.b;
        MediaSession mediaSession = ny6Var.a;
        ny6Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                dog.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        ny6Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        jl jlVar;
        int i;
        xp5 xp5Var = this.y;
        n8a n8aVar = this.z;
        pi8 pi8Var = this.A;
        String str = om2.h;
        vp5 vp5Var = new vp5(4);
        for (int i2 = 0; i2 < xp5Var.size(); i2++) {
            om2 om2Var = (om2) xp5Var.get(i2);
            m8a m8aVar = om2Var.a;
            if ((m8aVar == null || !n8aVar.a.contains(m8aVar)) && ((i = om2Var.b) == -1 || !pi8Var.a(i))) {
                if (om2Var.f) {
                    om2Var = new om2(om2Var.a, om2Var.b, om2Var.c, new Bundle(om2Var.d), false, om2Var.e, om2Var.g);
                }
                vp5Var.c(om2Var);
            } else {
                vp5Var.c(om2Var);
            }
        }
        this.x = om2.f(vp5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((jlVar = this.o) != null && jlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !om2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !om2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || om2.b(2, this.x)) ? false : true);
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
        ((ny6) this.p.b).a.setExtras(bundle);
    }

    @Override // ky6
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(ej8 ej8Var) {
        m0(new sz6(this, ej8Var, (byte) 1));
    }

    @Override // ky6
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // ky6
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // ky6
    public final void w() {
        g0(2, new kz6(this, (byte) 7), ((ny6) this.p.b).c(), true);
    }

    @Override // ky6
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w37 extends j27 {
    public static final int B;
    public qn8 A;
    public final x27 g;
    public final ot h;
    public final ot i;
    public final e37 j;
    public final ou9 k;
    public final i80 l;
    public final d1 m;
    public final boolean n;
    public final uk o;
    public final w27 p;
    public final tk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public i80 u;
    public byte v;
    public final Bundle w;
    public bu5 x;
    public bu5 y;
    public aha z;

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
    public w37(e37 e37Var, Uri uri, Handler handler, Bundle bundle, dh9 dh9Var, dh9 dh9Var2, aha ahaVar, qn8 qn8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        w27 w27Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = e37Var;
        boolean z2 = true;
        this.s = true;
        this.x = dh9Var;
        this.y = dh9Var2;
        this.z = ahaVar;
        this.A = qn8Var;
        this.w = new Bundle(bundle2);
        this.h = new ot(0);
        this.i = new ot(0);
        Context context = e37Var.f;
        this.k = ou9.D(context);
        this.l = new i80(this);
        x27 x27Var = new x27(e37Var);
        this.g = x27Var;
        this.t = 300000;
        this.m = new d1(e37Var.l.getLooper(), x27Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = nkc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!dh9Var2.isEmpty()) {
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
                            hod.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        tk tkVar = new tk(this, (byte) 9);
                        this.q = tkVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = nkc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(tkVar, intentFilter);
                        } else {
                            context.registerReceiver(tkVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", e37Var.i});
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
                    w27Var = new w27(context, str, componentName2, pendingIntent, bundle3);
                    this.p = w27Var;
                    if (i >= 31 && componentName != null) {
                        ez.B(w27Var, componentName);
                    }
                    w27Var.O(this, handler);
                    this.o = z ? new uk(context, new f37(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!dh9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", e37Var.i});
        if (i >= 31) {
        }
        w27Var = new w27(context, str, componentName2, pendingIntent, bundle3);
        this.p = w27Var;
        if (i >= 31) {
            ez.B(w27Var, componentName);
        }
        w27Var.O(this, handler);
        this.o = z ? new uk(context, new f37(this, (byte) 0)) : null;
    }

    public static my6 e0(String str, Uri uri, String str2, Bundle bundle) {
        zx6 zx6Var = new zx6();
        if (str == null) {
            str = "";
        }
        zx6Var.a = str;
        wo3 wo3Var = new wo3((byte) 17, false);
        wo3Var.b = uri;
        wo3Var.c = str2;
        wo3Var.d = bundle;
        zx6Var.i = new iy6(wo3Var);
        return zx6Var.a();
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

    @Override // j27
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // j27
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // j27
    public final void E(ux6 ux6Var) {
        if (ux6Var == null) {
            return;
        }
        g0(20, new n37(this, ux6Var, (byte) 1), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void F() {
        g0(11, new i37(this, (byte) 4), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void G(long j) {
        g0(5, new h37(this, j, (byte) 1), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new v37() { // from class: r37
            @Override // v37
            public final void a(d27 d27Var) {
                e37 e37Var = w37.this.j;
                e37Var.t();
                e37Var.t.d(f);
            }
        }, ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void K(sa9 sa9Var) {
        L(sa9Var);
    }

    @Override // j27
    public final void L(sa9 sa9Var) {
        qa9 c = e86.c(sa9Var);
        if (c != null) {
            h0(null, 40010, new i37(this, c), ((m27) this.p.b).c());
            return;
        }
        hod.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + sa9Var);
    }

    @Override // j27
    public final void M(int i) {
        g0(15, new k37(this, i, (byte) 0), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void P(int i) {
        g0(14, new k37(this, i, (byte) 1), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void S() {
        e37 e37Var = this.j;
        e37Var.t();
        boolean m0 = e37Var.t.m0(9);
        w27 w27Var = this.p;
        if (m0) {
            g0(9, new i37(this, (byte) 10), ((m27) w27Var.b).c(), true);
        } else {
            g0(8, new i37(this, (byte) 11), ((m27) w27Var.b).c(), true);
        }
    }

    @Override // j27
    public final void V() {
        e37 e37Var = this.j;
        e37Var.t();
        boolean m0 = e37Var.t.m0(7);
        w27 w27Var = this.p;
        if (m0) {
            g0(7, new i37(this, (byte) 2), ((m27) w27Var.b).c(), true);
        } else {
            g0(6, new i37(this, (byte) 3), ((m27) w27Var.b).c(), true);
        }
    }

    @Override // j27
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new h37(this, j, (byte) 0), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void b0() {
        g0(3, new i37(this, (byte) 8), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void c(ux6 ux6Var) {
        if (ux6Var != null) {
            g0(20, new j37(this, ux6Var, -1), ((m27) this.p.b).c(), false);
        }
    }

    @Override // j27
    public final void d(ux6 ux6Var, int i) {
        if (ux6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new j37(this, ux6Var, i), ((m27) this.p.b).c(), false);
            }
        }
    }

    @Override // j27
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final zga zgaVar = new zga(str, Bundle.EMPTY);
            h0(zgaVar, 0, new v37(zgaVar, bundle, resultReceiver) { // from class: l37
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // v37
                public final void a(d27 d27Var) {
                    e37 e37Var = w37.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    pt5 m = e37Var.m(d27Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new jn6(m, resultReceiver2, (byte) 18), vq3.a);
                    }
                }
            }, ((m27) this.p.b).c());
            return;
        }
        cia ciaVar = this.j.j;
        ciaVar.getClass();
        Bundle bundle2 = new Bundle();
        dia diaVar = ciaVar.a;
        bundle2.putInt(cia.b, 0);
        String str2 = cia.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(dia.f, diaVar.a);
        bundle3.putInt(dia.g, 0);
        bundle3.putInt(dia.h, 1011001300);
        bundle3.putString(dia.i, diaVar.b);
        bundle3.putString(dia.j, "");
        bundle3.putBinder(dia.l, diaVar.c);
        bundle3.putParcelable(dia.k, null);
        bundle3.putBundle(dia.m, diaVar.d);
        bundle3.putInt(dia.n, 10);
        MediaSession.Token token = diaVar.e;
        if (token != null) {
            bundle3.putParcelable(dia.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jn8 f0(fo8 fo8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        m84 U = fo8Var.U();
        boolean z = fo8Var.m0(16) && !fo8Var.P0();
        boolean z2 = U != null || nkc.d0(fo8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = e86.a;
            if (fo8Var.U() != null) {
                i = 7;
            } else {
                int h = fo8Var.h();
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
                        ih6.i(gp9.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        qn8 a = q2f.a(this.A, fo8Var.q());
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
        jn8 jn8Var = obj;
        if (!this.y.isEmpty() && bp2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && bp2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (fo8Var.m0(17)) {
            int l0 = fo8Var.l0();
            int i8 = e86.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = fo8Var.j().a;
        float f2 = (fo8Var.f() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        my6 S0 = fo8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = fo8Var.k();
            j6 = fo8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            bp2 bp2Var = (bp2) this.x.get(i9);
            zga zgaVar = bp2Var.a;
            Bundle bundle2 = bp2Var.d;
            if (zgaVar != null) {
                Bundle bundle3 = zgaVar.c;
                String str3 = zgaVar.b;
                if (bp2Var.f && zgaVar.a == 0) {
                    aha ahaVar = this.z;
                    if ((zgaVar != null && ahaVar.a.contains(zgaVar)) || (((i5 = bp2Var.b) != -1 && a.a(i5)) || bp2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ih6.i("You must specify an action to build a CustomAction");
                            return jn8Var;
                        }
                        ih6.i("You must specify a name to build a CustomAction");
                        return jn8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = e86.a;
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
            str = jn8Var;
            i3 = 0;
        }
        return new jn8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // j27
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
        zga zgaVar = new zga(str, bundle);
        boolean i = bp2.i(str);
        w27 w27Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(zgaVar, 0, new i37(this, zgaVar, bundle), ((m27) w27Var.b).c());
            return;
        }
        try {
            bp2 c = bp2.c(zgaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                hod.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            zga zgaVar2 = c.a;
            if (zgaVar2 != null) {
                g5f.p(zgaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new i37(this, (qa9) obj), ((m27) w27Var.b).c());
                return;
            }
            e37 e37Var = this.j;
            e37Var.t();
            fo8 fo8Var = e37Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!fo8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new i37(this, (byte) 6), ((m27) w27Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new n37(this, c, objArr == true ? 1 : 0), ((m27) w27Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((my6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            hod.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(zgaVar.b), e);
        }
    }

    public final void g0(int i, v37 v37Var, x37 x37Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (x37Var != null) {
            m0(new mm3(this, x37Var, i, v37Var, z));
            return;
        }
        hod.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // j27
    public final void h() {
        g0(12, new i37(this, (byte) 5), ((m27) this.p.b).c(), true);
    }

    public final void h0(final zga zgaVar, final int i, final v37 v37Var, final x37 x37Var) {
        if (x37Var != null) {
            m0(new Runnable() { // from class: m37
                @Override // java.lang.Runnable
                public final void run() {
                    final w37 w37Var = w37.this;
                    final zga zgaVar2 = zgaVar;
                    final char c = i;
                    final v37 v37Var2 = v37Var;
                    w37Var.j0(x37Var, new v37() { // from class: p37
                        @Override // v37
                        public final void a(d27 d27Var) {
                            v37 v37Var3 = v37Var2;
                            x27 x27Var = w37.this.g;
                            zga zgaVar3 = zgaVar2;
                            if (zgaVar3 != null) {
                                if (!x27Var.c0(d27Var, zgaVar3)) {
                                    return;
                                }
                            } else if (!x27Var.b0(d27Var, c)) {
                                return;
                            }
                            try {
                                v37Var3.a(d27Var);
                            } catch (RemoteException e) {
                                hod.g("MediaSessionLegacyStub", "Exception in " + d27Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = zgaVar;
        if (zgaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        hod.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // j27
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        x37 c = ((m27) this.p.b).c();
        c.getClass();
        d27 d27Var = new d27(c, 0, 0, false, null, Bundle.EMPTY);
        e37 e37Var = this.j;
        w37 w37Var = e37Var.h;
        Context context = e37Var.f;
        b37 b37Var = e37Var.d;
        KeyEvent a = zqe.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            e37Var.t();
            e37Var.e.getClass();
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
            vm6 vm6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                vm6 vm6Var2 = b37Var.a;
                if (vm6Var2 != null) {
                    b37Var.removeCallbacks(vm6Var2);
                    vm6 vm6Var3 = b37Var.a;
                    b37Var.a = null;
                    vm6Var = vm6Var3;
                }
                if (vm6Var != null) {
                    nkc.X(b37Var, vm6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                vm6 vm6Var4 = b37Var.a;
                if (vm6Var4 != null) {
                    b37Var.removeCallbacks(vm6Var4);
                    vm6 vm6Var5 = b37Var.a;
                    b37Var.a = null;
                    vm6Var = vm6Var5;
                }
                if (vm6Var != null) {
                    nkc.X(b37Var, vm6Var);
                }
            } else {
                vm6 vm6Var6 = b37Var.a;
                if (vm6Var6 == null) {
                    vm6 vm6Var7 = new vm6((Object) b37Var, (Object) d27Var, (Object) a, (byte) 12);
                    b37Var.a = vm6Var7;
                    b37Var.postDelayed(vm6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (vm6Var6 != null) {
                    b37Var.removeCallbacks(vm6Var6);
                    b37Var.a = null;
                }
                z = true;
                if (!e37Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || e37Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    w37Var.S();
                    return true;
                }
            }
            z = false;
            if (!e37Var.x) {
            }
        }
        return false;
    }

    public final void j0(x37 x37Var, v37 v37Var) {
        if (this.j.i()) {
            return;
        }
        if (!((m27) this.p.b).a.isActive()) {
            hod.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + x37Var.a.b);
            return;
        }
        d27 N = this.g.N(x37Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                v37Var.a(N);
                return;
            } catch (RemoteException e) {
                hod.g("MediaSessionLegacyStub", "Exception in " + N, e);
                return;
            }
        }
        if (this.h.containsKey(x37Var)) {
            List list = (List) this.i.get(x37Var);
            list.getClass();
            list.add(v37Var);
            return;
        }
        t37 t37Var = new t37(x37Var);
        d27 d27Var = new d27(x37Var, 0, 0, this.k.E(x37Var), t37Var, Bundle.EMPTY);
        pd6 l = this.j.l(d27Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(v37Var);
        this.i.put(x37Var, arrayList);
        l.b(new gw4((Object) l, (Object) new wo3(this, x37Var, t37Var, d27Var), (byte) 0), new ng2(this, (byte) 4));
    }

    @Override // j27
    public final void k() {
        g0(1, new i37(this, (byte) 12), ((m27) this.p.b).c(), true);
    }

    public final void k0(final my6 my6Var, final boolean z, final boolean z2) {
        g0(31, new v37() { // from class: g37
            @Override // v37
            public final void a(d27 d27Var) {
                w37 w37Var = w37.this;
                zia o = w37Var.j.o(d27Var, bu5.u(my6Var), -1, -9223372036854775807L);
                m54 m54Var = new m54();
                m54Var.d = w37Var;
                m54Var.c = d27Var;
                m54Var.a = z;
                m54Var.b = z2;
                o.b(new gw4(o, m54Var, (byte) 0), new ng2(w37Var, (byte) 4));
            }
        }, ((m27) this.p.b).c(), false);
    }

    public final boolean l0() {
        e37 e37Var = this.j;
        e37Var.t();
        return this.A.a(17) && e37Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        nkc.X(this.j.l, runnable);
    }

    @Override // j27
    public final void n() {
        g0(1, new i37(this, (byte) 6), ((m27) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        e37 e37Var = this.j;
        w27 w27Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((m27) w27Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", e37Var.b);
                intent.setComponent(componentName);
                ((m27) w27Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(e37Var.f, 0, intent, B));
            }
        }
        tk tkVar = this.q;
        if (tkVar != null) {
            e37Var.f.unregisterReceiver(tkVar);
        }
        uk ukVar = this.o;
        if (ukVar != null && !ukVar.f.getAndSet(true)) {
            ukVar.c.execute(new sk(ukVar, (byte) 0));
        }
        m27 m27Var = (m27) w27Var.b;
        MediaSession mediaSession = m27Var.a;
        m27Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                hod.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        m27Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        uk ukVar;
        int i;
        bu5 bu5Var = this.y;
        aha ahaVar = this.z;
        qn8 qn8Var = this.A;
        String str = bp2.h;
        yt5 yt5Var = new yt5(4);
        for (int i2 = 0; i2 < bu5Var.size(); i2++) {
            bp2 bp2Var = (bp2) bu5Var.get(i2);
            zga zgaVar = bp2Var.a;
            if ((zgaVar == null || !ahaVar.a.contains(zgaVar)) && ((i = bp2Var.b) == -1 || !qn8Var.a(i))) {
                if (bp2Var.f) {
                    bp2Var = new bp2(bp2Var.a, bp2Var.b, bp2Var.c, new Bundle(bp2Var.d), false, bp2Var.e, bp2Var.g);
                }
                yt5Var.c(bp2Var);
            } else {
                yt5Var.c(bp2Var);
            }
        }
        this.x = bp2.f(yt5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((ukVar = this.o) != null && ukVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !bp2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !bp2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || bp2.b(2, this.x)) ? false : true);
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
        ((m27) this.p.b).a.setExtras(bundle);
    }

    @Override // j27
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(fo8 fo8Var) {
        m0(new q37(this, fo8Var, (byte) 1));
    }

    @Override // j27
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // j27
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // j27
    public final void w() {
        g0(2, new i37(this, (byte) 7), ((m27) this.p.b).c(), true);
    }

    @Override // j27
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}

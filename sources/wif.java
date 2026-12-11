// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wif {
    public static final dk6 i = new dk6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static wif k;
    public final uje a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final vg9 e = new vg9(Looper.getMainLooper(), (byte) 3);
    public final r1e d = new r1e(this, (byte) 2);

    public wif(SharedPreferences sharedPreferences, uje ujeVar, String str) {
        this.b = sharedPreferences;
        this.a = ujeVar;
        this.c = str;
    }

    public static void a(yef yefVar) {
        wif wifVar;
        if (!uje.j || (wifVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = wifVar.b;
        String num = Integer.toString(yefVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = j10.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = j10.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        wifVar.f.add(yefVar);
        wifVar.e.post(wifVar.d);
    }

    public static yef b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return yef.b;
            case 1:
                return yef.c;
            case 2:
                return yef.d;
            case 3:
                return yef.e;
            case 4:
                return yef.f;
            case 5:
                return yef.h;
            case 6:
                return yef.n;
            case 7:
                return yef.r;
            case 8:
                return yef.s;
            case 9:
                return yef.w;
            case 10:
                return yef.x;
            case 11:
                return yef.y;
            case 12:
                return yef.E;
            case 13:
                return yef.F;
            case 14:
                return yef.G;
            case 15:
                return yef.H;
            case 16:
                return yef.I;
            case 17:
                return yef.J;
            case 18:
                return yef.K;
            case 19:
                return yef.L;
            case 20:
                return yef.M;
            case 21:
                return yef.N;
            case 22:
                return yef.O;
            case 23:
                return yef.P;
            case 24:
                return yef.Q;
            case 25:
                return yef.R;
            case 26:
                return yef.S;
            case 27:
                return yef.T;
            case 28:
                return yef.U;
            case 29:
                return yef.V;
            case ru7.S /* 30 */:
                return yef.W;
            case 31:
                return yef.X;
            case 32:
                return yef.Y;
            case 33:
                return yef.Z;
            case 34:
                return yef.a0;
            case 35:
                return yef.b0;
            case 36:
                return yef.c0;
            case 37:
                return yef.d0;
            case 38:
                return yef.e0;
            case 39:
                return yef.f0;
            case 40:
                return yef.g0;
            case 41:
                return yef.h0;
            case 42:
                return yef.i0;
            case 43:
                return yef.j0;
            case 44:
                return yef.k0;
            case 45:
                return yef.l0;
            case 46:
                return yef.m0;
            case 47:
                return yef.n0;
            case 48:
                return yef.o0;
            case 49:
                return yef.p0;
            case 50:
                return yef.q0;
            case ru7.n0 /* 51 */:
                return yef.r0;
            case ru7.o0 /* 52 */:
                return yef.s0;
            case ru7.p0 /* 53 */:
                return yef.t0;
            case ru7.q0 /* 54 */:
                return yef.u0;
            case ru7.r0 /* 55 */:
                return yef.v0;
            default:
                return null;
        }
    }

    public final void c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }
}

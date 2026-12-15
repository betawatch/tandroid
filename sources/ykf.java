// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ykf {
    public static final bl6 i = new bl6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static ykf k;
    public final xle a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ai9 e = new ai9(Looper.getMainLooper(), (byte) 3);
    public final t3e d = new t3e(this, (byte) 3);

    public ykf(SharedPreferences sharedPreferences, xle xleVar, String str) {
        this.b = sharedPreferences;
        this.a = xleVar;
        this.c = str;
    }

    public static void a(ahf ahfVar) {
        ykf ykfVar;
        if (!xle.j || (ykfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = ykfVar.b;
        String num = Integer.toString(ahfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        ykfVar.f.add(ahfVar);
        ykfVar.e.post(ykfVar.d);
    }

    public static ahf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return ahf.b;
            case 1:
                return ahf.c;
            case 2:
                return ahf.d;
            case 3:
                return ahf.e;
            case 4:
                return ahf.f;
            case 5:
                return ahf.h;
            case 6:
                return ahf.n;
            case 7:
                return ahf.r;
            case 8:
                return ahf.s;
            case 9:
                return ahf.w;
            case 10:
                return ahf.x;
            case 11:
                return ahf.y;
            case 12:
                return ahf.E;
            case 13:
                return ahf.F;
            case 14:
                return ahf.G;
            case 15:
                return ahf.H;
            case 16:
                return ahf.I;
            case 17:
                return ahf.J;
            case 18:
                return ahf.K;
            case 19:
                return ahf.L;
            case 20:
                return ahf.M;
            case 21:
                return ahf.N;
            case 22:
                return ahf.O;
            case 23:
                return ahf.P;
            case 24:
                return ahf.Q;
            case 25:
                return ahf.R;
            case 26:
                return ahf.S;
            case 27:
                return ahf.T;
            case 28:
                return ahf.U;
            case 29:
                return ahf.V;
            case rv7.S /* 30 */:
                return ahf.W;
            case 31:
                return ahf.X;
            case 32:
                return ahf.Y;
            case 33:
                return ahf.Z;
            case 34:
                return ahf.a0;
            case 35:
                return ahf.b0;
            case 36:
                return ahf.c0;
            case 37:
                return ahf.d0;
            case 38:
                return ahf.e0;
            case 39:
                return ahf.f0;
            case 40:
                return ahf.g0;
            case 41:
                return ahf.h0;
            case 42:
                return ahf.i0;
            case 43:
                return ahf.j0;
            case 44:
                return ahf.k0;
            case 45:
                return ahf.l0;
            case 46:
                return ahf.m0;
            case 47:
                return ahf.n0;
            case 48:
                return ahf.o0;
            case 49:
                return ahf.p0;
            case 50:
                return ahf.q0;
            case rv7.n0 /* 51 */:
                return ahf.r0;
            case rv7.o0 /* 52 */:
                return ahf.s0;
            case rv7.p0 /* 53 */:
                return ahf.t0;
            case rv7.q0 /* 54 */:
                return ahf.u0;
            case rv7.r0 /* 55 */:
                return ahf.v0;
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

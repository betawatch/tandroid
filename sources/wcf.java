// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wcf {
    public static final mf6 i = new mf6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static wcf k;
    public final tde a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final jb9 e = new jb9(Looper.getMainLooper(), (byte) 3);
    public final ake d = new ake(this, (byte) 1);

    public wcf(SharedPreferences sharedPreferences, tde tdeVar, String str) {
        this.b = sharedPreferences;
        this.a = tdeVar;
        this.c = str;
    }

    public static void a(y8f y8fVar) {
        wcf wcfVar;
        if (!tde.j || (wcfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = wcfVar.b;
        String num = Integer.toString(y8fVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = b00.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = b00.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        wcfVar.f.add(y8fVar);
        wcfVar.e.post(wcfVar.d);
    }

    public static y8f b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return y8f.b;
            case 1:
                return y8f.c;
            case 2:
                return y8f.d;
            case 3:
                return y8f.e;
            case 4:
                return y8f.f;
            case 5:
                return y8f.h;
            case 6:
                return y8f.n;
            case 7:
                return y8f.r;
            case 8:
                return y8f.s;
            case 9:
                return y8f.w;
            case 10:
                return y8f.x;
            case 11:
                return y8f.y;
            case 12:
                return y8f.E;
            case 13:
                return y8f.F;
            case 14:
                return y8f.G;
            case 15:
                return y8f.H;
            case 16:
                return y8f.I;
            case 17:
                return y8f.J;
            case 18:
                return y8f.K;
            case 19:
                return y8f.L;
            case 20:
                return y8f.M;
            case 21:
                return y8f.N;
            case 22:
                return y8f.O;
            case 23:
                return y8f.P;
            case 24:
                return y8f.Q;
            case 25:
                return y8f.R;
            case 26:
                return y8f.S;
            case 27:
                return y8f.T;
            case 28:
                return y8f.U;
            case 29:
                return y8f.V;
            case ep7.S /* 30 */:
                return y8f.W;
            case 31:
                return y8f.X;
            case 32:
                return y8f.Y;
            case 33:
                return y8f.Z;
            case 34:
                return y8f.a0;
            case 35:
                return y8f.b0;
            case 36:
                return y8f.c0;
            case 37:
                return y8f.d0;
            case 38:
                return y8f.e0;
            case 39:
                return y8f.f0;
            case 40:
                return y8f.g0;
            case 41:
                return y8f.h0;
            case 42:
                return y8f.i0;
            case 43:
                return y8f.j0;
            case 44:
                return y8f.k0;
            case 45:
                return y8f.l0;
            case 46:
                return y8f.m0;
            case 47:
                return y8f.n0;
            case 48:
                return y8f.o0;
            case 49:
                return y8f.p0;
            case 50:
                return y8f.q0;
            case ep7.n0 /* 51 */:
                return y8f.r0;
            case ep7.o0 /* 52 */:
                return y8f.s0;
            case ep7.p0 /* 53 */:
                return y8f.t0;
            case ep7.q0 /* 54 */:
                return y8f.u0;
            case ep7.r0 /* 55 */:
                return y8f.v0;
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

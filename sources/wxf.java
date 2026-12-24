// default package

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wxf {
    public static final sr6 i = new sr6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static wxf k;
    public final vye a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final rq9 e = new rq9(Looper.getMainLooper(), (byte) 3);
    public final f5e d = new f5e(this, (byte) 4);

    public wxf(SharedPreferences sharedPreferences, vye vyeVar, String str) {
        this.b = sharedPreferences;
        this.a = vyeVar;
        this.c = str;
    }

    public static void a(xtf xtfVar) {
        wxf wxfVar;
        if (!vye.j || (wxfVar = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = wxfVar.b;
        String num = Integer.toString(xtfVar.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String i2 = y50.i("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(i2)) {
            i2 = y50.i("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(i2, System.currentTimeMillis()).apply();
        wxfVar.f.add(xtfVar);
        wxfVar.e.post(wxfVar.d);
    }

    public static xtf b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return xtf.b;
            case 1:
                return xtf.c;
            case 2:
                return xtf.d;
            case 3:
                return xtf.e;
            case 4:
                return xtf.f;
            case 5:
                return xtf.h;
            case 6:
                return xtf.n;
            case 7:
                return xtf.r;
            case 8:
                return xtf.s;
            case 9:
                return xtf.w;
            case 10:
                return xtf.x;
            case 11:
                return xtf.y;
            case 12:
                return xtf.H;
            case 13:
                return xtf.I;
            case 14:
                return xtf.J;
            case 15:
                return xtf.K;
            case 16:
                return xtf.L;
            case 17:
                return xtf.M;
            case 18:
                return xtf.N;
            case 19:
                return xtf.O;
            case 20:
                return xtf.P;
            case 21:
                return xtf.Q;
            case 22:
                return xtf.R;
            case 23:
                return xtf.S;
            case 24:
                return xtf.T;
            case 25:
                return xtf.U;
            case 26:
                return xtf.V;
            case 27:
                return xtf.W;
            case 28:
                return xtf.X;
            case 29:
                return xtf.Y;
            case j38.S /* 30 */:
                return xtf.Z;
            case 31:
                return xtf.a0;
            case 32:
                return xtf.b0;
            case 33:
                return xtf.c0;
            case 34:
                return xtf.d0;
            case 35:
                return xtf.e0;
            case 36:
                return xtf.f0;
            case 37:
                return xtf.g0;
            case 38:
                return xtf.h0;
            case 39:
                return xtf.i0;
            case 40:
                return xtf.j0;
            case 41:
                return xtf.k0;
            case 42:
                return xtf.l0;
            case 43:
                return xtf.m0;
            case 44:
                return xtf.n0;
            case 45:
                return xtf.o0;
            case 46:
                return xtf.p0;
            case 47:
                return xtf.q0;
            case 48:
                return xtf.r0;
            case 49:
                return xtf.s0;
            case 50:
                return xtf.t0;
            case j38.n0 /* 51 */:
                return xtf.u0;
            case j38.o0 /* 52 */:
                return xtf.v0;
            case j38.p0 /* 53 */:
                return xtf.w0;
            case j38.q0 /* 54 */:
                return xtf.x0;
            case j38.r0 /* 55 */:
                return xtf.y0;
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

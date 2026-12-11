// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zd4 extends k55 implements gd9 {
    public static final zo l = new zo("Fido.FIDO2_API", new cx5(22), new xo());
    public static final zo m = new zo("IdentityCredentials.API", new cx5(0), new xo());
    public static final zo n = new zo("ClientNotification.API", new cx5(5), new xo());
    public static final zo o = new zo("ClientTelemetry.API", new cx5(6), new xo());
    public static final zo p = new zo("ModuleInstall.API", new cx5(4), new xo());
    public static final zo q = new zo("SmsRetriever.API", new cx5(11), new xo());
    public static final zo r = new zo("LocationServices.API", new cx5(14), new xo());
    public static final zo s = new zo("RecaptchaBase.API", new cx5(19), new xo());
    public static final zo t = new zo("CloudMessaging.API", new cx5(17), new xo());
    public static final zo u = new zo("CastApi.API", new cx5(20), new xo());
    public static byte v = 1;

    public zd4(Context context, j55 j55Var) {
        super(context, l5d.a, k5d.a, j55Var);
    }

    public final Task f(f18... f18VarArr) {
        boolean z = false;
        f5f.a("Please provide at least one OptionalModuleApi.", f18VarArr.length > 0);
        for (f18 f18Var : f18VarArr) {
            f5f.i(f18Var, "Requested API must not be null.");
        }
        ep b = ep.b(Arrays.asList(f18VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new km7(0, true));
        }
        esb b2 = fsb.b();
        b2.c = new hb4[]{srd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qec(this, b, z, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        esb b = fsb.b();
        b.c = new hb4[]{hsd.a};
        b.a = new ykd((Object) getCredentialRequest, (byte) 8);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 == 0) {
            throw null;
        }
        wo woVar = this.e;
        Context context = this.a;
        if (i == 2) {
            whd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = whd.a(context, (GoogleSignInOptions) woVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return whd.a(context, (GoogleSignInOptions) woVar);
        }
        whd.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = whd.a(context, (GoogleSignInOptions) woVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(rsb rsbVar) {
        esb b = fsb.b();
        b.c = new hb4[]{rrd.a};
        b.b = false;
        b.a = new q79(rsbVar, (byte) 26);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, u55 u55Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            f5f.i(looper, "invalid null looper");
        }
        sd6 R = av4.R(looper, u55Var, u55.class.getSimpleName());
        ny nyVar = new ny(this, R);
        qec qecVar = new qec(nyVar, locationRequest, false, (byte) 12);
        ah9 ah9Var = new ah9();
        ah9Var.e = true;
        ah9Var.a = qecVar;
        ah9Var.b = nyVar;
        ah9Var.c = R;
        ah9Var.f = (short) 2436;
        b(ah9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        whd.a.a("Signing out", new Object[0]);
        whd.b(this.a);
        mfd mfdVar = this.i;
        if (z) {
            BasePendingResult kabVar = new kab(mfdVar, b);
            kabVar.a(Status.e);
            basePendingResult = kabVar;
        } else {
            uhd uhdVar = new uhd(mfdVar, (byte) 0);
            mfdVar.b.d(1, uhdVar);
            basePendingResult = uhdVar;
        }
        return spd.a(basePendingResult, new rrf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            l55 l55Var = l55.e;
            int c = l55Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (l55Var.a(c, context, null) != null || fv3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                b = 2;
                v = (byte) 2;
            } else {
                b = 3;
                v = (byte) 3;
            }
        }
        return b;
    }

    public final Task m(String[] strArr) {
        esb b = fsb.b();
        b.a = new ykd(this, strArr);
        b.c = new hb4[]{csd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

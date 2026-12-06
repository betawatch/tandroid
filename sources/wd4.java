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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wd4 extends g45 implements kc9 {
    public static final so l = new so("Fido.FIDO2_API", new aw5(22), new qo());
    public static final so m = new so("IdentityCredentials.API", new aw5(0), new qo());
    public static final so n = new so("ClientNotification.API", new aw5(5), new qo());
    public static final so o = new so("ClientTelemetry.API", new aw5(6), new qo());
    public static final so p = new so("ModuleInstall.API", new aw5(4), new qo());
    public static final so q = new so("SmsRetriever.API", new aw5(11), new qo());
    public static final so r = new so("LocationServices.API", new aw5(14), new qo());
    public static final so s = new so("RecaptchaBase.API", new aw5(19), new qo());
    public static final so t = new so("CloudMessaging.API", new aw5(17), new qo());
    public static final so u = new so("CastApi.API", new aw5(20), new qo());
    public static byte v = 1;

    public wd4(Context context, f45 f45Var) {
        super(context, a5d.a, z4d.a, f45Var);
    }

    public final Task f(l08... l08VarArr) {
        boolean z = false;
        r4f.a("Please provide at least one OptionalModuleApi.", l08VarArr.length > 0);
        for (l08 l08Var : l08VarArr) {
            r4f.i(l08Var, "Requested API must not be null.");
        }
        xo b = xo.b(Arrays.asList(l08VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new rl7(0, true));
        }
        nrb b2 = orb.b();
        b2.c = new eb4[]{grd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new bec(this, b, z, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        nrb b = orb.b();
        b.c = new eb4[]{vrd.a};
        b.a = new hje((Object) getCredentialRequest, (byte) 3);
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
        po poVar = this.e;
        Context context = this.a;
        if (i == 2) {
            lhd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = lhd.a(context, (GoogleSignInOptions) poVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return lhd.a(context, (GoogleSignInOptions) poVar);
        }
        lhd.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = lhd.a(context, (GoogleSignInOptions) poVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(asb asbVar) {
        nrb b = orb.b();
        b.c = new eb4[]{frd.a};
        b.b = false;
        b.a = new cp8(asbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, q45 q45Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            r4f.i(looper, "invalid null looper");
        }
        oc6 R = pm4.R(looper, q45Var, q45.class.getSimpleName());
        jy jyVar = new jy(this, R);
        bec becVar = new bec(jyVar, locationRequest, false, (byte) 12);
        fg9 fg9Var = new fg9();
        fg9Var.e = true;
        fg9Var.a = becVar;
        fg9Var.b = jyVar;
        fg9Var.c = R;
        fg9Var.f = (short) 2436;
        b(fg9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        lhd.a.a("Signing out", new Object[0]);
        lhd.b(this.a);
        afd afdVar = this.i;
        if (z) {
            BasePendingResult t9bVar = new t9b(afdVar, b);
            t9bVar.a(Status.e);
            basePendingResult = t9bVar;
        } else {
            jhd jhdVar = new jhd(afdVar, (byte) 0);
            afdVar.b.d(1, jhdVar);
            basePendingResult = jhdVar;
        }
        return gpd.a(basePendingResult, new grf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            h45 h45Var = h45.e;
            int c = h45Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (h45Var.a(c, context, null) != null || dv3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        nrb b = orb.b();
        b.a = new hje(this, strArr);
        b.c = new eb4[]{qrd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

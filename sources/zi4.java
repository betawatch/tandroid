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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zi4 extends ub5 implements yl9 {
    public static final zp l = new zp("Fido.FIDO2_API", new d46(22), new xp());
    public static final zp m = new zp("IdentityCredentials.API", new d46(0), new xp());
    public static final zp n = new zp("ClientNotification.API", new d46(5), new xp());
    public static final zp o = new zp("ClientTelemetry.API", new d46(6), new xp());
    public static final zp p = new zp("ModuleInstall.API", new d46(4), new xp());
    public static final zp q = new zp("SmsRetriever.API", new d46(11), new xp());
    public static final zp r = new zp("LocationServices.API", new d46(14), new xp());
    public static final zp s = new zp("RecaptchaBase.API", new d46(19), new xp());
    public static final zp t = new zp("CloudMessaging.API", new d46(17), new xp());
    public static final zp u = new zp("CastApi.API", new d46(20), new xp());
    public static byte v = 1;

    public zi4(Context context, tb5 tb5Var) {
        super(context, g2f.a, f2f.a, tb5Var);
    }

    public final Task f(m98... m98VarArr) {
        t2h.a("Please provide at least one OptionalModuleApi.", m98VarArr.length > 0);
        for (m98 m98Var : m98VarArr) {
            t2h.i(m98Var, "Requested API must not be null.");
        }
        eq b = eq.b(Arrays.asList(m98VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new yt7(0, true));
        }
        bmd b2 = cmd.b();
        b2.c = new hg4[]{qof.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new m7b(this, b, (byte) 13);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        bmd b = cmd.b();
        b.c = new hg4[]{xrf.a};
        b.a = new hde((Object) getCredentialRequest, (byte) 15);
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
        wp wpVar = this.e;
        Context context = this.a;
        if (i == 2) {
            wef.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = wef.a(context, (GoogleSignInOptions) wpVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return wef.a(context, (GoogleSignInOptions) wpVar);
        }
        wef.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = wef.a(context, (GoogleSignInOptions) wpVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task i(mmd mmdVar) {
        bmd b = cmd.b();
        b.c = new hg4[]{oof.a};
        b.b = false;
        b.a = new d79(mmdVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, ec5 ec5Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            t2h.i(looper, "invalid null looper");
        }
        yk6 z = gk3.z(looper, ec5Var, ec5.class.getSimpleName());
        rz rzVar = new rz(this, z);
        m7b m7bVar = new m7b(rzVar, locationRequest, (byte) 17);
        rp9 rp9Var = new rp9();
        rp9Var.e = true;
        rp9Var.a = m7bVar;
        rp9Var.b = rzVar;
        rp9Var.c = z;
        rp9Var.f = (short) 2436;
        b(rp9Var.a());
    }

    public final Task k() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = l() == 3;
        wef.a.a("Signing out", new Object[0]);
        wef.b(this.a);
        icf icfVar = this.i;
        if (z) {
            BasePendingResult okbVar = new okb(icfVar, b);
            okbVar.a(Status.e);
            basePendingResult = okbVar;
        } else {
            uef uefVar = new uef(icfVar, (byte) 0);
            icfVar.b.d(1, uefVar);
            basePendingResult = uefVar;
        }
        return smf.a(basePendingResult, new udf());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            vb5 vb5Var = vb5.e;
            int c = vb5Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (vb5Var.a(c, context, null) != null || kz3.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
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
        bmd b = cmd.b();
        b.a = new hde(this, strArr);
        b.c = new hg4[]{fpf.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

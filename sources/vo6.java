// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo6 implements x03, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ bp6 a;

    public /* synthetic */ vo6(bp6 bp6Var) {
        this.a = bp6Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i;
        bp6 bp6Var = this.a;
        cp6 cp6Var = bp6Var.j0;
        if (bp6Var.c0) {
            return;
        }
        byte b = 1;
        if (exc instanceof ConnectionsManager.RequestException) {
            String message = exc.getMessage();
            if (message != null) {
                if (message.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) cp6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new uo6(bp6Var, b), 10);
                    return;
                }
                boolean z = l21.a;
                new j41(cp6Var.a0, null).f0(message, false);
            }
        } else if (!(exc instanceof CancellationException)) {
            zf4.g(exc, true);
        }
        if (bp6Var.o()) {
            bp6Var.t(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        bp6 bp6Var = this.a;
        cp6 cp6Var = bp6Var.j0;
        if (bp6Var.c0) {
            return;
        }
        if (!(auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired)) {
            if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                cp6Var.L1((TLRPC.TL_auth_authorization) auth_authorization, false);
                return;
            } else {
                bp6Var.t(false);
                return;
            }
        }
        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
        if (tL_help_termsOfService != null) {
            cp6Var.v0 = tL_help_termsOfService;
        }
        cp6Var.T1(5, true, xu2.j("fromFirebasePhoneNumberVerification", true), false);
    }

    @Override // x03
    public final void t(u03 u03Var) {
        bp6 bp6Var = this.a;
        bp6Var.L = true;
        String str = u03Var.c;
        bp6Var.a.setText(str);
        bp6Var.u(str, u03Var);
        bp6Var.G = u03Var;
        bp6Var.F = (byte) 0;
        bp6Var.L = false;
        pk7.e1().edit().putString("phone_code_last_matched_" + u03Var.c, u03Var.d).apply();
        bm.h3(new qo6(bp6Var, (byte) 3), 300L);
        zo6 zo6Var = bp6Var.b;
        zo6Var.requestFocus();
        zo6Var.setSelection(zo6Var.length());
    }
}

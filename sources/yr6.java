// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hs6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ yr6(hs6 hs6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = hs6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        final hs6 hs6Var = this.b;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                es6 es6Var = hs6Var.a;
                vu6 vu6Var = hs6Var.d0;
                vu6Var.O1(false, true);
                if (tL_error == null) {
                    hs6Var.I = false;
                    vu6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", hs6Var.M);
                    bundle.putString("ephone", hs6Var.N);
                    bundle.putString("phoneFormated", hs6Var.P);
                    bundle.putString("phoneHash", hs6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject;
                        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            vu6Var.y0 = tL_help_termsOfService;
                        }
                        hs6Var.n(new Runnable() { // from class: cs6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                hs6 hs6Var2 = hs6Var;
                                switch (b4) {
                                    case 0:
                                        hs6Var2.d0.a2(5, true, bundle2, false);
                                        break;
                                    default:
                                        hs6Var2.d0.a2(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        hs6Var.n(new a56(hs6Var, tLObject, bundle, (byte) 28));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    hrc hrcVar = new hrc();
                    i = ((e) vu6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(hrcVar, new wr6(hs6Var, str, b3), 10);
                } else {
                    hs6Var.I = false;
                    vu6Var.b2(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751127, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (tL_error.text.contains("CODE_EMPTY") || tL_error.text.contains("CODE_INVALID") || tL_error.text.contains("EMAIL_CODE_INVALID") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                        zr6 zr6Var = hs6Var.W;
                        fs6 fs6Var = hs6Var.U;
                        byte b4 = 3;
                        try {
                            es6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            vo2[] vo2VarArr = es6Var.f;
                            if (i2 < vo2VarArr.length) {
                                vo2VarArr[i2].setText("");
                                es6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (fs6Var.getCurrentView() == hs6Var.e) {
                                    fs6Var.showNext();
                                    an.Y3(hs6Var.h, false, 1.0f, true, true);
                                }
                                es6Var.f[0].requestFocus();
                                an.F3(10.0f, es6Var, new zr6(hs6Var, b4));
                                hs6Var.removeCallbacks(zr6Var);
                                hs6Var.postDelayed(zr6Var, 5000L);
                                hs6Var.V = true;
                            }
                        }
                    } else if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751123, null));
                    } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751120, null));
                    } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        vu6Var.a2(0, true, null, true);
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                    } else {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                    }
                    if (es6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            vo2[] vo2VarArr2 = es6Var.f;
                            if (i3 < vo2VarArr2.length) {
                                vo2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                vo2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    es6Var.e = false;
                }
                hs6Var.J = null;
                break;
            default:
                hs6Var.I = false;
                vu6 vu6Var2 = hs6Var.d0;
                vu6Var2.b2(false, true);
                if (tL_error != null) {
                    vu6Var2.P1(oo6.M0(2131745632, null), tL_error.text);
                    break;
                } else {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.j0(password, true)) {
                        dl.u0(vu6Var2.getParentActivity(), oo6.M0(2131743269, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", hs6Var.P);
                        bundle2.putString("phoneHash", hs6Var.Q);
                        bundle2.putString("code", str);
                        hs6Var.n(new Runnable() { // from class: cs6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                hs6 hs6Var2 = hs6Var;
                                switch (b42) {
                                    case 0:
                                        hs6Var2.d0.a2(5, true, bundle22, false);
                                        break;
                                    default:
                                        hs6Var2.d0.a2(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ yr6(hs6 hs6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = hs6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}

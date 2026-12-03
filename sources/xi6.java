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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ xi6(ej6 ej6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = ej6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLRPC.TL_error tL_error = this.c;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                final ej6 ej6Var = this.b;
                cj6 cj6Var = ej6Var.a;
                rl6 rl6Var = ej6Var.a0;
                rl6Var.y1(false, true);
                if (tL_error == null) {
                    ej6Var.F = false;
                    rl6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", ej6Var.J);
                    bundle.putString("ephone", ej6Var.K);
                    bundle.putString("phoneFormated", ej6Var.M);
                    bundle.putString("phoneHash", ej6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            rl6Var.s0 = tL_help_termsOfService;
                        }
                        ej6Var.n(new Runnable() { // from class: aj6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                ej6 ej6Var2 = ej6Var;
                                switch (b4) {
                                    case 0:
                                        ej6Var2.a0.J1(5, true, bundle2, false);
                                        break;
                                    default:
                                        ej6Var2.a0.J1(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        ej6Var.n(new ow5(ej6Var, tLObject, bundle, false, (byte) 23));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) rl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new vi6(ej6Var, str, b3), 10);
                } else {
                    ej6Var.F = false;
                    rl6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (tL_error.text.contains("CODE_EMPTY") || tL_error.text.contains("CODE_INVALID") || tL_error.text.contains("EMAIL_CODE_INVALID") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                        yi6 yi6Var = ej6Var.T;
                        dj6 dj6Var = ej6Var.R;
                        byte b4 = 3;
                        try {
                            cj6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            em2[] em2VarArr = cj6Var.f;
                            if (i2 < em2VarArr.length) {
                                em2VarArr[i2].setText("");
                                cj6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (dj6Var.getCurrentView() == ej6Var.e) {
                                    dj6Var.showNext();
                                    ol.U3(ej6Var.h, false, 1.0f, true, true);
                                }
                                cj6Var.f[0].requestFocus();
                                ol.B3(10.0f, cj6Var, new yi6(ej6Var, b4));
                                ej6Var.removeCallbacks(yi6Var);
                                ej6Var.postDelayed(yi6Var, 5000L);
                                ej6Var.S = true;
                            }
                        }
                    } else if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751157, null));
                    } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751154, null));
                    } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        rl6Var.J1(0, true, null, true);
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                    } else {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                    }
                    if (cj6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            em2[] em2VarArr2 = cj6Var.f;
                            if (i3 < em2VarArr2.length) {
                                em2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                em2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    cj6Var.e = false;
                }
                ej6Var.G = null;
                break;
            default:
                final ej6 ej6Var2 = this.b;
                ej6Var2.F = false;
                rl6 rl6Var2 = ej6Var2.a0;
                rl6Var2.K1(false, true);
                if (tL_error != null) {
                    rl6Var2.z1(of6.M0(2131745785, null), tL_error.text);
                    break;
                } else {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        qj.u0(rl6Var2.getParentActivity(), of6.M0(2131743461, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", ej6Var2.M);
                        bundle2.putString("phoneHash", ej6Var2.N);
                        bundle2.putString("code", str);
                        ej6Var2.n(new Runnable() { // from class: aj6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                ej6 ej6Var22 = ej6Var2;
                                switch (b42) {
                                    case 0:
                                        ej6Var22.a0.J1(5, true, bundle22, false);
                                        break;
                                    default:
                                        ej6Var22.a0.J1(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ xi6(ej6 ej6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = ej6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}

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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ yi6(fj6 fj6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = fj6Var;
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
                final fj6 fj6Var = this.b;
                dj6 dj6Var = fj6Var.a;
                sl6 sl6Var = fj6Var.a0;
                sl6Var.y1(false, true);
                if (tL_error == null) {
                    fj6Var.F = false;
                    sl6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", fj6Var.J);
                    bundle.putString("ephone", fj6Var.K);
                    bundle.putString("phoneFormated", fj6Var.M);
                    bundle.putString("phoneHash", fj6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            sl6Var.s0 = tL_help_termsOfService;
                        }
                        fj6Var.n(new Runnable() { // from class: bj6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                fj6 fj6Var2 = fj6Var;
                                switch (b4) {
                                    case 0:
                                        fj6Var2.a0.J1(5, true, bundle2, false);
                                        break;
                                    default:
                                        fj6Var2.a0.J1(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        fj6Var.n(new pw5(fj6Var, tLObject, bundle, false, (byte) 23));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) sl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wi6(fj6Var, str, b3), 10);
                } else {
                    fj6Var.F = false;
                    sl6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (tL_error.text.contains("CODE_EMPTY") || tL_error.text.contains("CODE_INVALID") || tL_error.text.contains("EMAIL_CODE_INVALID") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                        zi6 zi6Var = fj6Var.T;
                        ej6 ej6Var = fj6Var.R;
                        byte b4 = 3;
                        try {
                            dj6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            em2[] em2VarArr = dj6Var.f;
                            if (i2 < em2VarArr.length) {
                                em2VarArr[i2].setText("");
                                dj6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (ej6Var.getCurrentView() == fj6Var.e) {
                                    ej6Var.showNext();
                                    ol.U3(fj6Var.h, false, 1.0f, true, true);
                                }
                                dj6Var.f[0].requestFocus();
                                ol.B3(10.0f, dj6Var, new zi6(fj6Var, b4));
                                fj6Var.removeCallbacks(zi6Var);
                                fj6Var.postDelayed(zi6Var, 5000L);
                                fj6Var.S = true;
                            }
                        }
                    } else if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751157, null));
                    } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751154, null));
                    } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        sl6Var.J1(0, true, null, true);
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                    } else {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                    }
                    if (dj6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            em2[] em2VarArr2 = dj6Var.f;
                            if (i3 < em2VarArr2.length) {
                                em2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                em2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    dj6Var.e = false;
                }
                fj6Var.G = null;
                break;
            default:
                final fj6 fj6Var2 = this.b;
                fj6Var2.F = false;
                sl6 sl6Var2 = fj6Var2.a0;
                sl6Var2.K1(false, true);
                if (tL_error != null) {
                    sl6Var2.z1(pf6.M0(2131745785, null), tL_error.text);
                    break;
                } else {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        qj.u0(sl6Var2.getParentActivity(), pf6.M0(2131743461, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", fj6Var2.M);
                        bundle2.putString("phoneHash", fj6Var2.N);
                        bundle2.putString("code", str);
                        fj6Var2.n(new Runnable() { // from class: bj6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                fj6 fj6Var22 = fj6Var2;
                                switch (b42) {
                                    case 0:
                                        fj6Var22.a0.J1(5, true, bundle22, false);
                                        break;
                                    default:
                                        fj6Var22.a0.J1(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ yi6(fj6 fj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = fj6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}

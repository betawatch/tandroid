// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ TLMethod_auth_signIn c;

    public /* synthetic */ vt6(iu6 iu6Var, TLMethod_auth_signIn tLMethod_auth_signIn, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = tLMethod_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final iu6 iu6Var = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn = this.c;
                cn.g3(new Runnable() { // from class: zt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        TLMethod_auth_signIn tLMethod_auth_signIn2 = tLMethod_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final iu6 iu6Var2 = iu6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = iu6Var2.l0;
                                ev6 ev6Var = iu6Var2.y0;
                                iu6Var2.y(false);
                                byte b6 = 2;
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    iu6Var2.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        iu6Var2.j0 = false;
                                        ev6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = iu6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = iu6Var2.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = iu6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            iu6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            j38.e().a(iu6Var2, j38.p4);
                                        } else if (b5 == 2) {
                                            cn.C3(true);
                                            j38.e().a(iu6Var2, j38.p4);
                                        } else if (b5 == 3) {
                                            cn.B3(true);
                                            j38.e().a(iu6Var2, j38.q4);
                                            cn.g3(new xs3((byte) 28));
                                        }
                                        iu6Var2.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                iu6Var2.x();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                iu6Var2.c(true);
                                                ev6Var.a2(0, true, null, true);
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ro2 ro2Var = iu6Var2.f;
                                                ep2[] ep2VarArr = ro2Var.f;
                                                if (i5 >= ep2VarArr.length) {
                                                    ro2Var.e = false;
                                                    ep2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    ep2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                        i4 = ((e) ev6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_getPassword, new vt6(iu6Var2, tLMethod_auth_signIn2, b4), 10);
                                        iu6Var2.t();
                                        iu6Var2.s();
                                    }
                                } else {
                                    iu6Var2.j0 = false;
                                    ev6Var.b2(false, true);
                                    iu6Var2.t();
                                    iu6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ev6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", iu6Var2.d);
                                        bundle.putString("phoneHash", iu6Var2.c);
                                        bundle.putString("code", tLMethod_auth_signIn2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", tLMethod_auth_signIn2.auto_code_entry);
                                        iu6Var2.o(new Runnable() { // from class: cu6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle2 = bundle;
                                                iu6 iu6Var3 = iu6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        iu6Var3.y0.a2(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        iu6Var3.y0.a2(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        iu6Var2.o(new kt6(iu6Var2, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    cn.U();
                                    cn.B3(false);
                                    break;
                                }
                                break;
                            default:
                                iu6Var2.j0 = false;
                                ev6 ev6Var2 = iu6Var2.y0;
                                ev6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(ev6Var2.getParentActivity(), xo6.M0(2131743266, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", iu6Var2.d);
                                        bundle2.putString("phoneHash", iu6Var2.c);
                                        bundle2.putString("code", tLMethod_auth_signIn2.phone_code);
                                        iu6Var2.o(new Runnable() { // from class: cu6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                iu6 iu6Var3 = iu6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        iu6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        iu6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final iu6 iu6Var2 = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn2 = this.c;
                cn.g3(new Runnable() { // from class: zt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        TLMethod_auth_signIn tLMethod_auth_signIn22 = tLMethod_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final iu6 iu6Var22 = iu6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = iu6Var22.l0;
                                ev6 ev6Var = iu6Var22.y0;
                                iu6Var22.y(false);
                                byte b6 = 2;
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    iu6Var22.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        iu6Var22.j0 = false;
                                        ev6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = iu6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = iu6Var22.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = iu6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            iu6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            j38.e().a(iu6Var22, j38.p4);
                                        } else if (b5 == 2) {
                                            cn.C3(true);
                                            j38.e().a(iu6Var22, j38.p4);
                                        } else if (b5 == 3) {
                                            cn.B3(true);
                                            j38.e().a(iu6Var22, j38.q4);
                                            cn.g3(new xs3((byte) 28));
                                        }
                                        iu6Var22.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                iu6Var22.x();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                iu6Var22.c(true);
                                                ev6Var.a2(0, true, null, true);
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ro2 ro2Var = iu6Var22.f;
                                                ep2[] ep2VarArr = ro2Var.f;
                                                if (i5 >= ep2VarArr.length) {
                                                    ro2Var.e = false;
                                                    ep2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    ep2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                        i4 = ((e) ev6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_getPassword, new vt6(iu6Var22, tLMethod_auth_signIn22, b4), 10);
                                        iu6Var22.t();
                                        iu6Var22.s();
                                    }
                                } else {
                                    iu6Var22.j0 = false;
                                    ev6Var.b2(false, true);
                                    iu6Var22.t();
                                    iu6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ev6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", iu6Var22.d);
                                        bundle.putString("phoneHash", iu6Var22.c);
                                        bundle.putString("code", tLMethod_auth_signIn22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", tLMethod_auth_signIn22.auto_code_entry);
                                        iu6Var22.o(new Runnable() { // from class: cu6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle22 = bundle;
                                                iu6 iu6Var3 = iu6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        iu6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        iu6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        iu6Var22.o(new kt6(iu6Var22, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    cn.U();
                                    cn.B3(false);
                                    break;
                                }
                                break;
                            default:
                                iu6Var22.j0 = false;
                                ev6 ev6Var2 = iu6Var22.y0;
                                ev6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(ev6Var2.getParentActivity(), xo6.M0(2131743266, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", iu6Var22.d);
                                        bundle2.putString("phoneHash", iu6Var22.c);
                                        bundle2.putString("code", tLMethod_auth_signIn22.phone_code);
                                        iu6Var22.o(new Runnable() { // from class: cu6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                iu6 iu6Var3 = iu6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        iu6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        iu6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
        }
    }
}

// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ zk6(ll6 ll6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = ll6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ll6 ll6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                ul.e3(new Runnable() { // from class: bl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final ll6 ll6Var2 = ll6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = ll6Var2.i0;
                                im6 im6Var = ll6Var2.v0;
                                ll6Var2.x(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    ll6Var2.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        ll6Var2.g0 = false;
                                        im6Var.K1(false, true);
                                        if ((b5 == 3 && ((i3 = ll6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = ll6Var2.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = ll6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            ll6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            yt7.e().a(ll6Var2, yt7.l4);
                                        } else if (b5 == 2) {
                                            ul.A3(true);
                                            yt7.e().a(ll6Var2, yt7.l4);
                                        } else if (b5 == 3) {
                                            ul.z3(true);
                                            yt7.e().a(ll6Var2, yt7.m4);
                                            ul.e3(new no3((byte) 29));
                                        }
                                        ll6Var2.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                ll6Var2.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ll6Var2.c(true);
                                                im6Var.J1(0, true, null, true);
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                                            } else {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                vl2 vl2Var = ll6Var2.f;
                                                jm2[] jm2VarArr = vl2Var.f;
                                                if (i5 >= jm2VarArr.length) {
                                                    vl2Var.e = false;
                                                    jm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    jm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) im6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new zk6(ll6Var2, tL_auth_signIn2, b4), 10);
                                        ll6Var2.t();
                                        ll6Var2.s();
                                    }
                                } else {
                                    ll6Var2.g0 = false;
                                    im6Var.K1(false, true);
                                    ll6Var2.t();
                                    ll6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            im6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ll6Var2.d);
                                        bundle.putString("phoneHash", ll6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        ll6Var2.o(new Runnable() { // from class: el6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle2 = bundle;
                                                ll6 ll6Var3 = ll6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        ll6Var3.v0.J1(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        ll6Var3.v0.J1(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        ll6Var2.o(new j86(ll6Var2, tLObject2, (byte) 22));
                                    }
                                }
                                if (b5 == 3) {
                                    ul.U();
                                    ul.z3(false);
                                    break;
                                }
                                break;
                            default:
                                ll6Var2.g0 = false;
                                im6 im6Var2 = ll6Var2.v0;
                                im6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        xj.u0(im6Var2.getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ll6Var2.d);
                                        bundle2.putString("phoneHash", ll6Var2.c);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        ll6Var2.o(new Runnable() { // from class: el6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                ll6 ll6Var3 = ll6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        ll6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        ll6Var3.v0.J1(6, true, bundle22, false);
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
                final ll6 ll6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                ul.e3(new Runnable() { // from class: bl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final ll6 ll6Var22 = ll6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = ll6Var22.i0;
                                im6 im6Var = ll6Var22.v0;
                                ll6Var22.x(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    ll6Var22.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        ll6Var22.g0 = false;
                                        im6Var.K1(false, true);
                                        if ((b5 == 3 && ((i3 = ll6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = ll6Var22.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = ll6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            ll6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            yt7.e().a(ll6Var22, yt7.l4);
                                        } else if (b5 == 2) {
                                            ul.A3(true);
                                            yt7.e().a(ll6Var22, yt7.l4);
                                        } else if (b5 == 3) {
                                            ul.z3(true);
                                            yt7.e().a(ll6Var22, yt7.m4);
                                            ul.e3(new no3((byte) 29));
                                        }
                                        ll6Var22.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                ll6Var22.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ll6Var22.c(true);
                                                im6Var.J1(0, true, null, true);
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                                            } else {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                vl2 vl2Var = ll6Var22.f;
                                                jm2[] jm2VarArr = vl2Var.f;
                                                if (i5 >= jm2VarArr.length) {
                                                    vl2Var.e = false;
                                                    jm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    jm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) im6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new zk6(ll6Var22, tL_auth_signIn22, b4), 10);
                                        ll6Var22.t();
                                        ll6Var22.s();
                                    }
                                } else {
                                    ll6Var22.g0 = false;
                                    im6Var.K1(false, true);
                                    ll6Var22.t();
                                    ll6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            im6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ll6Var22.d);
                                        bundle.putString("phoneHash", ll6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        ll6Var22.o(new Runnable() { // from class: el6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle;
                                                ll6 ll6Var3 = ll6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        ll6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        ll6Var3.v0.J1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        ll6Var22.o(new j86(ll6Var22, tLObject2, (byte) 22));
                                    }
                                }
                                if (b5 == 3) {
                                    ul.U();
                                    ul.z3(false);
                                    break;
                                }
                                break;
                            default:
                                ll6Var22.g0 = false;
                                im6 im6Var2 = ll6Var22.v0;
                                im6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        xj.u0(im6Var2.getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ll6Var22.d);
                                        bundle2.putString("phoneHash", ll6Var22.c);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        ll6Var22.o(new Runnable() { // from class: el6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                ll6 ll6Var3 = ll6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        ll6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        ll6Var3.v0.J1(6, true, bundle22, false);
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

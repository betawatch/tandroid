// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.TL_auth_resetLoginEmail d;

    public /* synthetic */ vg6(dh6 dh6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = dh6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final dh6 dh6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                hm.c3(new Runnable() { // from class: yg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = tL_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        dh6 dh6Var2 = dh6Var;
                        switch (b2) {
                            case 0:
                                rj6 rj6Var = dh6Var2.a0;
                                if (rj6Var.getParentActivity() != null) {
                                    dh6Var2.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) rj6Var).currentAccount;
                                                    jk.c0(i, tL_error2, rj6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    rj6Var.J1(0, true, null, true);
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh6Var2.getContext());
                                                String M0 = nd6.M0(2131748451, null);
                                                ie ieVar = alertDialog$Builder.a;
                                                ieVar.S = M0;
                                                ieVar.U = hm.S2(nd6.a0(null, null, 2131748452, nd6.a(o98.f().e("+" + dh6Var2.M))));
                                                b10.u(null, 2131747526, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        rj6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                rj6 rj6Var2 = dh6Var2.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) rj6Var2).currentAccount;
                                            jk.c0(i2, tL_error2, rj6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            rj6Var2.J1(0, true, null, true);
                                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = dh6Var2.E.getString("emailPattern");
                                        dh6Var2.y = true;
                                    }
                                    rj6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final dh6 dh6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                hm.c3(new Runnable() { // from class: yg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail22 = tL_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        dh6 dh6Var22 = dh6Var2;
                        switch (b22) {
                            case 0:
                                rj6 rj6Var = dh6Var22.a0;
                                if (rj6Var.getParentActivity() != null) {
                                    dh6Var22.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) rj6Var).currentAccount;
                                                    jk.c0(i, tL_error2, rj6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    rj6Var.J1(0, true, null, true);
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh6Var22.getContext());
                                                String M0 = nd6.M0(2131748451, null);
                                                ie ieVar = alertDialog$Builder.a;
                                                ieVar.S = M0;
                                                ieVar.U = hm.S2(nd6.a0(null, null, 2131748452, nd6.a(o98.f().e("+" + dh6Var22.M))));
                                                b10.u(null, 2131747526, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        rj6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                rj6 rj6Var2 = dh6Var22.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) rj6Var2).currentAccount;
                                            jk.c0(i2, tL_error2, rj6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            rj6Var2.J1(0, true, null, true);
                                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = dh6Var22.E.getString("emailPattern");
                                        dh6Var22.y = true;
                                    }
                                    rj6Var2.q1(bundle22, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}

// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.TL_auth_resetLoginEmail d;

    public /* synthetic */ xq6(fr6 fr6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = fr6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final fr6 fr6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                cm.f3(new Runnable() { // from class: ar6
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
                        fr6 fr6Var2 = fr6Var;
                        switch (b2) {
                            case 0:
                                ut6 ut6Var = fr6Var2.d0;
                                if (ut6Var.getParentActivity() != null) {
                                    fr6Var2.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) ut6Var).currentAccount;
                                                    ek.c0(i, tL_error2, ut6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    ut6Var.S1(0, true, null, true);
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fr6Var2.getContext());
                                                String M0 = on6.M0(2131748411, null);
                                                ee eeVar = alertDialog$Builder.a;
                                                eeVar.V = M0;
                                                eeVar.X = cm.V2(on6.a0(null, null, 2131748412, on6.a(om8.g().f("+" + fr6Var2.P))));
                                                y40.v(null, 2131747437, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        ut6Var.y1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ut6 ut6Var2 = fr6Var2.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) ut6Var2).currentAccount;
                                            ek.c0(i2, tL_error2, ut6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            ut6Var2.S1(0, true, null, true);
                                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = fr6Var2.H.getString("emailPattern");
                                        fr6Var2.y = true;
                                    }
                                    ut6Var2.y1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final fr6 fr6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                cm.f3(new Runnable() { // from class: ar6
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
                        fr6 fr6Var22 = fr6Var2;
                        switch (b22) {
                            case 0:
                                ut6 ut6Var = fr6Var22.d0;
                                if (ut6Var.getParentActivity() != null) {
                                    fr6Var22.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) ut6Var).currentAccount;
                                                    ek.c0(i, tL_error2, ut6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    ut6Var.S1(0, true, null, true);
                                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fr6Var22.getContext());
                                                String M0 = on6.M0(2131748411, null);
                                                ee eeVar = alertDialog$Builder.a;
                                                eeVar.V = M0;
                                                eeVar.X = cm.V2(on6.a0(null, null, 2131748412, on6.a(om8.g().f("+" + fr6Var22.P))));
                                                y40.v(null, 2131747437, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        ut6Var.y1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ut6 ut6Var2 = fr6Var22.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) ut6Var2).currentAccount;
                                            ek.c0(i2, tL_error2, ut6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            ut6Var2.S1(0, true, null, true);
                                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = fr6Var22.H.getString("emailPattern");
                                        fr6Var22.y = true;
                                    }
                                    ut6Var2.y1(bundle22, tL_auth_sentCode, true);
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

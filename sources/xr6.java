// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ nvc d;

    public /* synthetic */ xr6(hs6 hs6Var, Bundle bundle, nvc nvcVar, byte b) {
        this.a = b;
        this.b = hs6Var;
        this.c = bundle;
        this.d = nvcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final hs6 hs6Var = this.b;
                final Bundle bundle = this.c;
                final nvc nvcVar = this.d;
                an.h3(new Runnable() { // from class: bs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        nvc nvcVar2 = nvcVar;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        hs6 hs6Var2 = hs6Var;
                        switch (b2) {
                            case 0:
                                vu6 vu6Var = hs6Var2.d0;
                                if (vu6Var.getParentActivity() != null) {
                                    hs6Var2.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) vu6Var).currentAccount;
                                                    dl.c0(i, tL_error2, vu6Var, nvcVar2, new Object[0]);
                                                    break;
                                                } else {
                                                    vu6Var.a2(0, true, null, true);
                                                    vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hs6Var2.getContext());
                                                String M0 = oo6.M0(2131748368, null);
                                                df dfVar = alertDialog$Builder.a;
                                                dfVar.V = M0;
                                                dfVar.X = an.X2(oo6.a0(null, null, 2131748369, oo6.a(wm8.g().f("+" + hs6Var2.P))));
                                                w50.v(null, 2131747396, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        vu6Var.F1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                vu6 vu6Var2 = hs6Var2.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) vu6Var2).currentAccount;
                                            dl.c0(i2, tL_error2, vu6Var2, nvcVar2, new Object[0]);
                                            break;
                                        } else {
                                            vu6Var2.a2(0, true, null, true);
                                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = hs6Var2.H.getString("emailPattern");
                                        hs6Var2.y = true;
                                    }
                                    vu6Var2.F1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final hs6 hs6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final nvc nvcVar2 = this.d;
                an.h3(new Runnable() { // from class: bs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        nvc nvcVar22 = nvcVar2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        hs6 hs6Var22 = hs6Var2;
                        switch (b22) {
                            case 0:
                                vu6 vu6Var = hs6Var22.d0;
                                if (vu6Var.getParentActivity() != null) {
                                    hs6Var22.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) vu6Var).currentAccount;
                                                    dl.c0(i, tL_error2, vu6Var, nvcVar22, new Object[0]);
                                                    break;
                                                } else {
                                                    vu6Var.a2(0, true, null, true);
                                                    vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hs6Var22.getContext());
                                                String M0 = oo6.M0(2131748368, null);
                                                df dfVar = alertDialog$Builder.a;
                                                dfVar.V = M0;
                                                dfVar.X = an.X2(oo6.a0(null, null, 2131748369, oo6.a(wm8.g().f("+" + hs6Var22.P))));
                                                w50.v(null, 2131747396, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        vu6Var.F1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                vu6 vu6Var2 = hs6Var22.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) vu6Var2).currentAccount;
                                            dl.c0(i2, tL_error2, vu6Var2, nvcVar22, new Object[0]);
                                            break;
                                        } else {
                                            vu6Var2.a2(0, true, null, true);
                                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = hs6Var22.H.getString("emailPattern");
                                        hs6Var22.y = true;
                                    }
                                    vu6Var2.F1(bundle22, tL_auth_sentCode, true);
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

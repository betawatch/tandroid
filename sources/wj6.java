// default package

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ak6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ wj6(ak6 ak6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = ak6Var;
        this.c = tL_error;
        this.d = str;
        this.e = str2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        TLObject tLObject = this.f;
        String str = this.e;
        String str2 = this.d;
        TLRPC.TL_error tL_error = this.c;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    ak6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    ak6Var.n(str2, str);
                    break;
                }
                break;
            default:
                im6 im6Var = ak6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) im6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new zj6(ak6Var, str2, str, b2), 8);
                    break;
                } else {
                    im6Var.y1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            ak6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                im6Var.z1(fg6.M0(2131745743, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                im6Var.z1(fg6.M0(2131745743, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? fg6.G(intValue, "Seconds", new Object[0]) : fg6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                        alertDialog$Builder.j(fg6.M0(2131751729, null), new c64(ak6Var, tLObject, (byte) 23));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        wd wdVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            wdVar.U = fg6.M0(2131742299, null);
                        } else {
                            wdVar.U = fg6.M0(2131742304, null);
                        }
                        wdVar.S = fg6.M0(2131743528, null);
                        Dialog showDialog = im6Var.showDialog(wdVar);
                        if (showDialog != null) {
                            showDialog.setCanceledOnTouchOutside(false);
                            showDialog.setCancelable(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ wj6(ak6 ak6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = ak6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}

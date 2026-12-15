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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ dm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ zl6(dm6 dm6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = dm6Var;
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
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    dm6Var.s = password;
                    TwoStepVerificationActivity.g0(password);
                    dm6Var.n(str2, str);
                    break;
                }
                break;
            default:
                lo6 lo6Var = dm6Var.H;
                byte b2 = 1;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) lo6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new cm6(dm6Var, str2, str, b2), 8);
                    break;
                } else {
                    lo6Var.z1(false, true);
                    if (!(tLObject instanceof TLRPC.auth_Authorization)) {
                        if (tL_error != null) {
                            dm6Var.x = false;
                            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                lo6Var.A1(ii6.M0(2131745710, null), tL_error.text);
                                break;
                            } else {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                lo6Var.A1(ii6.M0(2131745710, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                        alertDialog$Builder.j(ii6.M0(2131751730, null), new v64(dm6Var, tLObject, (byte) 24));
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        de deVar = alertDialog$Builder.a;
                        if (isEmpty) {
                            deVar.U = ii6.M0(2131742256, null);
                        } else {
                            deVar.U = ii6.M0(2131742261, null);
                        }
                        deVar.S = ii6.M0(2131743489, null);
                        Dialog showDialog = lo6Var.showDialog(deVar);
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

    public /* synthetic */ zl6(dm6 dm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = dm6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}

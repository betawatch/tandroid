// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x48 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a58 b;

    public /* synthetic */ x48(a58 a58Var, byte b) {
        this.a = b;
        this.b = a58Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final a58 a58Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: z48
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                a58 a58Var2 = a58Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) a58Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new x48(a58Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.c(new ah7(a58Var2, a58Var2.b, a58Var2.d, (byte) 24));
                                    break;
                                }
                                break;
                            default:
                                a58 a58Var3 = a58Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                l58 l58Var = a58Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) l58Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new x48(a58Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (l58Var.E == null) {
                                        l58Var.E = new TL_account.authorizationForm();
                                    }
                                    a58Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new y48(a58Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: z48
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                a58 a58Var2 = a58Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) a58Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new x48(a58Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.c(new ah7(a58Var2, a58Var2.b, a58Var2.d, (byte) 24));
                                    break;
                                }
                                break;
                            default:
                                a58 a58Var3 = a58Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                l58 l58Var = a58Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) l58Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new x48(a58Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (l58Var.E == null) {
                                        l58Var.E = new TL_account.authorizationForm();
                                    }
                                    a58Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                gl.d3(new y48(a58Var, tL_error, tLObject, b2));
                break;
            default:
                gl.d3(new y48(a58Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}

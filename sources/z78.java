// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z78 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c88 b;

    public /* synthetic */ z78(c88 c88Var, byte b) {
        this.a = b;
        this.b = c88Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final c88 c88Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() { // from class: b88
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                c88 c88Var2 = c88Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) c88Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new z78(c88Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new fi7(c88Var2, c88Var2.b, c88Var2.d, (byte) 26));
                                    break;
                                }
                                break;
                            default:
                                c88 c88Var3 = c88Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                m88 m88Var = c88Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) m88Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new z78(c88Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (m88Var.E == null) {
                                        m88Var.E = new TL_account.authorizationForm();
                                    }
                                    c88Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                am.f3(new a88(c88Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                am.f3(new Runnable() { // from class: b88
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                c88 c88Var2 = c88Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) c88Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new z78(c88Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new fi7(c88Var2, c88Var2.b, c88Var2.d, (byte) 26));
                                    break;
                                }
                                break;
                            default:
                                c88 c88Var3 = c88Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                m88 m88Var = c88Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) m88Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new z78(c88Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (m88Var.E == null) {
                                        m88Var.E = new TL_account.authorizationForm();
                                    }
                                    c88Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                am.f3(new a88(c88Var, tL_error, tLObject, b2));
                break;
            default:
                am.f3(new a88(c88Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}

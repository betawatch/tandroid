// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za8 b;

    public /* synthetic */ wa8(za8 za8Var, byte b) {
        this.a = b;
        this.b = za8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final za8 za8Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() { // from class: ya8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                za8 za8Var2 = za8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b3 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) za8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new wa8(za8Var2, b3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new w38(za8Var2, za8Var2.b, za8Var2.d, b3));
                                    break;
                                }
                                break;
                            default:
                                za8 za8Var3 = za8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                jb8 jb8Var = za8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) jb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new wa8(za8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (jb8Var.E == null) {
                                        jb8Var.E = new TL_account.authorizationForm();
                                    }
                                    za8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                bm.g3(new xa8(za8Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                bm.g3(new Runnable() { // from class: ya8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                za8 za8Var2 = za8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b32 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) za8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new wa8(za8Var2, b32), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new w38(za8Var2, za8Var2.b, za8Var2.d, b32));
                                    break;
                                }
                                break;
                            default:
                                za8 za8Var3 = za8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                jb8 jb8Var = za8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) jb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new wa8(za8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (jb8Var.E == null) {
                                        jb8Var.E = new TL_account.authorizationForm();
                                    }
                                    za8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                bm.g3(new xa8(za8Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                bm.g3(new xa8(za8Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}

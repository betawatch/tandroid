// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ zf8(bg8 bg8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = bg8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bg8 bg8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                lg8 lg8Var = bg8Var.e;
                if (tLObject instanceof Vector) {
                    lg8Var.H = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        lg8Var.H.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    bg8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ek.u0(lg8Var.getParentActivity(), on6.M0(2131743342, null), true);
                    } else {
                        lg8Var.X1(on6.M0(R.string.AppName, null), tL_error.text);
                    }
                    lg8Var.Y1(true, false);
                    break;
                }
            case 1:
                bg8 bg8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    bg8Var2.e.N = password;
                    TwoStepVerificationActivity.m0(password);
                    bg8Var2.b();
                    break;
                }
                break;
            default:
                bg8 bg8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    bg8Var3.e.N = password2;
                    TwoStepVerificationActivity.m0(password2);
                    Utilities.e.b(new yf8(bg8Var3, bg8Var3.b, bg8Var3.d, (byte) 0));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zf8(bg8 bg8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = bg8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}

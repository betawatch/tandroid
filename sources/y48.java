// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a58 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ y48(a58 a58Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = a58Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a58 a58Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                l58 l58Var = a58Var.e;
                if (tLObject instanceof Vector) {
                    l58Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        l58Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    a58Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ij.u0(l58Var.getParentActivity(), ue6.M0(2131743462, null), true);
                    } else {
                        l58Var.P1(ue6.M0(R.string.AppName, null), tL_error.text);
                    }
                    l58Var.Q1(true, false);
                    break;
                }
            case 1:
                a58 a58Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    a58Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    a58Var2.b();
                    break;
                }
                break;
            default:
                a58 a58Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    a58Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.c(new ah7(a58Var3, a58Var3.b, a58Var3.d, (byte) 24));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y48(a58 a58Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = a58Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}

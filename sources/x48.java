// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z48 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ x48(z48 z48Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = z48Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z48 z48Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                j58 j58Var = z48Var.e;
                if (tLObject instanceof Vector) {
                    j58Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        j58Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    z48Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ij.u0(j58Var.getParentActivity(), ve6.M0(2131743467, null), true);
                    } else {
                        j58Var.O1(ve6.M0(R.string.AppName, null), tL_error.text);
                    }
                    j58Var.P1(true, false);
                    break;
                }
            case 1:
                z48 z48Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    z48Var2.e.K = password;
                    TwoStepVerificationActivity.e0(password);
                    z48Var2.b();
                    break;
                }
                break;
            default:
                z48 z48Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    z48Var3.e.K = password2;
                    TwoStepVerificationActivity.e0(password2);
                    Utilities.e.c(new zg7(z48Var3, z48Var3.b, z48Var3.d, (byte) 23));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x48(z48 z48Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = z48Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}

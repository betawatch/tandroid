// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ x28(z28 z28Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = z28Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z28 z28Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                j38 j38Var = z28Var.e;
                if (tLObject instanceof Vector) {
                    j38Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        j38Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    z28Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        jk.u0(j38Var.getParentActivity(), nd6.M0(2131743443, null), true);
                    } else {
                        j38Var.P1(nd6.M0(R.string.AppName, null), tL_error.text);
                    }
                    j38Var.Q1(true, false);
                    break;
                }
            case 1:
                z28 z28Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    z28Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    z28Var2.b();
                    break;
                }
                break;
            default:
                z28 z28Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    z28Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.c(new kf7((Object) z28Var3, (Object) z28Var3.b, (Object) z28Var3.d, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x28(z28 z28Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = z28Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}

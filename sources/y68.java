// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a78 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ y68(a78 a78Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = a78Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a78 a78Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                k78 k78Var = a78Var.e;
                if (tLObject instanceof Vector) {
                    k78Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        k78Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    a78Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        rj.u0(k78Var.getParentActivity(), ag6.M0(2131743416, null), true);
                    } else {
                        k78Var.P1(ag6.M0(R.string.AppName, null), tL_error.text);
                    }
                    k78Var.Q1(true, false);
                    break;
                }
            case 1:
                a78 a78Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    a78Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    a78Var2.b();
                    break;
                }
                break;
            default:
                a78 a78Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    a78Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new wh7((Object) a78Var3, (Object) a78Var3.b, (Object) a78Var3.d, (byte) 25));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y68(a78 a78Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = a78Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}

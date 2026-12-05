// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y88 implements h98 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public y88(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // h98
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        osb[] osbVarArr = pVar.Z;
        osb osbVar = osbVarArr[0];
        if (osbVar != null) {
            osbVar.setVisibility(0);
            osb osbVar2 = osbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            osbVar2.b(R.drawable.msg_payment_card, str3, ag6.M0(2131747088, null), true);
            osb osbVar3 = osbVarArr[1];
            if (osbVar3 != null) {
                osbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // h98
    public final void a(TL_account.Password password) {
    }

    @Override // h98
    public final void b() {
    }

    @Override // h98
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}

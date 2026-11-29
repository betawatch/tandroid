// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x48 implements h58 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public x48(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // h58
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        eob[] eobVarArr = pVar.Z;
        eob eobVar = eobVarArr[0];
        if (eobVar != null) {
            eobVar.setVisibility(0);
            eob eobVar2 = eobVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            eobVar2.b(R.drawable.msg_payment_card, str3, nd6.M0(2131747109, null), true);
            eob eobVar3 = eobVarArr[1];
            if (eobVar3 != null) {
                eobVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // h58
    public final void b() {
    }

    @Override // h58
    public final void a(TL_account.Password password) {
    }

    @Override // h58
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}

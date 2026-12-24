// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yc8 implements hd8 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public yc8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // hd8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        rxb[] rxbVarArr = pVar.Z;
        rxb rxbVar = rxbVarArr[0];
        if (rxbVar != null) {
            rxbVar.setVisibility(0);
            rxb rxbVar2 = rxbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            rxbVar2.b(R.drawable.msg_payment_card, str3, wi6.M0(2131747007, null), true);
            rxb rxbVar3 = rxbVarArr[1];
            if (rxbVar3 != null) {
                rxbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // hd8
    public final void b() {
    }

    @Override // hd8
    public final void a(TL_account.Password password) {
    }

    @Override // hd8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}

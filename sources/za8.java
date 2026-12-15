// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class za8 implements pb8 {
    public final /* synthetic */ p a;

    public za8(p pVar) {
        this.a = pVar;
    }

    @Override // pb8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        return false;
    }

    @Override // pb8
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
        p pVar = this.a;
        pVar.J0 = tL_payments_validateRequestedInfo;
        pVar.I0(tL_payments_validateRequestedInfo.info);
    }

    @Override // pb8
    public final void a(TL_account.Password password) {
    }

    @Override // pb8
    public final void b() {
    }
}

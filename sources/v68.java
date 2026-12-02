// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class v68 implements j78 {
    public final /* synthetic */ p a;

    public v68(p pVar) {
        this.a = pVar;
    }

    @Override // j78
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        return false;
    }

    @Override // j78
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
        p pVar = this.a;
        pVar.J0 = tL_payments_validateRequestedInfo;
        pVar.H0(tL_payments_validateRequestedInfo.info);
    }

    @Override // j78
    public final void b() {
    }

    @Override // j78
    public final void a(TL_account.Password password) {
    }
}

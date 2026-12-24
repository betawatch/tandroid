// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zc8 implements hd8 {
    public final /* synthetic */ p a;

    public zc8(p pVar) {
        this.a = pVar;
    }

    @Override // hd8
    public final void a(TL_account.Password password) {
        this.a.b0 = password;
    }

    @Override // hd8
    public final void b() {
        this.a.g0 = null;
    }

    @Override // hd8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        p pVar = this.a;
        hd8 hd8Var = pVar.U;
        if (hd8Var != null) {
            hd8Var.c(str, str2, z, tL_inputPaymentCredentialsGooglePay, tL_paymentSavedCredentialsCard);
        }
        if (pVar.T0) {
            pVar.removeSelfFromStack();
        }
        return pVar.U != null;
    }

    @Override // hd8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}

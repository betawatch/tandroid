// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v58 implements f68 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public v58(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // f68
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        apb[] apbVarArr = pVar.Z;
        apb apbVar = apbVarArr[0];
        if (apbVar != null) {
            apbVar.setVisibility(0);
            apb apbVar2 = apbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            apbVar2.b(R.drawable.msg_payment_card, str3, xd6.M0(2131747133, null), true);
            apb apbVar3 = apbVarArr[1];
            if (apbVar3 != null) {
                apbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // f68
    public final void a(TL_account.Password password) {
    }

    @Override // f68
    public final void b() {
    }

    @Override // f68
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}

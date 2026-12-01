// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y68 implements i78 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public y68(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // i78
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        gqb[] gqbVarArr = pVar.Z;
        gqb gqbVar = gqbVarArr[0];
        if (gqbVar != null) {
            gqbVar.setVisibility(0);
            gqb gqbVar2 = gqbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            gqbVar2.b(R.drawable.msg_payment_card, str3, ve6.M0(2131747133, null), true);
            gqb gqbVar3 = gqbVarArr[1];
            if (gqbVar3 != null) {
                gqbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // i78
    public final void a(TL_account.Password password) {
    }

    @Override // i78
    public final void b() {
    }

    @Override // i78
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}

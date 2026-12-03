// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ qic d;

    public /* synthetic */ xh1(c3b c3bVar, TLObject tLObject, TLRPC.TL_error tL_error, qic qicVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = qicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qic qicVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        c41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = qf6.M0(R.string.AppName, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = wtb.L5;
                            hashMap.put("info1", Integer.valueOf(wtb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(wtb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, wtb.w0(null, i, false), hashMap);
                            qdVar.X = true;
                            qdVar.S = qf6.M0(2131752291, null);
                            qdVar.U = qf6.M0(2131752407, null);
                            a10.u(null, 2131751998, alertDialog$Builder, null);
                        }
                    }
                    qicVar.a(null);
                    break;
                } else {
                    qicVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    c3b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    qicVar.a(null);
                    break;
                } else {
                    qicVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ xh1(TLObject tLObject, qic qicVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = qicVar;
        this.c = tL_error;
    }
}

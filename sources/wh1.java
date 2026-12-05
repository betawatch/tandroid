// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class wh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ fkc d;

    public /* synthetic */ wh1(o4b o4bVar, TLObject tLObject, TLRPC.TL_error tL_error, fkc fkcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.d;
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
                            String M0 = ag6.M0(R.string.AppName, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = lvb.L5;
                            hashMap.put("info1", Integer.valueOf(lvb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(lvb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, lvb.w0(null, i, false), hashMap);
                            qdVar.X = true;
                            qdVar.S = ag6.M0(2131752291, null);
                            qdVar.U = ag6.M0(2131752407, null);
                            a10.u(null, 2131751998, alertDialog$Builder, null);
                        }
                    }
                    fkcVar.a(null);
                    break;
                } else {
                    fkcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    o4b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    fkcVar.a(null);
                    break;
                } else {
                    fkcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ wh1(TLObject tLObject, fkc fkcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = fkcVar;
        this.c = tL_error;
    }
}

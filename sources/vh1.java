// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ rfc d;

    public /* synthetic */ vh1(e0b e0bVar, TLObject tLObject, TLRPC.TL_error tL_error, rfc rfcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = rfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        d41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = nd6.M0(R.string.AppName, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = brb.L5;
                            hashMap.put("info1", Integer.valueOf(brb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(brb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, brb.w0(null, i, false), hashMap);
                            ieVar.X = true;
                            ieVar.S = nd6.M0(2131752267, null);
                            ieVar.U = nd6.M0(2131752383, null);
                            b10.u(null, 2131751974, alertDialog$Builder, null);
                        }
                    }
                    rfcVar.a(null);
                    break;
                } else {
                    rfcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    e0b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    rfcVar.a(null);
                    break;
                } else {
                    rfcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ vh1(TLObject tLObject, rfc rfcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = rfcVar;
        this.c = tL_error;
    }
}

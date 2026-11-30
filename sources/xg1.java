// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xg1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ gfc d;

    public /* synthetic */ xg1(wza wzaVar, TLObject tLObject, TLRPC.TL_error tL_error, gfc gfcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = gfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        e31.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = sc6.M0(R.string.AppName, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = pqb.L5;
                            hashMap.put("info1", Integer.valueOf(pqb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(pqb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, pqb.w0(null, i, false), hashMap);
                            hdVar.X = true;
                            hdVar.S = sc6.M0(2131752291, null);
                            hdVar.U = sc6.M0(2131752407, null);
                            b00.u(null, 2131751998, alertDialog$Builder, null);
                        }
                    }
                    gfcVar.a(null);
                    break;
                } else {
                    gfcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    wza.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    gfcVar.a(null);
                    break;
                } else {
                    gfcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ xg1(TLObject tLObject, gfc gfcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = gfcVar;
        this.c = tL_error;
    }
}

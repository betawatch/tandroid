// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zj1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ kyc d;

    public /* synthetic */ zj1(ygb ygbVar, TLObject tLObject, TLRPC.TL_error tL_error, kyc kycVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = kycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        d61.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.O1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = xo6.M0(R.string.AppName, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = l8c.F5;
                            hashMap.put("info1", Integer.valueOf(l8c.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(l8c.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, l8c.v0(null, i, false), hashMap);
                            efVar.a0 = true;
                            efVar.V = xo6.M0(2131752258, null);
                            efVar.X = xo6.M0(2131752377, null);
                            y50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    kycVar.a(null);
                    break;
                } else {
                    kycVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    ygb.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    kycVar.a(null);
                    break;
                } else {
                    kycVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ zj1(TLObject tLObject, kyc kycVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = kycVar;
        this.c = tL_error;
    }
}

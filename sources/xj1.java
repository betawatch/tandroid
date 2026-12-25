// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class xj1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ cxc d;

    public /* synthetic */ xj1(zfb zfbVar, TLObject tLObject, TLRPC.TL_error tL_error, cxc cxcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = cxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        b61.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = uo6.M0(R.string.AppName, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = d7c.F5;
                            hashMap.put("info1", Integer.valueOf(d7c.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(d7c.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, d7c.v0(null, i, false), hashMap);
                            efVar.a0 = true;
                            efVar.V = uo6.M0(2131752258, null);
                            efVar.X = uo6.M0(2131752377, null);
                            y50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    cxcVar.a(null);
                    break;
                } else {
                    cxcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    zfb.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    cxcVar.a(null);
                    break;
                } else {
                    cxcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ xj1(TLObject tLObject, cxc cxcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = cxcVar;
        this.c = tL_error;
    }
}

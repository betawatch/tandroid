// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ ngc d;

    public /* synthetic */ xg1(e1b e1bVar, TLObject tLObject, TLRPC.TL_error tL_error, ngc ngcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = ngcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.d;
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
                            String M0 = xd6.M0(R.string.AppName, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = xrb.L5;
                            hashMap.put("info1", Integer.valueOf(xrb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(xrb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, xrb.w0(null, i, false), hashMap);
                            idVar.X = true;
                            idVar.S = xd6.M0(2131752291, null);
                            idVar.U = xd6.M0(2131752407, null);
                            b00.u(null, 2131751998, alertDialog$Builder, null);
                        }
                    }
                    ngcVar.a(null);
                    break;
                } else {
                    ngcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    e1b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    ngcVar.a(null);
                    break;
                } else {
                    ngcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ xg1(TLObject tLObject, ngc ngcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = ngcVar;
        this.c = tL_error;
    }
}

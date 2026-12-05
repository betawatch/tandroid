// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ zc7(kh7 kh7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    kh7Var.q5 = tL_webBrowserSettings;
                    kh7Var.getNotificationCenter().k(rt7.W5, new Object[0]);
                    break;
                }
                break;
            default:
                wc7 wc7Var = kh7Var.p5;
                if (tL_webBrowserSettings != null) {
                    kh7Var.q5 = tL_webBrowserSettings;
                    kh7Var.getNotificationCenter().k(rt7.W5, new Object[0]);
                }
                pl.r(wc7Var);
                pl.f3(wc7Var, 3600010L);
                break;
        }
    }
}

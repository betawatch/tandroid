// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ ze7(ij7 ij7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ue7 ue7Var = ij7Var.r5;
                if (tL_webBrowserSettings != null) {
                    ij7Var.s5 = tL_webBrowserSettings;
                    ij7Var.getNotificationCenter().k(ov7.W5, new Object[0]);
                }
                bm.r(ue7Var);
                bm.g3(ue7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    ij7Var.s5 = tL_webBrowserSettings;
                    ij7Var.getNotificationCenter().k(ov7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}

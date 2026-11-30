// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ xa7(ef7 ef7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ua7 ua7Var = ef7Var.n5;
                if (tL_webBrowserSettings != null) {
                    ef7Var.o5 = tL_webBrowserSettings;
                    ef7Var.getNotificationCenter().k(lq7.U5, new Object[0]);
                }
                hl.r(ua7Var);
                hl.e3(ua7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    ef7Var.o5 = tL_webBrowserSettings;
                    ef7Var.getNotificationCenter().k(lq7.U5, new Object[0]);
                    break;
                }
                break;
        }
    }
}

// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ wl7(kq7 kq7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                sl7 sl7Var = kq7Var.v5;
                if (tL_webBrowserSettings != null) {
                    kq7Var.w5 = tL_webBrowserSettings;
                    kq7Var.getNotificationCenter().k(e38.a6, new Object[0]);
                }
                an.r(sl7Var);
                an.i3(sl7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    kq7Var.w5 = tL_webBrowserSettings;
                    kq7Var.getNotificationCenter().k(e38.a6, new Object[0]);
                    break;
                }
                break;
        }
    }
}

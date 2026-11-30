// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class v97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ v97(ce7 ce7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                s97 s97Var = ce7Var.n5;
                if (tL_webBrowserSettings != null) {
                    ce7Var.o5 = tL_webBrowserSettings;
                    ce7Var.getNotificationCenter().k(ep7.U5, new Object[0]);
                }
                gl.r(s97Var);
                gl.e3(s97Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    ce7Var.o5 = tL_webBrowserSettings;
                    ce7Var.getNotificationCenter().k(ep7.U5, new Object[0]);
                    break;
                }
                break;
        }
    }
}

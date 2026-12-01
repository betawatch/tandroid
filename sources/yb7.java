// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ yb7(fg7 fg7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                vb7 vb7Var = fg7Var.n5;
                if (tL_webBrowserSettings != null) {
                    fg7Var.o5 = tL_webBrowserSettings;
                    fg7Var.getNotificationCenter().k(nr7.U5, new Object[0]);
                }
                gl.r(vb7Var);
                gl.e3(vb7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    fg7Var.o5 = tL_webBrowserSettings;
                    fg7Var.getNotificationCenter().k(nr7.U5, new Object[0]);
                    break;
                }
                break;
        }
    }
}

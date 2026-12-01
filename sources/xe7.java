// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe7 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;

    public /* synthetic */ xe7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (fg7Var.X4 != messages_availableeffects) {
                    fg7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        vl.g(fg7Var.currentAccount).f(fg7Var.X4.documents);
                    }
                    fg7Var.getNotificationCenter().k(nr7.v3, new Object[0]);
                }
                fg7Var.W4 = false;
                break;
            case 1:
                gl.d3(new tq6(fg7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                break;
            default:
                gl.d3(new yb7(fg7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}

// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe7 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;

    public /* synthetic */ xe7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override // vhc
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
                    fg7Var.getNotificationCenter().k(or7.v3, new Object[0]);
                }
                fg7Var.W4 = false;
                break;
            case 1:
                gl.d3(new sq6(fg7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                break;
            default:
                gl.d3(new yb7(fg7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}

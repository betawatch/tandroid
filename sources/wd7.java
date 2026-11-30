// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd7 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;

    public /* synthetic */ wd7(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ef7Var.X4 != messages_availableeffects) {
                    ef7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        wl.g(ef7Var.currentAccount).f(ef7Var.X4.documents);
                    }
                    ef7Var.getNotificationCenter().k(lq7.v3, new Object[0]);
                }
                ef7Var.W4 = false;
                break;
            case 1:
                hl.d3(new ya7(ef7Var, (TLRPC.TL_help_appConfig) obj, (byte) 0));
                break;
            default:
                hl.d3(new xa7(ef7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}

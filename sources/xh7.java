// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh7 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;

    public /* synthetic */ xh7(ij7 ij7Var, byte b) {
        this.a = b;
        this.b = ij7Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ij7Var.b5 != messages_availableeffects) {
                    ij7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(ij7Var.currentAccount).f(ij7Var.b5.documents);
                    }
                    ij7Var.getNotificationCenter().k(ov7.x3, new Object[0]);
                }
                ij7Var.a5 = false;
                break;
            case 1:
                bm.f3(new xe7(ij7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                break;
            default:
                bm.f3(new ze7(ij7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}

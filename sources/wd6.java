// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ wd6(yx1 yx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                d61.b0(yx1Var).I(R.raw.stars_send, xo6.M0(2131744444, null), cn.W2(xo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                d61.b0(yx1Var).I(R.raw.stars_send, xo6.M0(2131744444, null), cn.W2(xo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}

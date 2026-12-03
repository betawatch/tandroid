// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ w46(cw1 cw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                c41.b0(cw1Var).I(R.raw.stars_send, qf6.M0(2131744635, null), pl.U2(qf6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                c41.b0(cw1Var).I(R.raw.stars_send, qf6.M0(2131744635, null), pl.U2(qf6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}

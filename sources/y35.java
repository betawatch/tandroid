// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z35 b;
    public final /* synthetic */ db7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ y35(z35 z35Var, db7 db7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = z35Var;
        this.c = db7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        db7 db7Var = this.c;
        z35 z35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new y35(z35Var, db7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                yd2 yd2Var = z35Var.c;
                if (db7.B0(db7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new gw1(bundle));
                    break;
                } else {
                    yd2Var.getDelegate().N(yd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}

// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x15 b;
    public final /* synthetic */ e97 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ w15(x15 x15Var, e97 e97Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = x15Var;
        this.c = e97Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        e97 e97Var = this.c;
        x15 x15Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new w15(x15Var, e97Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                ld2 ld2Var = x15Var.c;
                if (e97.B0(e97Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new bw1(bundle));
                    break;
                } else {
                    ld2Var.getDelegate().H(ld2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}

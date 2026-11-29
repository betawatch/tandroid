// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz4 b;
    public final /* synthetic */ s67 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ xz4(yz4 yz4Var, s67 s67Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = yz4Var;
        this.c = s67Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        s67 s67Var = this.c;
        yz4 yz4Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new xz4(yz4Var, s67Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                bd2 bd2Var = yz4Var.c;
                if (s67.B0(s67Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new zv1(bundle));
                    break;
                } else {
                    bd2Var.getDelegate().H(bd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}

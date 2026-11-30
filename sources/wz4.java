// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz4 b;
    public final /* synthetic */ a77 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ wz4(xz4 xz4Var, a77 a77Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = xz4Var;
        this.c = a77Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        a77 a77Var = this.c;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new wz4(xz4Var, a77Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                fc2 fc2Var = xz4Var.c;
                if (a77.B0(a77Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new cv1(bundle));
                    break;
                } else {
                    fc2Var.getDelegate().H(fc2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}

// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ zd6(wx1 wx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                b61.b0(wx1Var).I(R.raw.stars_send, uo6.M0(2131744447, null), cn.W2(uo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                b61.b0(wx1Var).I(R.raw.stars_send, uo6.M0(2131744447, null), cn.W2(uo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}

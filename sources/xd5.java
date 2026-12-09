// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xd5 implements zu7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public xd5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ue2 ue2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            dv7.e().n(this, dv7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (ue2Var = sharedInstance.groupCall) == null || (groupCall = ue2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            xe5.N0(this.b, this.c, null, null, false, null);
        }
    }
}

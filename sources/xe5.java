// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xe5 implements qv7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public xe5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            uv7.e().n(this, uv7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (ze2Var = sharedInstance.groupCall) == null || (groupCall = ze2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            xf5.N0(this.b, this.c, null, null, false, null);
        }
    }
}

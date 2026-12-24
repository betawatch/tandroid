// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yk5 implements f38 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public yk5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fh2 fh2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            j38.e().n(this, j38.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (fh2Var = sharedInstance.groupCall) == null || (groupCall = fh2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            yl5.O0(this.b, this.c, null, null, false, null);
        }
    }
}

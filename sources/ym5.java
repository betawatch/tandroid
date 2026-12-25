// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ym5 implements Runnable {
    public final /* synthetic */ zm5 a;

    public ym5(zm5 zm5Var) {
        this.a = zm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || fh2.w(14, sharedInstance.getChat())) {
            zm5 zm5Var = this.a;
            cn.h3(zm5Var.f, 90L);
            try {
                zm5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            zm5Var.c = true;
        }
    }
}

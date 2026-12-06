// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xe5 implements Runnable {
    public final /* synthetic */ ye5 a;

    public xe5(ye5 ye5Var) {
        this.a = ye5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || se2.w(14, sharedInstance.getChat())) {
            ye5 ye5Var = this.a;
            ul.f3(ye5Var.f, 90L);
            try {
                ye5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            ye5Var.c = true;
        }
    }
}

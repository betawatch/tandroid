// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vl5 implements Runnable {
    public final /* synthetic */ wl5 a;

    public vl5(wl5 wl5Var) {
        this.a = wl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || dg2.w(14, sharedInstance.getChat())) {
            wl5 wl5Var = this.a;
            cm.g3(wl5Var.f, 90L);
            try {
                wl5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            wl5Var.c = true;
        }
    }
}

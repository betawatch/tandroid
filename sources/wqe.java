// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wqe implements n4 {
    public final /* synthetic */ yqe a;

    public wqe(yqe yqeVar) {
        this.a = yqeVar;
    }

    public final void a() {
        yqe yqeVar = this.a;
        if (yqeVar.s0 != 17) {
            if (yqeVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                yqeVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    yqeVar.i(new g8e(this, (byte) 29));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(yqeVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", yqeVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", yqeVar.X0);
        intent.putExtra("can_video_call", yqeVar.X0);
        intent.putExtra("account", yqeVar.a);
        try {
            yqeVar.b.startService(intent);
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    public final void b() {
        yqe yqeVar = this.a;
        if (yqeVar.s0 == 17) {
            yqeVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            yqeVar.x0.b();
        }
    }
}

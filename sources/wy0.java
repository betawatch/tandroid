// default package

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ wy0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File R0;
        b8f b8fVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                q57.e0(i).I0(false, true, null);
                break;
            case 1:
                ConnectionsManager.lambda$onUpdate$12(i);
                break;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$13(i);
                break;
            case 3:
                ConnectionsManager.lambda$onLogout$15(i);
                break;
            case 4:
                try {
                    at7.b0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    kq7.w1(i).f4 = false;
                    break;
                }
                break;
            case 6:
                e38.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                c58.o0.b(new q48(c58.n(i), c == true ? 1 : 0));
                break;
            case 8:
                OpusDred.lambda$prefetch$5(i);
                break;
            case 9:
                OpusDred.lambda$prefetch$6(i);
                break;
            case 10:
                OpusDred.download(i);
                break;
            case 11:
                OpusDred.lambda$prefetch$3(i);
                break;
            case 12:
                PushListenerController.lambda$processRemoteMessage$3(i);
                break;
            case 13:
                PushListenerController.lambda$processRemoteMessage$4(i);
                break;
            case 14:
                long j = i - 864000;
                try {
                    R0 = an.R0();
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putInt("lastLogsCheckTime", pxa.G);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                q57.e0(i).E(5);
                break;
            case 16:
                boolean z = pxa.a;
                pxa.B0 = i == 1;
                kq7.g1().edit().putBoolean("compactMode", pxa.B0).apply();
                ord.j(false, false);
                e38.e().k(e38.I4, new Object[0]);
                break;
            case 17:
                String o = xr1.o(i, "/");
                v7f.y(o, v7f.b.keySet());
                v7f.y(o, v7f.c.keySet());
                v7f.y(o, v7f.d.keySet());
                break;
            default:
                v7f.y(i + "/", v7f.b.keySet());
                for (r7f r7fVar : v7f.a.values()) {
                    if (r7fVar.b == i && r7fVar.x.isEmpty() && (b8fVar = r7fVar.v) != null) {
                        b8fVar.n();
                        b8fVar.f = null;
                        b8fVar.h = 0;
                        b8fVar.j = 0;
                        b8fVar.k = false;
                    }
                }
                break;
        }
    }
}

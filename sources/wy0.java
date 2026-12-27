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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        m6f m6fVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                c57.e0(i).I0(false, true, null);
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
                    ms7.b0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    wp7.w1(i).f4 = false;
                    break;
                }
                break;
            case 6:
                q28.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                o48.o0.b(new c48(o48.n(i), c == true ? 1 : 0));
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
                    lk4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    edit.putInt("lastLogsCheckTime", pwa.G);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                c57.e0(i).E(5);
                break;
            case 16:
                boolean z = pwa.a;
                pwa.B0 = i == 1;
                wp7.g1().edit().putBoolean("compactMode", pwa.B0).apply();
                fqd.j(false, false);
                q28.e().k(q28.I4, new Object[0]);
                break;
            case 17:
                String o = wr1.o(i, "/");
                g6f.y(o, g6f.b.keySet());
                g6f.y(o, g6f.c.keySet());
                g6f.y(o, g6f.d.keySet());
                break;
            default:
                g6f.y(i + "/", g6f.b.keySet());
                for (c6f c6fVar : g6f.a.values()) {
                    if (c6fVar.b == i && c6fVar.x.isEmpty() && (m6fVar = c6fVar.v) != null) {
                        m6fVar.n();
                        m6fVar.f = null;
                        m6fVar.h = 0;
                        m6fVar.j = 0;
                        m6fVar.k = false;
                    }
                }
                break;
        }
    }
}

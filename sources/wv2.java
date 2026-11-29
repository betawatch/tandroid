// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ wv2(b3d b3dVar, String str) {
        this.a = (byte) 9;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Uri parse = Uri.parse(this.b);
                ContentValues contentValues = new ContentValues();
                contentValues.put("last_time_contacted", Long.valueOf(System.currentTimeMillis()));
                a.b.getContentResolver().update(parse, contentValues, null, null);
                return;
            case 1:
                hb4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    fd4.j().a.write(fd4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    fd4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    fd4.j().a.write(fd4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    fd4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    fd4.j().a.write(fd4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    fd4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (hm.D1(e3)) {
                        LaunchActivity.F(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (f21.a) {
                    fd4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                i55 i55Var = hre.b;
                if (i55Var == null || !str5.equals(i55Var.d)) {
                    return;
                }
                hre.b.c("STORAGE_CANCELED");
                hre.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                op7.e().k(op7.j4, str6);
                return;
            case 8:
                hm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ wv2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}

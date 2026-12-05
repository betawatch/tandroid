// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yt7 extends nu7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // nu7
    public final void b(p41 p41Var) {
        Notification.Builder builder = (Notification.Builder) p41Var.c;
        Context context = (Context) p41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                xt7.a(bigContentTitle, zxe.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                wt7.a(bigContentTitle, zxe.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            xt7.c(bigContentTitle, false);
            xt7.b(bigContentTitle, null);
        }
    }

    @Override // nu7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

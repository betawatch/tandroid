// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vp7 extends kq7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // kq7
    public final void b(q41 q41Var) {
        Notification.Builder builder = (Notification.Builder) q41Var.c;
        Context context = (Context) q41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                up7.a(bigContentTitle, tse.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                tp7.a(bigContentTitle, tse.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            up7.c(bigContentTitle, false);
            up7.b(bigContentTitle, null);
        }
    }

    @Override // kq7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

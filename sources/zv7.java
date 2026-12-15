// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zv7 extends ow7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // ow7
    public final void b(z41 z41Var) {
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        Context context = (Context) z41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                yv7.a(bigContentTitle, v0f.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                xv7.a(bigContentTitle, v0f.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            yv7.c(bigContentTitle, false);
            yv7.b(bigContentTitle, null);
        }
    }

    @Override // ow7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

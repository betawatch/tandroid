// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yv7 extends nw7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // nw7
    public final void b(z41 z41Var) {
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        Context context = (Context) z41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                xv7.a(bigContentTitle, t0f.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                wv7.a(bigContentTitle, t0f.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            xv7.c(bigContentTitle, false);
            xv7.b(bigContentTitle, null);
        }
    }

    @Override // nw7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

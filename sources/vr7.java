// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vr7 extends ks7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // ks7
    public final void b(c41 c41Var) {
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        Context context = (Context) c41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                ur7.a(bigContentTitle, lve.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                tr7.a(bigContentTitle, lve.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            ur7.c(bigContentTitle, false);
            ur7.b(bigContentTitle, null);
        }
    }

    @Override // ks7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

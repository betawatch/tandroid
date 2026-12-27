// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x28 extends m38 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // m38
    public final void b(j61 j61Var) {
        Notification.Builder builder = (Notification.Builder) j61Var.c;
        Context context = (Context) j61Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                w28.a(bigContentTitle, svg.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                v28.a(bigContentTitle, svg.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            w28.c(bigContentTitle, false);
            w28.b(bigContentTitle, null);
        }
    }

    @Override // m38
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vv7 extends kw7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // kw7
    public final void b(z41 z41Var) {
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        Context context = (Context) z41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                uv7.a(bigContentTitle, j0f.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                tv7.a(bigContentTitle, j0f.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            uv7.c(bigContentTitle, false);
            uv7.b(bigContentTitle, null);
        }
    }

    @Override // kw7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

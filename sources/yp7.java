// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class yp7 {
    public static Notification.BubbleMetadata a(zp7 zp7Var) {
        if (zp7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = zp7Var.a;
        IconCompat iconCompat = zp7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, tse.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((zp7Var.d & 1) != 0).setSuppressNotification((zp7Var.d & 2) != 0);
        int i = zp7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}

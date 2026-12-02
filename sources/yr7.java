// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class yr7 {
    public static Notification.BubbleMetadata a(zr7 zr7Var) {
        if (zr7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = zr7Var.a;
        IconCompat iconCompat = zr7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, lve.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((zr7Var.d & 1) != 0).setSuppressNotification((zr7Var.d & 2) != 0);
        int i = zr7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}

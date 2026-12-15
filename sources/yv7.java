// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class yv7 {
    public static Notification.BubbleMetadata a(zv7 zv7Var) {
        if (zv7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = zv7Var.a;
        IconCompat iconCompat = zv7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, j0f.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((zv7Var.d & 1) != 0).setSuppressNotification((zv7Var.d & 2) != 0);
        int i = zv7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}

// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class vq7 {
    public static Notification.BubbleMetadata a(wq7 wq7Var) {
        if (wq7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = wq7Var.a;
        IconCompat iconCompat = wq7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, fue.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((wq7Var.d & 1) != 0).setSuppressNotification((wq7Var.d & 2) != 0);
        int i = wq7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}

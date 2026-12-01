// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class xr7 {
    public static Notification.BubbleMetadata a(yr7 yr7Var) {
        if (yr7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = yr7Var.a;
        IconCompat iconCompat = yr7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, kve.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((yr7Var.d & 1) != 0).setSuppressNotification((yr7Var.d & 2) != 0);
        int i = yr7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}

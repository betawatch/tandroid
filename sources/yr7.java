// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zq7 extends hr7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // hr7
    public final void b(r31 r31Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        if (i >= 34) {
            oq7.d(builder, oq7.b(pq7.a(oq7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            oq7.d(builder, oq7.b(oq7.a(), this.e, this.f));
        }
    }
}

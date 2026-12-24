// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x38 extends f48 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // f48
    public final void b(q61 q61Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) q61Var.c;
        if (i >= 34) {
            m38.d(builder, m38.b(n38.a(m38.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            m38.d(builder, m38.b(m38.a(), this.e, this.f));
        }
    }
}

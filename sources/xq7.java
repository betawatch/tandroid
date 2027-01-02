// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xq7 extends fr7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // fr7
    public final void b(q41 q41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) q41Var.c;
        if (i >= 34) {
            mq7.d(builder, mq7.b(nq7.a(mq7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            mq7.d(builder, mq7.b(mq7.a(), this.e, this.f));
        }
    }
}

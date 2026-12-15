// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class w39 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}

// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class w49 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}

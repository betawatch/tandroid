// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class v49 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new d02(runnable, (byte) 3));
    }
}

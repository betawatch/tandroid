// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class yb9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new x12(runnable, (byte) 3));
    }
}

// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class xz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new bu4(runnable, (byte) 2));
    }
}

// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class yz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new cu4(runnable, (byte) 2));
    }
}

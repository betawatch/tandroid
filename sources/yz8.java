// default package

import android.view.Choreographer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class yz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new cu4(runnable, (byte) 2));
    }
}

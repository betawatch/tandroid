// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public interface z76 extends a23 {
    el2 attachChild(hl2 hl2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    lqa getChildren();

    uv3 invokeOnCompletion(w05 w05Var);

    uv3 invokeOnCompletion(boolean z, boolean z2, w05 w05Var);

    boolean isActive();

    boolean isCancelled();

    Object join(p13 p13Var);

    boolean start();
}

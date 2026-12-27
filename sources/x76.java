// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface x76 extends z13 {
    dl2 attachChild(gl2 gl2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    mpa getChildren();

    tv3 invokeOnCompletion(v05 v05Var);

    tv3 invokeOnCompletion(boolean z, boolean z2, v05 v05Var);

    boolean isActive();

    boolean isCancelled();

    Object join(o13 o13Var);

    boolean start();
}

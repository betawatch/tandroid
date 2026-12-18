// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface z66 extends g13 {
    kk2 attachChild(nk2 nk2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    cpa getChildren();

    tu3 invokeOnCompletion(xz4 xz4Var);

    tu3 invokeOnCompletion(boolean z, boolean z2, xz4 xz4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(v03 v03Var);

    boolean start();
}

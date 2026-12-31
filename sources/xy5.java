// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public interface xy5 extends sx2 {
    fh2 attachChild(ih2 ih2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    vba getChildren();

    er3 invokeOnCompletion(hu4 hu4Var);

    er3 invokeOnCompletion(boolean z, boolean z2, hu4 hu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(hx2 hx2Var);

    boolean start();
}

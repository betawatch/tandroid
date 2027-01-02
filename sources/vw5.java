// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface vw5 extends sw2 {
    kg2 attachChild(ng2 ng2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    i7a getChildren();

    vp3 invokeOnCompletion(ns4 ns4Var);

    vp3 invokeOnCompletion(boolean z, boolean z2, ns4 ns4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(iw2 iw2Var);

    boolean start();
}

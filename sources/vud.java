// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class vud {
    public static final vud d = new vud();
    public final Runnable a;
    public final Executor b;
    public vud c;

    public vud() {
        this.a = null;
        this.b = null;
    }

    public vud(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}

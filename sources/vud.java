// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

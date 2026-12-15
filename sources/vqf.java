// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vqf {
    public static final vqf d = new vqf();
    public final Runnable a;
    public final Executor b;
    public vqf c;

    public vqf() {
        this.a = null;
        this.b = null;
    }

    public vqf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}

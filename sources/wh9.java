// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wh9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ ua5 b;

    public wh9(ExecutorService executorService, ua5 ua5Var) {
        this.a = executorService;
        this.b = ua5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}

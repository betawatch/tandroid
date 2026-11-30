// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zb9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ kr5 b;

    public zb9(ExecutorService executorService, kr5 kr5Var) {
        this.a = executorService;
        this.b = kr5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}

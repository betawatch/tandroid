// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wd4 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a0c b;

    public /* synthetic */ wd4(a0c a0cVar, byte b) {
        this.a = b;
        this.b = a0cVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}

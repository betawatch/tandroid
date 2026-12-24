// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd4 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1c b;

    public /* synthetic */ yd4(h1c h1cVar, byte b) {
        this.a = b;
        this.b = h1cVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
